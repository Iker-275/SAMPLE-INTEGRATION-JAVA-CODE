/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.products;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import com.mycompany.products.ProductModel;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.reflect.Type;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;

public class ProductService {

    private static final String BASE_URL =
            "https://demo-product-ary0.onrender.com/api/products";
    

    private Gson gson = new Gson();

    // CREATE PRODUCT
    public boolean createProduct(ProductModel product) {

        try {
            URL url = new URL(BASE_URL);

            HttpURLConnection conn =
                    (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("POST");
            conn.setRequestProperty(
                    "Content-Type",
                    "application/json"
            );

            conn.setDoOutput(true);

            // Convert Product object to JSON
            String json = gson.toJson(product);

            // Send JSON to API
            OutputStream os = conn.getOutputStream();
            os.write(json.getBytes());
            os.flush();
            os.close();

            int responseCode = conn.getResponseCode();

            return responseCode == 201;

        } catch (Exception e) {
            System.out.print(e);
            e.printStackTrace();
            return false;
        }
    }

    // GET ALL PRODUCTS
    public List<ProductModel> getProducts() {
        try {
            URL url = new URL(BASE_URL);
            HttpURLConnection conn =
                    (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("GET");

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(conn.getInputStream())
            );
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                response.append(line);
            }
            br.close();

            // API returns:
            // { success:true, data:[...] }

            Map<String, Object> map =
                    gson.fromJson(response.toString(), Map.class);

            String dataJson = gson.toJson(map.get("data"));

            Type listType =
                    new TypeToken<List<ProductModel>>() {}.getType();

            return gson.fromJson(dataJson, listType);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // UPDATE PRODUCT
    public boolean updateProduct(String id, ProductModel product) {

        try {

            URL url = new URL(BASE_URL + "/" + id);

            HttpURLConnection conn =
                    (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("PUT");

            conn.setRequestProperty(
                    "Content-Type",
                    "application/json"
            );

            conn.setDoOutput(true);

            String json = gson.toJson(product);

            OutputStream os = conn.getOutputStream();

            os.write(json.getBytes());

            os.flush();
            os.close();

            int responseCode = conn.getResponseCode();

            return responseCode == 200;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // DELETE PRODUCT
    public boolean deleteProduct(String id) {

        try {

            URL url = new URL(BASE_URL + "/" + id);

            HttpURLConnection conn =
                    (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("DELETE");

            int responseCode = conn.getResponseCode();

            return responseCode == 200;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
