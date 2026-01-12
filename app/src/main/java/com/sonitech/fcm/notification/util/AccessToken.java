package com.sonitech.fcm.notification.util;

import android.util.Log;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.KeyFactory;
import java.security.interfaces.RSAPrivateKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Base64;
import java.util.Date;

public class AccessToken {

    private static final String TOKEN_URL = "https://oauth2.googleapis.com/token";
    private static final String firebaseMessagingScope = "https://www.googleapis.com/auth/firebase.messaging";

    public String getAccessToken(String jsonData) {
        try {
            // Your JSON string with service account credentials
//            String jsonString = "{\n" +
//                    "  \"type\": \"service_account\",\n" +
//                    "  \"project_id\": \"all-languages-translator-d99a1\",\n" +
//                    "  \"private_key_id\": \"a72ddc31f6e96801decbc3d7cce693df0c5519a2\",\n" +
//                    "  \"private_key\": \"-----BEGIN PRIVATE KEY-----\\nMIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCnBs9a4kLaNUn7\\neFDlF4s33dKOKYZiUiT7O6AhcY/WcrYnfYm3WV3PnxEmrm7xds1chnMSLyaTzcQi\\n4oBRnqcywUi0zHaDxvGf6ExFzJ9IHB8WxDtBlTaVQx6y/K3vMl/YpDax8YLYWJ/j\\nceJSzu8n+nJD8tCnpXIpUZTXtj4R9xfZmeDWZs3BrdGX4k1ToilGMfntRIuFUPe4\\nrpnTaLfxU7jo72xsM/HLTxqLGkBjnqYndOpZ3bn8UHwF6Smd3oYfC0HmqIBTFQTj\\n5sR5USHb+47I6auA3ibytCpI3K/wicBRf+SxB3EFRPIUTd+dyCAlY6yEFeR7DW3g\\n7Jghvd25AgMBAAECggEAEn5ASKuLI95pF9kBOfBSp4edt8RUvv+h3RhDuVg5yRBv\\n5yzw6dZQ+vs9eqcvHPiescsoJAAI+S379LHX69GRaR759hy6VYpaN+6QPV0z2JfW\\ngF6PQgprnfitxjsQZg7RimraLHcVWe9sGpKCMNF9LNO/wZK5tAovOvBvtreUpUfk\\n5xqCbfSK64PEeDenUXSQmLotL+50U421Xy6lS/vKKJL/bWoDEjazwx3fNepNzdd4\\n+oIAIJbf4dKCQP8QyjmpkPIcJtIqhnLgorbHDVfMpr+hg1qGViz/4M6QT5CFiOkm\\nISQdF6PAbrpr0L7v+C6KSgFveDuqC2x71J/h8Uwg5QKBgQDaBJ/yoe28dxwLKeCI\\nHM9UtMzZb1PlDQ1xhdqerrL7xih2g423cQq8iCZ+SM49ZeOJw0SU7EmGxgiv+U0r\\nvtkE7W0xQkEeiYsABOWF+G0QMwGUXIkhzH03iqrhEQNyeMNdbqfQ0gJbJI3fFcvM\\nv8oT7Yo31CGyO2GugWbgfDDUdQKBgQDEIAURp1qrYhgzdn8Hz1xHdJ+Y/JuOB4IE\\nNGW7Y1QnkMdLKouzDOWqXOG9NYitNi/JuOxRa6x5QN5H6rq13Qelfji6kgeIJm9D\\n2fQ+MMaBLaC8umW3pAzBX3cd+mNXA081kU/33hurv2X9lQnk0pi7zgT080xuL6uh\\n+yt8kGgrtQKBgQCN8BLeGTQ4zebxEat/khodULRJHySka9IDxZxmUOBv8DuppM4f\\nzrWpto4xC19SM8Jmjz1YI1lfKBDB2HG4eEC754N+XV8d7XgUZBu2E92VfU+a8n/J\\nBGPFRD8p1jTDUwIGEyOoXQFxqyO+SGdtfrOmM7EX1cC2U9itjsuWfOQhfQKBgHST\\nf8/VhRx362Czn6BZzkUe+jqqdCABMHQlXQ78ZKo78WopeO5NzTntibS43Gvw2Ij0\\nJWvkL5nHSBjBWof9QK1LEJc9c8Km7d4L8JUC0ws3vuJPfWSh238ZqqkkCuZOrkdt\\n/3WbDSGSXCJV85KS53xCYknjUFvyc/eNX3TkNTc9AoGAFNsiZThUdHTbFr7KAT1x\\nqR2/r9KWSOwR8um7FRDnXHaqVqGHBuOHAIh65I5PtBUc6f+FuEGb51zs2l7y+XMP\\nwsmI5ck05tI0REbK37D2TAhWi6XMsdB54LxkM+9GOtaW/kJBRqTK/IZHpGsvRx8d\\nvFib5DnqZPyEE7Vf7Tl328A=\\n-----END PRIVATE KEY-----\\n\",\n" +
//                    "  \"client_email\": \"firebase-adminsdk-dfxux@all-languages-translator-d99a1.iam.gserviceaccount.com\",\n" +
//                    "  \"client_id\": \"100360173227759842839\",\n" +
//                    "  \"auth_uri\": \"https://accounts.google.com/o/oauth2/auth\",\n" +
//                    "  \"token_uri\": \"https://oauth2.googleapis.com/token\",\n" +
//                    "  \"auth_provider_x509_cert_url\": \"https://www.googleapis.com/oauth2/v1/certs\",\n" +
//                    "  \"client_x509_cert_url\": \"https://www.googleapis.com/robot/v1/metadata/x509/firebase-adminsdk-dfxux%40all-languages-translator-d99a1.iam.gserviceaccount.com\",\n" +
//                    "  \"universe_domain\": \"googleapis.com\"\n" +
//                    "}\n";



            String jsonString = jsonData;

            JSONObject jsonObject = new JSONObject(jsonString);
            String privateKeyPem = jsonObject.getString("private_key").replace("\\n", "\n");
            String clientEmail = jsonObject.getString("client_email");

            long now = System.currentTimeMillis();
            Date issuedAt = new Date(now);
            Date expiresAt = new Date(now + 3600 * 1000); // Token valid for 1 hour

            String jwt = JWT.create()
                    .withIssuer(clientEmail)
                    .withSubject(clientEmail)
                    .withAudience(TOKEN_URL)
                    .withIssuedAt(issuedAt)
                    .withExpiresAt(expiresAt)
                    .withClaim("scope", firebaseMessagingScope)
                    .sign(Algorithm.RSA256(null, getPrivateKeyFromPem(privateKeyPem)));

            URL url = new URL(TOKEN_URL);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("POST");
            connection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            connection.setDoOutput(true);

            String body = "grant_type=urn:ietf:params:oauth:grant-type:jwt-bearer&assertion=" + jwt;
            connection.getOutputStream().write(body.getBytes());

            BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            JSONObject responseJson = new JSONObject(response.toString());

            Log.e("AccessToken", "Error getting access token: " + responseJson);


            return responseJson.getString("access_token");

        } catch (Exception e) {
            Log.e("AccessToken", "Error getting access token: " + e.getMessage());
            return null;
        }
    }
    private RSAPrivateKey getPrivateKeyFromPem(String privateKeyPem) throws Exception {
        String privateKeyContent = privateKeyPem
                .replace("-----BEGIN PRIVATE KEY-----", "")
                .replace("-----END PRIVATE KEY-----", "")
                .replaceAll("\\s+", "");

        byte[] keyBytes = Base64.getDecoder().decode(privateKeyContent);
        PKCS8EncodedKeySpec spec = new PKCS8EncodedKeySpec(keyBytes);
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        // Return the key as RSAPrivateKey
        return (RSAPrivateKey) keyFactory.generatePrivate(spec);
    }
}
