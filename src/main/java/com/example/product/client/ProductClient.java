
package com.example.product.client;

import com.example.product.Product;
import com.example.product.ProductRequest;
import com.example.product.ProductListRequest;
import com.example.product.ProductListResponse;
import com.example.product.ProductServiceGrpc;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;

import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/**
 * TODO: Connect to localhost:9090 using a ManagedChannel and generated stub(s).
 * Implement the unary calls, NOT_FOUND handling, a two-second deadline,
 * server-streaming consumption and graceful channel shutdown.
 */
public class ProductClient {

    public static final String HOST = "localhost";
    public static final int PORT = 9090;

    public static void main(String[] args) throws Exception {
        // TODO: Create ManagedChannel.
        ManagedChannel channel = ManagedChannelBuilder
                .forAddress(HOST, PORT)
                .usePlaintext()
                .build();

        try {
        // TODO: Create generated blocking/asynchronous stub(s).
            ProductServiceGrpc.ProductServiceBlockingStub blockingStub =
                    ProductServiceGrpc.newBlockingStub(channel);

            // TODO: Test GetProduct and GetAvailableProducts.
            System.out.println("\n===== GET PRODUCT =====");

            int[] productIds = {101, 103, 105};

            for (int productId : productIds) {

                ProductRequest request = ProductRequest.newBuilder()
                        .setProductId(productId)
                        .build();

                Product product = blockingStub.getProduct(request);

                printProduct(product);
            }

            System.out.println("\n===== GET AVAILABLE PRODUCTS =====");

            ProductListRequest listRequest =
                    ProductListRequest.newBuilder().build();

            ProductListResponse listResponse =
                    blockingStub.getAvailableProducts(listRequest);

            for (Product product : listResponse.getProductsList()) {
                printProduct(product);
            }

            System.out.println("Total available products: "
                    + listResponse.getProductsCount());
            // TODO: Test NOT_FOUND and withDeadlineAfter(2, TimeUnit.SECONDS).
            System.out.println("\n===== NOT_FOUND TEST =====");

            try {

                ProductRequest invalidRequest = ProductRequest.newBuilder()
                        .setProductId(999)
                        .build();

                blockingStub.getProduct(invalidRequest);

            } catch (StatusRuntimeException e) {

                if (e.getStatus().getCode() == Status.Code.NOT_FOUND) {
                    System.out.println("NOT_FOUND: "
                            + e.getStatus().getDescription());
                } else {
                    System.out.println("RPC error: " + e.getStatus());
                }
            }


            System.out.println("\n===== DEADLINE TEST =====");

            try {

                ProductRequest deadlineRequest = ProductRequest.newBuilder()
                        .setProductId(101)
                        .build();

                Product product = blockingStub
                        .withDeadlineAfter(2, TimeUnit.SECONDS)
                        .getProduct(deadlineRequest);

                System.out.println("Response received within deadline.");

                printProduct(product);

            } catch (StatusRuntimeException e) {

                if (e.getStatus().getCode() == Status.Code.DEADLINE_EXCEEDED) {
                    System.out.println("DEADLINE_EXCEEDED: "
                            + "Server did not respond within 2 seconds.");
                } else {
                    System.out.println("RPC error: " + e.getStatus());
                }
            }
        // TODO: Consume StreamProducts and display products as they arrive.
            System.out.println("\n===== STREAM PRODUCTS =====");

            Iterator<Product> products =
                    blockingStub.streamProducts(listRequest);

            while (products.hasNext()) {

                Product product = products.next();

                System.out.println("Received streamed product:");

                printProduct(product);
            }

            System.out.println("Streaming completed.");
            // Task 5.1: Serialization and Deserialization

            System.out.println("=== Serialization Test ===");

            ProductRequest request = ProductRequest.newBuilder()
                    .setProductId(150)
                    .build();

            byte[] data = request.toByteArray();

            System.out.print("Hexadecimal: ");

            for (byte value : data) {
                System.out.printf("%02X ", value & 0xFF);
            }

            System.out.println();

            ProductRequest decodedRequest = ProductRequest.parseFrom(data);

            System.out.println("Decoded ID: " + decodedRequest.getProductId());


        } finally {

            // TODO: Shut down the channel in a finally block.
            channel.shutdown();

            if (!channel.awaitTermination(5, TimeUnit.SECONDS)) {

                channel.shutdownNow();

                channel.awaitTermination(5, TimeUnit.SECONDS);
            }

            System.out.println("\nChannel shutdown completed.");
        }

        // throw new UnsupportedOperationException("TODO: implement ProductClient");
    }


    private static void printProduct(Product product) {

        System.out.println("------------------------------");
        System.out.println("Product ID: " + product.getProductId());
        System.out.println("Name: " + product.getName());
        System.out.println("Description: " + product.getDescription());
        System.out.println("Price: " + product.getPrice());
        System.out.println("Available: " + product.getAvailable());
        System.out.println("Category: " + product.getCategory());
    }
        //throw new UnsupportedOperationException("TODO: implement ProductClient");
    }

