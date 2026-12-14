package com.example.product.server;

import com.example.product.repository.ProductRepository;
import io.grpc.Server;
import io.grpc.ServerBuilder;

/** TODO: Create and start the gRPC server on port 9090. */
public class ProductServer {

    public static final int PORT = 9090;

    public static void main(String[] args) throws Exception {
        // TODO: Create ProductRepository and ProductServiceImpl.
        ProductRepository repository = new ProductRepository();
        ProductServiceImpl productService =
                new ProductServiceImpl(repository);
        // TODO: Build the server, register the service and start it.
        Server server = ServerBuilder.forPort(9090)
                .addService(productService)
                .build();

        server.start();
        // TODO: Keep the server running and add a shutdown hook.
        //throw new UnsupportedOperationException("TODO: implement ProductServer");
        System.out.println("Product gRPC Server started on port 9090");

        server.awaitTermination();
    }
    }

