package com.sonitech.fcm.notification.util

import com.sonitech.fcm.notification.model.AppsModel

object AppConstants {

    val allLanguageJson = "{\n" +
            "  \"type\": \"service_account\",\n" +
            "  \"project_id\": \"all-languages-translator-d99a1\",\n" +
            "  \"private_key_id\": \"a72ddc31f6e96801decbc3d7cce693df0c5519a2\",\n" +
            "  \"private_key\": \"-----BEGIN PRIVATE KEY-----\\nMIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCnBs9a4kLaNUn7\\neFDlF4s33dKOKYZiUiT7O6AhcY/WcrYnfYm3WV3PnxEmrm7xds1chnMSLyaTzcQi\\n4oBRnqcywUi0zHaDxvGf6ExFzJ9IHB8WxDtBlTaVQx6y/K3vMl/YpDax8YLYWJ/j\\nceJSzu8n+nJD8tCnpXIpUZTXtj4R9xfZmeDWZs3BrdGX4k1ToilGMfntRIuFUPe4\\nrpnTaLfxU7jo72xsM/HLTxqLGkBjnqYndOpZ3bn8UHwF6Smd3oYfC0HmqIBTFQTj\\n5sR5USHb+47I6auA3ibytCpI3K/wicBRf+SxB3EFRPIUTd+dyCAlY6yEFeR7DW3g\\n7Jghvd25AgMBAAECggEAEn5ASKuLI95pF9kBOfBSp4edt8RUvv+h3RhDuVg5yRBv\\n5yzw6dZQ+vs9eqcvHPiescsoJAAI+S379LHX69GRaR759hy6VYpaN+6QPV0z2JfW\\ngF6PQgprnfitxjsQZg7RimraLHcVWe9sGpKCMNF9LNO/wZK5tAovOvBvtreUpUfk\\n5xqCbfSK64PEeDenUXSQmLotL+50U421Xy6lS/vKKJL/bWoDEjazwx3fNepNzdd4\\n+oIAIJbf4dKCQP8QyjmpkPIcJtIqhnLgorbHDVfMpr+hg1qGViz/4M6QT5CFiOkm\\nISQdF6PAbrpr0L7v+C6KSgFveDuqC2x71J/h8Uwg5QKBgQDaBJ/yoe28dxwLKeCI\\nHM9UtMzZb1PlDQ1xhdqerrL7xih2g423cQq8iCZ+SM49ZeOJw0SU7EmGxgiv+U0r\\nvtkE7W0xQkEeiYsABOWF+G0QMwGUXIkhzH03iqrhEQNyeMNdbqfQ0gJbJI3fFcvM\\nv8oT7Yo31CGyO2GugWbgfDDUdQKBgQDEIAURp1qrYhgzdn8Hz1xHdJ+Y/JuOB4IE\\nNGW7Y1QnkMdLKouzDOWqXOG9NYitNi/JuOxRa6x5QN5H6rq13Qelfji6kgeIJm9D\\n2fQ+MMaBLaC8umW3pAzBX3cd+mNXA081kU/33hurv2X9lQnk0pi7zgT080xuL6uh\\n+yt8kGgrtQKBgQCN8BLeGTQ4zebxEat/khodULRJHySka9IDxZxmUOBv8DuppM4f\\nzrWpto4xC19SM8Jmjz1YI1lfKBDB2HG4eEC754N+XV8d7XgUZBu2E92VfU+a8n/J\\nBGPFRD8p1jTDUwIGEyOoXQFxqyO+SGdtfrOmM7EX1cC2U9itjsuWfOQhfQKBgHST\\nf8/VhRx362Czn6BZzkUe+jqqdCABMHQlXQ78ZKo78WopeO5NzTntibS43Gvw2Ij0\\nJWvkL5nHSBjBWof9QK1LEJc9c8Km7d4L8JUC0ws3vuJPfWSh238ZqqkkCuZOrkdt\\n/3WbDSGSXCJV85KS53xCYknjUFvyc/eNX3TkNTc9AoGAFNsiZThUdHTbFr7KAT1x\\nqR2/r9KWSOwR8um7FRDnXHaqVqGHBuOHAIh65I5PtBUc6f+FuEGb51zs2l7y+XMP\\nwsmI5ck05tI0REbK37D2TAhWi6XMsdB54LxkM+9GOtaW/kJBRqTK/IZHpGsvRx8d\\nvFib5DnqZPyEE7Vf7Tl328A=\\n-----END PRIVATE KEY-----\\n\",\n" +
            "  \"client_email\": \"firebase-adminsdk-dfxux@all-languages-translator-d99a1.iam.gserviceaccount.com\",\n" +
            "  \"client_id\": \"100360173227759842839\",\n" +
            "  \"auth_uri\": \"https://accounts.google.com/o/oauth2/auth\",\n" +
            "  \"token_uri\": \"https://oauth2.googleapis.com/token\",\n" +
            "  \"auth_provider_x509_cert_url\": \"https://www.googleapis.com/oauth2/v1/certs\",\n" +
            "  \"client_x509_cert_url\": \"https://www.googleapis.com/robot/v1/metadata/x509/firebase-adminsdk-dfxux%40all-languages-translator-d99a1.iam.gserviceaccount.com\",\n" +
            "  \"universe_domain\": \"googleapis.com\"\n" +
            "}\n"

    val engToSpanishJson = "{\n" +
            "  \"type\": \"service_account\",\n" +
            "  \"project_id\": \"english-to-spanish-trans-73952\",\n" +
            "  \"private_key_id\": \"7525fdb23f4ec4167c32a0eaf40f584970bec3d2\",\n" +
            "  \"private_key\": \"-----BEGIN PRIVATE KEY-----\\nMIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQD8hyIRcvs1Jr17\\nuMTdYL/cTbO2kmLAYy7Mz6LJtuXjnN415cdsxQcQHXWcslcGSxm/yC1lJPZN9Rbj\\nHD49SA6iDC47Y9/WEiSWxKknktemTozq5dqZA2fgM1WQIM0tja+pbQXcD9M7FLN6\\n+G3n5OHFq4XLcVcs7D5VDA2SpmJVvPW0MUE3ASV/3g044NpUkuj4d6LN9rMwGjGD\\nI8Bb6BgVgv28Ad2mR1oddS/fEjE88UpneRebbAUBjVmxmivgzybZSFjrXWbqwYtG\\nGZvxHIMKtmrFJ0lFRSYK2H0lPtHZ+BZ6Rhi6sWs2d3cshPsFH91kM4+TBHL/HuoM\\nPtmGQQ7fAgMBAAECggEAJpU1ANUrCYzA5a7Y2/lvcab+Psuwl97E5JkS27P8qDas\\nWDAiif1eiLlKN3tOGDw66RZEzU/aQWtMKGivymgrMtoelDIRyIuJbe8Kk0J4fW9B\\n+5UhPZYLdcdncCJ63CtqO+jYPNkUInzqtplPct9XGX8NQwSvAkJEJyAKJi5oFtt+\\n5+B+v9tkkX1bZeLnMAZ/MoibiqVzzhpJen57I5XFxkZ2woR1SWm02V7/ZCOoV3Xc\\nRVEY6hsN16Q11V1njlY4r4Yh4Lm4Cbn4npdRMEq+lSzurBYfYge6xJ6FVRIndDpf\\nc4mmd0vFAkCeILm+V5pQjj7eFEEraA69ZTVvV4tAEQKBgQD/wmBvJGJUHsVMo1oj\\ns3AEIyzON3KKHGJE/4iIKSw7//rKECy81nAkE9D3I4Kb4GmLYoA1raFUK+5jEYg/\\nl8vNdMhr8QlVeompEbgHGMzQhqBfzlo/xpKaLC6Bi8vlkddFUZOupytaatMYlGTL\\nUiySodanFFoEFMltZPfV7CECsQKBgQD8w/pQ18r5DX8l+VVx9t9gQhYZEcWPddTI\\nLVi2vLEp7ZmPfBPbHfi4y3Jfkqy/ISsn8YLVI/jOJCnlUKADokZuMFPmEe6irYfI\\nSHPOrXAzGYIYJbUmgBIl+HHMOhY6MaSMGRpmrWSXazGvrXj/bweE/CqGkpWHVpP8\\nK84KmFDujwKBgQCyHWNdY6Ba5wcOhWC8JjXnm7uTbcgF6RiC5tblxI66xl2YpUUS\\nyeBVL7vCsWc/OT0nxhR1zZLh9KpTMh2J9CQJ1L/TdIzEi88dAGsB/kJ9IpTDxAjU\\nC22DkytcKsh3+2ZJLzPDWUZ29JhIsOe1NWg3QiAkQaci2nshBUUYJRckMQKBgEVR\\npbNICuUUW3tZjqJLduUaGp9TbV+zi+A992deBiQegg+Ekplz9cMQIFSvj+p2uTQi\\nGqRDUjeOWWMHImr8tN4BKPEel9hLSMKXhBL5I50P8MqYhL6DPvbk1KiSgYgCF0NI\\nmyHviXexMRYht94tX92Lnkn7p0BPcRQmG0JylTdnAoGAM2Qxa7tOMvEpoTEe0uCa\\nYWB9KCtqO6EitT7v+r3Auky1fwFMC3o9ER5rZ3wblw3epKJFvxBgERbW14SMLENT\\nDZ45ILmktBv6h2UP7Bx5+ZPnI+aT2PmXHE+WeW9++zHl3RCVYTHF71ZhWWwOV0VJ\\nSIGsW0zkB2glCyW9ACS0OZ4=\\n-----END PRIVATE KEY-----\\n\",\n" +
            "  \"client_email\": \"firebase-adminsdk-t8wzt@english-to-spanish-trans-73952.iam.gserviceaccount.com\",\n" +
            "  \"client_id\": \"103403975670611875428\",\n" +
            "  \"auth_uri\": \"https://accounts.google.com/o/oauth2/auth\",\n" +
            "  \"token_uri\": \"https://oauth2.googleapis.com/token\",\n" +
            "  \"auth_provider_x509_cert_url\": \"https://www.googleapis.com/oauth2/v1/certs\",\n" +
            "  \"client_x509_cert_url\": \"https://www.googleapis.com/robot/v1/metadata/x509/firebase-adminsdk-t8wzt%40english-to-spanish-trans-73952.iam.gserviceaccount.com\",\n" +
            "  \"universe_domain\": \"googleapis.com\"\n" +
            "}\n"

    val invitationJson = "{\n" +
            "  \"type\": \"service_account\",\n" +
            "  \"project_id\": \"invitation-maker-2-pro\",\n" +
            "  \"private_key_id\": \"a154766a970be28537fda3f342ae06d72407f80b\",\n" +
            "  \"private_key\": \"-----BEGIN PRIVATE KEY-----\\nMIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQC7V3BHXu6TS6Bf\\no1+A/f0ja8diAAM15znFgXn56mQ5d+KdEapAv4VORh/pKC8To3RNfHQDWXhWxtmU\\nUhrDyiA28JyeOYDfsxL0j2y33id9Qw2ncJOTV6ZHZHl3n6eIghHop3i2gEChz7hi\\nUdAlR4HX58r3aCc+sVLADDOnxfn/teE3F5+eCUkVsdOiELSyHKi6k8OJsNGMpgRz\\nGq5BAcMrh0XfCA1lPSEwb5Jf0t4s9i7hZY8KPclILi8i8Sf/Ybz+RIHXCZb/Iohy\\nGLh94vC9yppWY8mlX1l9kjAIxOzlyIlgT+EIlk4m1iIRM+Dhh4Hs2b5AnAgJcTVK\\nGJVv4yEBAgMBAAECggEAAzRpajC9Pqc0ozfKV1l0JJ1GrmFj396vCTcAGd6nTNv4\\ndCMyuRcHPHUMcH+GLda5RrNCN5jZ6z+zxiR3avHNhkZGCTQTnwAGhK970FNl2omb\\nAkoo0OrwoCUF9oSawZLA13mFIgR+PPMunmPzsXrDklvXoYIJgqC9Ur+Cr+dXmC1O\\n7tAUvl/YYSd5M3R2toUxE1+EDiuu5tDt4T5ogzDWdMn42mASUVyLpGz0Y6cMTJMn\\nnvY6/8lAZYoP/sRDQyrZkIuesYW2AR+amfFVAl1oGDkrRk0NxlDMftioVzF7xtAy\\nfOGnhk3Xrk8xOOLcaKRGovfHoKaFP+I8yYWCgUmwNwKBgQDhQhk4jZO/0DS2UpWf\\nMcZBRS6YUln2+Gp2HjAgmIAUy0cYorq0T9VxGcbRJhHr6qC6bRfPYruBd01gkCl1\\nRjG1qaEmXzLeexlUKinV+swM+420v8xkGo1PryoMjVMnhUk0hVHyMY9GNadm3a/M\\nY8OQ7hMhfxoLhOaXpXnz/CV3+wKBgQDU6KMS3CuP8HaGhr+1quxWekLLywCouyLN\\n11nQZ4Hr7qoTFDi61NwTVbTgaor/ufPcO/tHT8Qveej5UDQiMhJhwdZWnhX9WsWP\\n5/OCJnfa6jT5QXrb2x0GZMLjAhhhRTFrTox9HBZPlesWbkvctJhVAFMpOmgXgeVG\\nuHyOIm2OMwKBgQCy7ehOzdchNGfKs8r6C3Wp/yRGBpRD44vdi5k7KygCXH57CTg5\\nZnjrQEh3dkAiH9vQejvBlnHPI08pdxoXd8ygur+xVUl5BFtYSa21tWREo8UqYHgg\\nxB6fv0otck0tRWii+YvgUJG4eYIh6dJtDooYI6S6pNWxdL4ek2lN72pr5QKBgQDH\\nrvDTTX/l3iesAFFpd0d1y/E95cVWez0nRaTM22d0+kC06DBUujM2Rxn/qK15LtRS\\naEdCGMPtqy8gNWLP95pZ6Uy3rEj/d9T3JRqzpJSg0yyf4hPyg8zzJCnMczieciDp\\nfaAx7tfWCMuWHBg2hYKhpk5Yypi6A3AgJgNb41pRFQKBgCTtMOurhS+Sg2075o1r\\nlmNuKhbCmn1um+CniEE3RSO1DCtXVKtwidtwuJry+TJZU9xxbwBo27ZN8LgH4eH8\\nAsH4Jj1felIb4OTBgLGf554pa5APaN2aS5si+953uiCQk3FjOc/7m/i1R2KL4imq\\n/w4IuADDIQ5jqQlPUdBzjQMD\\n-----END PRIVATE KEY-----\\n\",\n" +
            "  \"client_email\": \"firebase-adminsdk-qyd9l@invitation-maker-2-pro.iam.gserviceaccount.com\",\n" +
            "  \"client_id\": \"100122560037213164742\",\n" +
            "  \"auth_uri\": \"https://accounts.google.com/o/oauth2/auth\",\n" +
            "  \"token_uri\": \"https://oauth2.googleapis.com/token\",\n" +
            "  \"auth_provider_x509_cert_url\": \"https://www.googleapis.com/oauth2/v1/certs\",\n" +
            "  \"client_x509_cert_url\": \"https://www.googleapis.com/robot/v1/metadata/x509/firebase-adminsdk-qyd9l%40invitation-maker-2-pro.iam.gserviceaccount.com\",\n" +
            "  \"universe_domain\": \"googleapis.com\"\n" +
            "}\n"

    val aiVoiceJson = "{\n" +
            "  \"type\": \"service_account\",\n" +
            "  \"project_id\": \"ai-voice-e5f54\",\n" +
            "  \"private_key_id\": \"0c498051a5cbe57d1aa33fbb475596cf7b638d2c\",\n" +
            "  \"private_key\": \"-----BEGIN PRIVATE KEY-----\\nMIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQCjU4mcKNGhJuPP\\n3OAgPzXndjmSz3oA/ObvfvUgWASHkEicaFfLz37WXNd2oM7EjHYfnEkO7WVhXEgM\\nfaokBxaD3fo4k4/JFEL9bfQWf9tk9Bc8BE8D+U8pVCAJUEidod2EG5H7tXCkFJ3l\\nmZSbdTetlCCrdcLixm4QEMaxUpaeWrNAM3pj+1hVRtl66NDos4Xttk6fH/Ie+IFI\\norn+faGMwblSKbz5wPsIFdHADFcva0L+qoJHE+0LGhfUvzFcPI9rik/dPz+7xm+s\\nEVEoom0UKfKMQXSViyxus5RvS7sYZhzEsbvUY5tAB5u//rqZ03H2hTDOPfyPt95p\\n5GfIXYi7AgMBAAECggEAHwtc58LWfcQvny4Dp/172IAfV2l6bj+kAbfnDfvM+JuT\\nQa+PqJzLJiHFjrXoN3Hfbgi91kmHcKcixsUIFwsF25DQ4/ogZX8lcJh6weARqrG+\\nzNig0EeOJXPpFvwcoWHIAjlfWTHWtEl67c5wcdApAiRaxVx/66z99K3Lpp7lJDoZ\\nbAWOBZULIqD/Q9/94xtwgJsTmhM2bhb6izbYwHbndrKEcwsiOKqoq1gXg2ccRdnS\\nDMKNfCwbRMmkgjECGG5ohdQAkDeML51j43ByTHqxLi6wmEIPQM2QPtACOSRf62oP\\nj9fc3ZrwHka6k8o3J2CBLGUDimDs0gdbzjwynDORIQKBgQDXROz1RW1zKMx5l2ld\\nNDcRGwjNKyO6RBh/cWwv4Oi6DyleZ+vjXYQQK6CzWy0jC+zEwtC5VLzTJLGUj55J\\nWVg1gnpYOiq1vZIvuPMFOgliGFBjSDIxxAFswCVD4VnMY3exDvhWCUM08hyCAMs+\\ntZf5JKSbQhICfmc/r06XYnLXywKBgQDCOqI8ol12iRjnoO3LJW0SZ54G2DG4yKih\\nbvOLgbDv16YPNxwZsQRlZ6b6RrtULY/hixo00qjSfRE1E/swm51JsOg22LHYqF9g\\nGC9WqTgHssDxyXYWD9n/i7JcHxUSp33YMu5NFPggPh42kZ+5wetvrUXMNE7Y5lb5\\nPhGITE6U0QKBgQCjn7pU+/6jZ8F0Mohd1dB9agUYnc+8RwIv7HCFO/jpY5jYLzl3\\nSp+VAvRVH9qBJxFCxamNFUGpY9yuxTNVIVoQ4ipIYX4RQhSZvYTK1kBHlZ+Ut02f\\n0hIbLTmmDOYKmxhhNrW//65b0iOlFSFnevQW5alQcbnqt1WXbJLaMnSEXQKBgCvu\\nJRm/w5H26kohjQdAnM3n38c+iOh5giKZPL6WA9YLmYShe1qYPh1Nd2fuLZqZf4yM\\n8M13xDVvkj/GGC9jUw0C1VLqajdNxdyvO63HMmQTWy6U2X+d8DmreBj78sE4Xu9S\\nfbGzh3eLdTv0bgMOyFiHAV1xi0/lsVBIaKDCWZexAoGBAIdj+eSDWEWpxgjyggOD\\nzKgNLyjIf2N0cEG1gZSwU4ibpkHQGjPCTPkmQ/BOjP0tdQtulxW46y/Z3+x/IgRO\\nh+SLFeyzj9HEXUe4j7wFOsroFqtquaJ+tDPixtOLqkCr+BSgq/kbwwUPzyTOmgW0\\n5/muvzV/rZjvDdl3Fq+YTLSQ\\n-----END PRIVATE KEY-----\\n\",\n" +
            "  \"client_email\": \"firebase-adminsdk-5o37v@ai-voice-e5f54.iam.gserviceaccount.com\",\n" +
            "  \"client_id\": \"105818545408456631913\",\n" +
            "  \"auth_uri\": \"https://accounts.google.com/o/oauth2/auth\",\n" +
            "  \"token_uri\": \"https://oauth2.googleapis.com/token\",\n" +
            "  \"auth_provider_x509_cert_url\": \"https://www.googleapis.com/oauth2/v1/certs\",\n" +
            "  \"client_x509_cert_url\": \"https://www.googleapis.com/robot/v1/metadata/x509/firebase-adminsdk-5o37v%40ai-voice-e5f54.iam.gserviceaccount.com\",\n" +
            "  \"universe_domain\": \"googleapis.com\"\n" +
            "}\n"

    val aiTranslatorJson = "{\n" +
            "  \"type\": \"service_account\",\n" +
            "  \"project_id\": \"ai-translator-voice-translate\",\n" +
            "  \"private_key_id\": \"05db064f3f4b0d3812b901a879e01df6d322df5c\",\n" +
            "  \"private_key\": \"-----BEGIN PRIVATE KEY-----\\nMIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQC8QONeNqpOtpRf\\npiIwRupvsJc1nsz9hhZau9ngC75DIN4GxoaKpV45AlT0wTNbP2AdqdbLt17rPdF4\\njMXWwviVKbLvYJfPAuYwpyw83pAkjv+DDPb2cWp19Pc8qMno3CCU9YVbRBbtW52I\\nCXwyGrR25IjgFY1P6XqsEPaU/Emm/fHirhXukxPEBgidhP+zYA0K6IGuESeaTxXt\\nZ+cb9M8lqipLjNIIzv/1ICn3yRMlqlbdsA+uQu0Qzk+tB27zOgbAypjGNsz+XTt/\\nA1oPkbgm2RRr0xW3An1bgxr7vDASOF+sAnBSLTBgulMg82dKcU3HhJQ9NxLN/6Jw\\ntG5QCJSVAgMBAAECggEAKpgx+dS7lyDHlJbGAI9jJw9ZP0glkK2ArFn5s7BkhdLP\\nec/8jC1bkuGcsF5wjNJboIqXr7NXVjnABhsv/mZSEYoEUxZTcwLwa4y/vSwMiEEU\\nviW2UU+bK4JYWJDGUppQAvREjsBqwZzrmWawA7Q4JfiSocUumqi02W7jJBWrYo2K\\nj/rffjGQuVSecf/AX4c/e2pXG5ump211nWQHEVYQcB/ubkfyo9nJFCnZqjkDRpUa\\n2lG63zjyI3Pt4ruImX/preFj18rhUU6Yp8pguL6eGc6oUlUQMcs1KSfx0YutN1Ff\\nDmsRREK7AerqPVnNIqIdHRpRS2X3S2aC9SlnDHTH5wKBgQDbxc/4HyCfRnROcEDm\\nygeiLzjybjyZwFYJ7O8VztNhSMn2GIW78G06PRkZFw2pgsIHTLX3VRE//HAL+kK3\\nEcWjsjVLrXHwSGdpqrmoA2JhtOlkfbMXIuqgNQmS/fwuem9Rj/ebbXIwbK36WvZk\\nt40hHFzIElYDSf7imsEKMLTX3wKBgQDbSP7kiSNjGUj6++nO+2SSNW+fKu18zUXu\\nfdUYO6YA8wK0hPTSgoxqb6HMRyOtzURSGMh9//5r6NXzRVvgaFAEYmzFGssty/tl\\nhnGVeTXORHv0luiyfVl6B/VtWCUKIUz4zzByYQ6+PDIv1fK/L0g07y+GZB9LT95s\\nF+2AHB5yCwKBgGsKfbCr+IebGSrbIcFGxVEJDwOFDZ8VPtK2w/wrMGlBupxSdVCE\\nWa7z8zV1NQJK3ZYQltBQboZrvWcYDUZ9MXX5ZlvlrokJutSMgsCCZXiRVNvNHV03\\ndG9zZaZibmF04KMpK8BYHjXXuSUnCLsla2elGMuZoqsXbz2PglYkQvChAoGAV8xi\\nQh6mjIcTMWqrsrP1EJVUm+YUMGQAG/1F1O4NCVRDQQP7Ak5C6lrH7YKORohpUnWZ\\n0NkuhQY0o7KhlrgtUZQW+NRBhZSmk3/A+pgNcwj4mHXTtaN6r+F/4sfoDKZIq1ZJ\\nj4JM5N41OfHvv5yuzIL4BFcSMJVJ+P2bmi+oAQECgYEAy6G7JuuC9O7jmyQpLVg3\\ncQ0Q8xjcXRWnuceKSecpkVv673HnOI719rQdeCMSSfDsnqnd3qLKoe2o5eiOYlFI\\n2unmKl/+g6VxrlVaeKJJCdaGT4l7d5o2WpG1V9hsegTav4veANpRXYs9ccfrIjf5\\nauY0GPoL6mlWzlQlyFbQJWA=\\n-----END PRIVATE KEY-----\\n\",\n" +
            "  \"client_email\": \"firebase-adminsdk-krvq0@ai-translator-voice-translate.iam.gserviceaccount.com\",\n" +
            "  \"client_id\": \"112895135820627419742\",\n" +
            "  \"auth_uri\": \"https://accounts.google.com/o/oauth2/auth\",\n" +
            "  \"token_uri\": \"https://oauth2.googleapis.com/token\",\n" +
            "  \"auth_provider_x509_cert_url\": \"https://www.googleapis.com/oauth2/v1/certs\",\n" +
            "  \"client_x509_cert_url\": \"https://www.googleapis.com/robot/v1/metadata/x509/firebase-adminsdk-krvq0%40ai-translator-voice-translate.iam.gserviceaccount.com\",\n" +
            "  \"universe_domain\": \"googleapis.com\"\n" +
            "}\n"

    val liveStreetJson = "{\n" +
            "  \"type\": \"service_account\",\n" +
            "  \"project_id\": \"live-street-view-maps-3d-earth\",\n" +
            "  \"private_key_id\": \"81adcea70ad79875f9dbf762c2520128e1a5a091\",\n" +
            "  \"private_key\": \"-----BEGIN PRIVATE KEY-----\\nMIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQC2nwlGUYYnZhSo\\nA+zKSHgtipUUlI8RuxdyENWUL/2xKPAB7rI3sLe5VU0GE0mWiOsWytVibG/1Lp6o\\nDksO28lCd9pPfKj7aguCuegNtioygAmuy7jS3daDk52CBS6OU61pf55M0dG2Sjh4\\nh9Y5Ghmpma9a4Bs2Q5VZWxPWH5XKqiityN/u57COpYmdT0XUp14WW2nbC+bn/2df\\nPIsVn7AoOvSlp1BUVYmgBkY1iKhf5cUA15Cnco/MEXmjmamNkjw5YDH2jOQ+jUNl\\npDERuFDGYbCPvY3S3s/0/u4baA9zlo4XfhEhBb89DjeQX3Itc8bkjMY36ykyV//n\\n8e7/kGgLAgMBAAECggEAWI4C/dW/c3B1OMn6c1az7AWE6B9nxwXNxzKxlrO01ckP\\npSg9xHKNjLH38Se+KeCH+xvtYFZL7f0m00BnFjPuwqwCsUO2X3/bSA9lHu0ERku/\\nJkNEgwAuqswUdz2TB1I9R2iqdv7Rrg8Mlinsb/Efm5XaKft9RpF8JQHcuxrC1Kxd\\n2idz5XnQt/22gCxHZTxqoFFu+4XQnZj/btDAVOkiPj7Mo3XL7oV20GSXoJe8aOpq\\nDP8jBBtxBP05Ihx4sENf7csVUM3vRvShPDO1IvBg6pd4Blyinlx5hVR+8/hvGc+2\\nYt8oQxW44WdfKaz9O65ZUnPyH7fPe0E4V9MGOqFxYQKBgQD43yy01Df5j8Zmj5Hm\\nxWG+PjtFd9UHS5fOH8NbnWkijI0COsDlkpbRV/fTDiWdtKrJjQuTaKh89Lep9ynm\\neHwa6SJ4ca5Krox0bnTgTlUCU5Vi1AquKTN9r0lHaLbQw38AyJxvxU3VrEgPb/J2\\ncVMAZG8TBtBcEnLhcH8LdaN1IQKBgQC72hYwUyVOvBaG03nckYC6j/31z5tbVQk3\\nTXK9ZfSgKjq51m79r8xUuX+20ImbflvN/u4XlbZv8Xwmnz2ldNNdUlPP37vPvZ9L\\nhWvfwmevjszIMcNSvFhc2MNCN8lPZJv/wY4hPt0b5CuyJTOPdZ0NPMo6ag26xxPO\\n1WGPnYDLqwKBgQDNdan5683+WUUpPNPuGfwUzFmwgzq62ByOjkiBJRY78J8lPQ4t\\nOXULhT1S37YMWbA5zxjEbL3U00+hoSzVWZjTuq67ktaaTzojkWEqIWErF4gX3Aip\\nOdiJpaGws3FiLlN2eSg1WkVk5uNi4z/fqrUkeMX+hjyUFqMDHRW1hzwYIQKBgE7T\\nGHR2rzT2n807d+sh8w5V1Y8L6njMme1mxjrLSXbbwYCxhilVVzxGCl0/7D4fK46o\\n5mdnHwKiJiJet5NyDi8emKSlkT1+qBUci0N9Y9y64xsuJnPVLI7pNiXXGtYBtaQA\\nKA+zPTyy5dL+4T/Vbm1bkNAqKFCzsJAd4a5NvPm5AoGBAPH2rMKg1QdK52qBanWk\\nQbqFg2RsQqLcv5+8JjkqpT69zuL4rCc8C632niReJtAjrd4fdKQbVssUatGBwLoT\\nNmAk7ek+ffS0J9VcyqltbRLbJm1ZLbfBLB9Y+pcqOw3xObtLt7HjLX8XdRY4yhFM\\n7V5ciMu4fpLZGDb6B1mUccsz\\n-----END PRIVATE KEY-----\\n\",\n" +
            "  \"client_email\": \"firebase-adminsdk-z2vuu@live-street-view-maps-3d-earth.iam.gserviceaccount.com\",\n" +
            "  \"client_id\": \"108413325229163049681\",\n" +
            "  \"auth_uri\": \"https://accounts.google.com/o/oauth2/auth\",\n" +
            "  \"token_uri\": \"https://oauth2.googleapis.com/token\",\n" +
            "  \"auth_provider_x509_cert_url\": \"https://www.googleapis.com/oauth2/v1/certs\",\n" +
            "  \"client_x509_cert_url\": \"https://www.googleapis.com/robot/v1/metadata/x509/firebase-adminsdk-z2vuu%40live-street-view-maps-3d-earth.iam.gserviceaccount.com\",\n" +
            "  \"universe_domain\": \"googleapis.com\"\n" +
            "}\n"

    val liveEarthJson = "{\n" +
            "  \"type\": \"service_account\",\n" +
            "  \"project_id\": \"live-earth-map2\",\n" +
            "  \"private_key_id\": \"a5969fa82526fba54016c85f10f2efaf800c31d5\",\n" +
            "  \"private_key\": \"-----BEGIN PRIVATE KEY-----\\nMIIEvAIBADANBgkqhkiG9w0BAQEFAASCBKYwggSiAgEAAoIBAQDCFtv5SQNP77Dn\\nR/1VczDFurDuDbg68KhGsWaAnK7fvqSGNFruuekKEPvnG+P5+/mwJL5P5m21DDXV\\nN25XEvbZK8+iOBIk/czs/UaJAcwH+PRIF7jXYP3fAPMpiEQiFqXoBnHfFor51Ft/\\nO6xZvT34zUk4xTWeMzLNjdGnGVF8bVyEUmIs7l66XmJ306tG6hB2okqdMc4rv7JS\\nf8imLjTyVW9SSmFavtxgnT8u4uOmwugLrkF4jzubo0OjRtEjzIkQfs2KwaMMxQl/\\nfnEEXdrdKda3ScEQig0IluLQDlEKySWiHlegnZ6Hlrk3sdAWeHeIzQXXIZEDv3Vr\\n3VweKN81AgMBAAECggEAALXY32TjYB+3NEwivUvxmXYzNXEwiLkW1izk4a3jxE3y\\nWvWGfGLP7mEdCbi8e+lo+DTcp5aQPoepEAM1XLMd337mGtQLpVZgyeqPcJVahaIL\\nGsyHW4w2mf8VOnMh+/k07Lc60Xyqu/0SPiJYY5xVqJgyfnADjZwgj1rOOtJuifI0\\ngMrwKeAa3tNT8pRyO7P8enCM6VpmJKn7+TYPc164CTZdQTwBRjKFaWjv1SViWs4Y\\nt1xxN7zZ1LeZKnzW4jZLlBvMDKIM3W3HHXA/cxdSc7Br0ZQRVI8HCdRnc4mE9dYa\\nyasoZ1bkdMXLWK9TmZQyrUsGlLlK0jZuIDdoAa0tLwKBgQDo4Gdp9iCPUz6EzK8p\\nqsptuRu3ESZVGOUi8rc0BWekApZs3z028xbz1CNI9r3nRKKJeqC9QBhpVvitm6y3\\nlYdkQlYko9JmswGQAGLfBQtV0//mBeG80GsJ+rBUSF44Alv/rrwol5zlUv0SHCwn\\n+UQ2lh1DBvrMYx8sBD0GliijDwKBgQDVXIDuR0A1dKhnJJqWV4MiD4r9kFEUO/nZ\\nBxY80RjCw8z9OcaCmoLOuVSJnSKlc4GEjVtcCXw0jf3REj7/HqvPVoV8ZodmAKPH\\nqVtgGnZOryA/SyLN4L/Hahkk4OPg8KAyAxIWK36wT1Xv/VBP9UoIN/5cZE2ofeXa\\nPnWCuqkJewKBgA8b4BnD2kDySbAcB5FQf2m3BNFPz4jd4J/v12sMnrjJYjEWGsah\\n5u9S6CcnuxJyJYl950fgDLVo6yF4ZDBVBz+9/hDKgDAhlQxeugt2LFIZOxUVdJvn\\necpf9WjCeTpxDL79+z829vr582llYogFaCOSgbuDjGoOVEtqyvrOazyJAoGAS8pA\\nQmQs+tAlwf3Oq/kKK985kDjjlDx51A4gaBoeoZDMEGeljF82eBh9XyTiWcNeDqfn\\n/BmidUi7ELlah2VtwokJgdcp4aH4i8QtIUZFIE41NkaKZnefqEaYB/GbARx4y0sr\\n8ZQhvJ9x934UOVL4qVK6mDdJHsEaFRx6waVsxmECgYAhfa02YMbJS4DsnXASt/R6\\nadgBGht6NFsVMpxMaoxhRffgX9iYoQ6GxEYyGMr1BIo8wjX8wmmsyAZtQQwE2KPL\\nBDcPymKQDGaSPSgpVwBgoFUV86fcjtVlqiIhqNC4UbJkNURQJaC8nXcF4EyMRu61\\nlK+9UpCve66TAVZtyejDsw==\\n-----END PRIVATE KEY-----\\n\",\n" +
            "  \"client_email\": \"firebase-adminsdk-xmfau@live-earth-map2.iam.gserviceaccount.com\",\n" +
            "  \"client_id\": \"109638708866833719405\",\n" +
            "  \"auth_uri\": \"https://accounts.google.com/o/oauth2/auth\",\n" +
            "  \"token_uri\": \"https://oauth2.googleapis.com/token\",\n" +
            "  \"auth_provider_x509_cert_url\": \"https://www.googleapis.com/oauth2/v1/certs\",\n" +
            "  \"client_x509_cert_url\": \"https://www.googleapis.com/robot/v1/metadata/x509/firebase-adminsdk-xmfau%40live-earth-map2.iam.gserviceaccount.com\",\n" +
            "  \"universe_domain\": \"googleapis.com\"\n" +
            "}\n"

    val speedometerJson = "{\n" +
            "  \"type\": \"service_account\",\n" +
            "  \"project_id\": \"speedometer-6765c\",\n" +
            "  \"private_key_id\": \"77b87669e14492be3eecb2b534b9ac15636ff0ae\",\n" +
            "  \"private_key\": \"-----BEGIN PRIVATE KEY-----\\nMIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCdB/5xbb3pTxvV\\nqlSbws0w/D7n39UJmG/jEA25b6uynjhLGAyWtYn2C/HXsIlezC92eglHjFc+M+Xu\\nOb6uQSbcU9CVST78YbW3nhlpIjsOyBSclzJthAiXhTHZB8J+NzAxhStSWTIo3Roi\\nsEbND+k3zXxiBmFN59kkeIxrmO5i6667ktHTm9uXue403PhHakbUP5D9gXJ3h191\\nJKBBcMUTCiWgGOTOLuUimfhOaULf3V/sj7C64xMnQB9z+6D+vNpRGp+iz7bJiFEo\\nN+n0DKcLD2Ffk6zJnsE0RdC/nnlTu0Vd8wtjOWkPeT3huS2yYSDkjp4zWhYbjewC\\nUmKhrnT5AgMBAAECggEAJ+N5c0e8p5DEUcywLFbZ95kDw7PcclEKDuQrkFC5DSja\\nxNyJihj4QAt9tdvusSlt3wsV41pXaQIW5KI/eRUssWgLAnj2KncJiWh8LPQYi2Mw\\ntSxFD4OsCQ05AdfSRGxxbgrVW9gzgSTU+D3N5lYl2Fp2v5G+UuNTicujY8uXtoGg\\n0TF8uymxpijbM0c0ToZkUZlmjAmWkpXhY1QU7bStmDsTe2KWo705CWVw2VwGud11\\nVN665E3coSNv4FmMxcwi8QNp2HCsynsdwU8H8UsvS2T15DrYZo9G0wPK8SjRGfTm\\nlGOMireBcCZl57dqjNDYpf12qh33WE9HR2ACKLdbzwKBgQDQ2+j9xDBkbx8eoB88\\nQOuQ+Bj3Go9EwJG7kY+PiOo0ghbTMqEcGugRxyryj8YgqxibqjjVRcMSLvGpDsQu\\nyT7atLQtz1IIRv6/D8BQAv/eVAOO5qkjMJoHqdEi23rthD2LqMPkdvJnzYkWgnwD\\nVULYsKENMABoadbtqhYQKH3SMwKBgQDAeWuQtht7OHd7l/64IZxGwZ7zywgZB26C\\nWtBJ3B+TY7D6uLmnZw8tXl0Mwo2C4yYS13yLPzrij4GteU0Mxbx7ZiRqP0fPYo+Y\\nWQan9A/fpFXWlzLpGjAzAys2ibq+Qq9w3+TLWEI8RlS5FtX6JLjjy/ke0ymN+y4H\\n5FBxfpJoIwKBgQCoutBKmsGBkegxJKi3U7c7QcNhdbqCj5PsVVcGXVTgIKxx6LgR\\nbYdIPX/rv80PPUo/D9CkM5y5RuWCb2R8a6Z0p4HcdF3QRBKvpfj2asXtBjBttNi1\\njiERydYj8+4mjivudOP04UdKJtj2L2oigzHivycM8VeTAtZY4Iy8dwnW0wKBgD4C\\nYE88/FmUdZoR+/Rij7CUDJvKm49Ev6urilNhYaLgiVIdVWLDZzZcomnL/D9g4xFK\\n70sFUflP9p1m6RXmVrUC0VSRkpcTz+NrOyO9E6gfj7AVAkfrMgAdUzy83rcRUOhy\\nmYmRo7U7i2weGU3/qrlpK5dsvISLmebc/bWy64Q1AoGAebPofEI4UkGFmrdc/ve4\\ntFg87BF3Zwae0yKwej7ALJ2BTez5RHTg6E1rfWbXl3ad4ofJV+9kMEw/EcyfYbHc\\n48ODpk5apEYLcIGXhOG8phC+2c2ymzktYI1oEAF4Y4RcwLTgHl+s8LN+POXV1VB8\\np3nb0jCY0CLIdhTEwbTG1LY=\\n-----END PRIVATE KEY-----\\n\",\n" +
            "  \"client_email\": \"firebase-adminsdk-hw6tb@speedometer-6765c.iam.gserviceaccount.com\",\n" +
            "  \"client_id\": \"100663898441711289490\",\n" +
            "  \"auth_uri\": \"https://accounts.google.com/o/oauth2/auth\",\n" +
            "  \"token_uri\": \"https://oauth2.googleapis.com/token\",\n" +
            "  \"auth_provider_x509_cert_url\": \"https://www.googleapis.com/oauth2/v1/certs\",\n" +
            "  \"client_x509_cert_url\": \"https://www.googleapis.com/robot/v1/metadata/x509/firebase-adminsdk-hw6tb%40speedometer-6765c.iam.gserviceaccount.com\",\n" +
            "  \"universe_domain\": \"googleapis.com\"\n" +
            "}\n"

    val allVideoDownloaderJson = "{\n" +
            "  \"type\": \"service_account\",\n" +
            "  \"project_id\": \"all-video-downloader-b2988\",\n" +
            "  \"private_key_id\": \"2c69d3df8cb4ad24a96d43bd83f79f4c1076fe22\",\n" +
            "  \"private_key\": \"-----BEGIN PRIVATE KEY-----\\nMIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQDCE6GtdXPVSm66\\nlaT8kEfR0EzLfFWDITpgU11tGgDFY6dA+C9nV18JwNbaSjeh37qNbsFBTUqQiQqL\\nklQTUkYBkABvOW2T1aw7sC/BlXxbnuhfwj9hzOcCvoHX2PGFuGNVyfKDVoPI69Vj\\nTBn1yBSPKjuUmPrOdp/7FcdLvM9B8E7x6R0kZORCg3OOieNIOgO5OuFQOwEswymN\\nyVoxP5MtQ7KqYpc+EI4b65G/BomsgMSmHJAtLTJq48yQecFY0HfgyJrN4fzurBfF\\nkyXeuFL5DArevXF1+Hkv7ai6kcd3Qi45WuEHKLWgfD2K5hglNp7eKMyDYjnywHyG\\nKtGxDzhvAgMBAAECggEAN50gi3BIzSoTKOyQ5r8BlaI3H2h1qKnw7IF3GDiHWAkC\\neJ+mFdr3pPfZmZwC7SQLdVPzlR7s6xYaK3y3EwJUhUYamcS/HcnxHPmT9ck8ZZTX\\nyfkD6Kaq3CJzWsMUEtmPvZmtIO29vem2sEmydrfrDEtx31cnJ9reZTkMbyufyKjw\\nIqtYFNbPpj1tslOJEXimRfR4hQJM3Y27E2E/HI+owfRSGk9R+bCEMo/56DsAIFBy\\nXO3PDxk6brqfqyPike6QBAng0x7Y+/xa5ocMPqK+ZtABvVa74GdZsx5NxKLDsbgo\\nFpSAF03sjbknaapklFTTAYGkWDjwQfnobhL/Ejp9oQKBgQDvfzlxooabKOikLp70\\neRMts6ONLmSiprsthwFZvbP01C8soQnPP4HB5w30T06vcd/Mfs9bGqKu1mSylqe2\\nhT91lRtGICJhrpeAhl3Nj9HEi+uYZmHFF1BVgswPy5kj79pRckb/E5lt8tAGMg7y\\n5gBODQy0SH3pyGSaPQCI61ZrXQKBgQDPcy8dTP47Lnk5DLGwTv3x51ik+WUlw45G\\nDsrNm790cy73y+5XqCeN11nfoNV0jBU8rI+eyUEL5VgjHLkns1N6G8cANETP8Dxo\\n+DBYZPFklWOBuBe3nSd7z7NjWUo0j84FCP3fSEQJMkHEClpN/sw3ihuiGeLVmwjq\\nvNKlLWjCOwKBgQC+UevkUbOGOcwmLKZEwLJs7wRZfTSbzMOSOmboWchYFwYmARM6\\njs0eue5s51kwMt4WM++0Bkahid4bzX0Znmn/lq5F2+N2nLfoet6wLEoWVtqyESpA\\n5XYBfh+Lrc/UrxZfAuFIctrKdNq7EayvefdkDxq5aaIl1gmcSD3UkK/sQQKBgDuC\\nX1GYdJWlj0C+U3qwLkjmhJdOs6VRo86VD7hLpXBSWnbbGVQr+KzHyhBMou78AFuX\\nZNu3/+DZuZ7Y7oRk/N1aeoukctjzoWC7UaMJ0fV4pULg/Gy/uEPcISmuw4qwdfkb\\nyzfyExJQSG1kSuN05EBKbgLiSh/ciYJNCGA51oNhAoGBAOnaMoKqnawmgAZ9BYos\\nsnyoO1jgqApR0wKuJIO32Il2JjaT67oEVVwE6U14tS/rKafwqzXNu6CUmwJUYGQD\\nKZImO/iTAEeLBgVl7EbhxXU3T1nk7ux5HxR9FIe5PkpziD56vFxiBBTyiTk8v3Po\\nwehoI/MEYbwu6uAv565Ld13L\\n-----END PRIVATE KEY-----\\n\",\n" +
            "  \"client_email\": \"firebase-adminsdk-w16i7@all-video-downloader-b2988.iam.gserviceaccount.com\",\n" +
            "  \"client_id\": \"101341963996965920411\",\n" +
            "  \"auth_uri\": \"https://accounts.google.com/o/oauth2/auth\",\n" +
            "  \"token_uri\": \"https://oauth2.googleapis.com/token\",\n" +
            "  \"auth_provider_x509_cert_url\": \"https://www.googleapis.com/oauth2/v1/certs\",\n" +
            "  \"client_x509_cert_url\": \"https://www.googleapis.com/robot/v1/metadata/x509/firebase-adminsdk-w16i7%40all-video-downloader-b2988.iam.gserviceaccount.com\",\n" +
            "  \"universe_domain\": \"googleapis.com\"\n" +
            "}\n"

    val resumeMakerJson = "{\n" +
            "  \"type\": \"service_account\",\n" +
            "  \"project_id\": \"resume-maker-7f707\",\n" +
            "  \"private_key_id\": \"f1e6821d6cdef7988941e53a608dde39a41c5995\",\n" +
            "  \"private_key\": \"-----BEGIN PRIVATE KEY-----\\nMIIEvAIBADANBgkqhkiG9w0BAQEFAASCBKYwggSiAgEAAoIBAQCxQCSZNnBJ5SaG\\np/DrDFtbDGl1iuQv1RqZ1VHb0FXLhhK07e5zN+2hBGDO/876TR9BtBvsSZTascNu\\nLvajOkD03N78YgW/Yg8eNTF3fDbAWK1KvC5/hOiaF+b/6byySE+rwL5B4MmLV37I\\nDyeJshDQktHlQgKnb8CLjAMkosYyMxPmtxyi/koTBZ8mWEOLZAY1sxk06KEPOxDj\\nxiVQ5VSmBSgsTqLPT2Mb+OLeaLidTQdirscurPaa6X60tiK7rVbt12dMt2hmlq4k\\nPi5CmQSouNCFYarkbBgUAl1d1Jlr45xzNwjw4hbGzHh81vjTooLbMLzMQ1LlzKkl\\nX5LcI8HPAgMBAAECggEAB9uxo69DrCsCGb8xUaJjHHbA6Cqnsi0u+Dn6XpXub876\\nXlYcF7SXjudsSVETAorPw3ByOngKpuVxph1j5tmqzpBKPIM2AQWeaPbvwf3aSY3E\\n5QbRwuqIC2ja32aj7H2DNridVrtaBBj1cHYniRXBZBXWQ2U5S+YK8cTb0NB8m/YP\\n24279Na8r+X62ZUqUJDqwP9Zj/0lJBA8VhNxJeLktgeFFkCAf3FESQiyy8260AQW\\nvAZZPBfuI+MsCbVflHc4i4w//N9HgVZ/AolQBsKsoHxGvaUnBEZqUnBDpK80d3Cn\\nWPbDzB9+b1NOIxISOB8mPM0Yz0hhx1KfS2XsQk1mYQKBgQDaSC5sZ0TM82iYceSL\\nLUosHvhlsAJPDuGZCu4WSkxqnYIqCks2prMSB28sgSD+hy8ag0JqFNvbUt+8CtiO\\nQ4uFlsDTRjJyEzbdQWS9ASIhvrrocP8Wuqb9EPK5xbDFyGrjXrshorr+sIFVY2GB\\nZDGHpx5E3YSOijxmIPeWWA7krwKBgQDP4OpxtrUUvynj5Xuz/F4yNIA8XcLYWU5g\\nEwPqyL3HdRXcGVOq5Z/ou6M8HQCoLb0doYUC4fD7OdM6SB3funOU6v8upUSQxR9g\\nuIddEodfZcsMQVR3lAj8GUHEBdlF/a8xYdVmJdE6HOywFZuXk/lXi7X9E1ZllCNZ\\nWdo/5jh84QKBgDr+Jw3FGyMI5cvNfCbhJpqmBBv3ZahYLUBfY9lCW0S1LOiPv6QV\\niW/l8nXksDYZ8vEHaHujB4hO7Yi0pbJNLvf7tkFjR17tMna5pbAvDjpwgbMwVsCd\\n0WOzoOX0N8I8WCb7Azgj8sXCjjG1mjSOD5TJ5bRW6excD9bKMh+/zMahAoGAQRWz\\ncYz53xgHHpJQC8c9GszzRXM5uRElB9GMTWsyeAuBn5rSZlRkn7J35i9ScFV5u5hB\\nk+h30cCGEN5ZdB3laD+3S7x03jrJmzfLMenGNqkhTKH7t0DDG2MxAxWttEs8GeL+\\ntG+stVwvAuaRA4FR9QYKIcV3LHCYLLaELbOABiECgYAiDW73UZ0TIO90BshxtDpo\\nAFBkNVetUv69hi+1kV+Xhv9kseb7UK41CM9o3Uxc42YjiS72P0xL5O8BA3psiSYR\\nMTXFDOP1c50G5LJZRJGN1HCWgZ0LSFYD0YFQPK2e6s2xVuFgqKGtNHnFs7NoZHtY\\nhELHghb1wj7nBail02UXeg==\\n-----END PRIVATE KEY-----\\n\",\n" +
            "  \"client_email\": \"firebase-adminsdk-bftb1@resume-maker-7f707.iam.gserviceaccount.com\",\n" +
            "  \"client_id\": \"111187115195284443511\",\n" +
            "  \"auth_uri\": \"https://accounts.google.com/o/oauth2/auth\",\n" +
            "  \"token_uri\": \"https://oauth2.googleapis.com/token\",\n" +
            "  \"auth_provider_x509_cert_url\": \"https://www.googleapis.com/oauth2/v1/certs\",\n" +
            "  \"client_x509_cert_url\": \"https://www.googleapis.com/robot/v1/metadata/x509/firebase-adminsdk-bftb1%40resume-maker-7f707.iam.gserviceaccount.com\",\n" +
            "  \"universe_domain\": \"googleapis.com\"\n" +
            "}\n"

    val videoDownloaderAJJson = "{\n" +
            "  \"type\": \"service_account\",\n" +
            "  \"project_id\": \"video-downloader-f533a\",\n" +
            "  \"private_key_id\": \"f7b9f9e485a52090572f29f1f8e46d5d1d61ec5c\",\n" +
            "  \"private_key\": \"-----BEGIN PRIVATE KEY-----\\nMIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQDvcCs1J/74rtxd\\nBw/+KQXh8tfCEL3VlcjARaDJVZKLnkCYDoTvjhNfCXilltKbmS36+dQGRkgtjlYf\\nU5dEHpKR3s7XJ6blTGD+sBfpF+MDTGxuQx7BpiafduMDWHDycJd0KYF9JG/atdSL\\nQBt0jeDTpmOtp2CrCYhRsbcIHeTD2Q7utRNjjOC+H0xuGOvsTFBQjtQi0GcgO6y2\\n7uvoxzUfP6jkx93PwKXrnePj/RsdayNtDRX49iV8vIpzy2HlAWvtJdJiXYK7dwRw\\nMBDzagIKnpFo6eJRkAj2qMz9F8te7AIZfNQrFxmh4gsq8pi/wnu1DWfEu+dKYfII\\nRqQDGoOrAgMBAAECggEABfZlHQ3B669vDWH/o/ShkN7bQJnqIEd6mE8jkd/vpkpq\\nkV7LMKv5D4TM3FLFK9rEqltOTFmzsm649k6+lZOtUrSZsgHqxgsA31bDQaq2nH5q\\ntNQ3D9tzWsU7Ifox1de37cyazOL7ZhbhFBakmGJwFtUt5kUkwx2Zp28lf64+5CGX\\nSMSe6YU8aORq8nRGF1YjGPMXNPmF2vbJrWnzk6JKD1NKUiy399QttQ5LVLfX99YP\\nlkkQXdqqHR8A+WghRLKdL0ocDvpDQlTgv67/5atFypv+PdtxKXk/zh123LM425U7\\n+uckdkX9eRCvqgYtIx8SIG7nfphu22D/4lDom8kLAQKBgQD6QYWHys2nSBEZiBlQ\\nh6rrI8x/MMnWX2lNE0n+HXltgHwiGbDBnBMLIoG4q5Qu7yk7yTwuaHDaJNnVFOOx\\ndlbs2BUx27qnDAQwK3Ydo8ZFABq1jxhYX2sAVSNRkA3FUimK2KAq+X6uTxGdBEdD\\njRFKnVn96OOKOksH98BBRnIerQKBgQD07xU+FZYjKqGszQXLxJg6psTRK6L7+JBj\\n//ART2c9U+KkDcAvkSU08eTkeSqygWPgrwIOot5lutj30O2LSGjyPBPd2HfXMzEX\\nUVCavFGggrSqnpLyliiZC1yLZnANxEZMkK+VhUoHFFucKENOuE58duliuLgivUna\\nfFJ52AGutwKBgH4K4iYyjsHiGjqxwY49xmgH78df20iNZYvcWzgRwEbWn67NIalh\\n4nWJO6y3PjslWa8y+4ykLbKxPMWFb+jBoaZIbuRdtvTLqJBaU3M6OXInS0yGdcyM\\nwme4ecFqvITVjPbRhFogrx071bMvpHTxZ/QcrGamFXRZR9ELh1lZEcFBAoGAPFAr\\nQPB72gkDatPJm5W7jqXGTWObbMSWealqajjNSVLAunkQXCY3rUPrgz86/l3SRF+T\\n+Bqu/Qn3p35xIB0iipO0qKpHSFy4t+80FAZPa2EEMAeAU/AZ6yXbEhCVgy5TyULP\\nmdgKlJe0v01C1b2YxhlZ+w9VeGh4KS73+DzynR0CgYEA0GgQN0uMNpDFWZa5KBn0\\nvQzE74wNNd9JjU8hVqHL7vdgAbBxkA1Oylc+iykk1Qtfxphl5UOsguGiWlLF2nHE\\nle8Z/ZBTbPkHczmZPcJJlzcreIvl/ppDbSgVJrxjQCnU/LCf3gtqCuer5rA+6DHB\\nfWv0G9Hx0A36wQHZitjBoWI=\\n-----END PRIVATE KEY-----\\n\",\n" +
            "  \"client_email\": \"firebase-adminsdk-f9t55@video-downloader-f533a.iam.gserviceaccount.com\",\n" +
            "  \"client_id\": \"107730552831027847399\",\n" +
            "  \"auth_uri\": \"https://accounts.google.com/o/oauth2/auth\",\n" +
            "  \"token_uri\": \"https://oauth2.googleapis.com/token\",\n" +
            "  \"auth_provider_x509_cert_url\": \"https://www.googleapis.com/oauth2/v1/certs\",\n" +
            "  \"client_x509_cert_url\": \"https://www.googleapis.com/robot/v1/metadata/x509/firebase-adminsdk-f9t55%40video-downloader-f533a.iam.gserviceaccount.com\",\n" +
            "  \"universe_domain\": \"googleapis.com\"\n" +
            "}\n"

    val videoDownloaderAAJson = "{\n" +
            "  \"type\": \"service_account\",\n" +
            "  \"project_id\": \"all-video-downloader-318b8\",\n" +
            "  \"private_key_id\": \"64ead1f5cb2fda8b4c6351e4539bd5f84405f9d3\",\n" +
            "  \"private_key\": \"-----BEGIN PRIVATE KEY-----\\nMIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCx74sRKCOM35RJ\\nRHMvInAKj7+ONiKhttC/44iTpxdyR0S9n1JXX+GTdyiY8oa0Sg7nyl4+H2mXLLxJ\\nVM1Mm7p6Ink8zB+oLwV++wgMDedKPVRn0Onv/CNja59tc6glVh7rZljAjKUhWs4z\\niHhUULw+IG6a4UfgSgDUUd8SNJWVtKaI6aQz7yFlp6145OydWzBp0jPqlDcjOJib\\nwRIphOzUB8au1qXRw/kfWcq08XQeP5+OWCAVZjW4f7wtMna+/7inXrlEuGk3prtY\\nG6NO0uHMpbrou0pcn94EvUc9WkqCwRyRqcnm8twoYAGRfPV28PYNye6CNx04FfCQ\\n82oB6g3XAgMBAAECgf9DGWDOF3w8ytggejlroJDuflpvWiIrT54GSHiul/G1sGWK\\nfsU/kDds2tFNA2MrNzhnuiOohKYlg2ppxrhCF7LEW+zmAGKNRLf1Pj7Km66wY/oh\\nokQfimumiGVbasvCqxnCvxC47ilXQ0lrYJUThV6K+2EwaSZPMyLOKUym36OwbZM4\\nF5aEJBIx5/Q+35/pFCGpvUzM1sAqCnpi0rvVfvE7WWC5qQVaD7Bva4KN9A8d3obo\\nWfGYQXooiwEFO524zSviZy3OxMI/flBT0La/zdIN+RxVg47YBbbqiEqcIHES5q3k\\nEYm7BXqtK/9Xqgbi69qJ1dAljMax7LmpPz6i6PkCgYEA2afW6c0B3fjyuJF7KIRH\\nbe+Cqk/Or6o6CK6QSwjbGaE4mc2P4/FqMQ5y3x/pCFkRoy8whys4l+AURQ+u3l9q\\nSxcfziOEXYR1imnHJ7FE4QzdlNbY4YrRhaozDtoyWh2Z3tC5sp4h2IHvCWb6rLM7\\nNe2O1+MWb8nGVDOTE6E24IUCgYEA0UhbCspfxeZXi3Mw/porg7lGqQPc9GRVLyA0\\nIcotYEL3lE6CyjUxsSCF+BfIK7zNbSeV8FzmcHuNtki+FSCrVU53qX/9ti/FBIeW\\ndtrN+I6OmE1sYpE8cZtdM4W+i+k97R6fmpIx9mBhT71BQPsggu982+wWRmGkK2+a\\nuQHYUasCgYEAyWRjlzH56EnRTLZQHs1GypIzdSMjO6dmy2G6YbNwB+cFWEq8OU3H\\n1FxqLcp49SB1EWk4ndmAJAdSuhQo2dmvoItlAngaoe1OVSRLAo8kDJi67l1dkFPC\\nSsuRMszyii+ZkHHRYVSwPIT9iNWgXOv6fYuyAFA/EnDA8mhGToN9I4ECgYEAqQIS\\nq9Mkps/OsQn0bheYvoaYHpPFEwQXmrgaAZOhM1TBVV5V1vBAUfee2OxztYaCKv1F\\n49dSLVJJ7gQupSc91eVJU3POMxu+slrA0vj+TxTo6OvVdIAvXNuH17zRVXGlleEe\\nKRiZCoto6pk+ojhrV/IJVh0BHBNsHbvCKlfoFoMCgYEAuW8eCo5e8qGXsqsth0ah\\nyH+e6koHfMiNTzvKBTvJDpGAhNrHHiowOfERaTs0uuoLndjWki5bg8tJjlvBdhJF\\nphw+gMd/uJgD765RSYm6FE1SA+/7ttAzFyFeLPRq4taeg7Msv8vLH7SmqxgqtkNH\\nkSWbLaLAD4mOgyyGWYTwPLk=\\n-----END PRIVATE KEY-----\\n\",\n" +
            "  \"client_email\": \"firebase-adminsdk-cd2fm@all-video-downloader-318b8.iam.gserviceaccount.com\",\n" +
            "  \"client_id\": \"103730686712107549547\",\n" +
            "  \"auth_uri\": \"https://accounts.google.com/o/oauth2/auth\",\n" +
            "  \"token_uri\": \"https://oauth2.googleapis.com/token\",\n" +
            "  \"auth_provider_x509_cert_url\": \"https://www.googleapis.com/oauth2/v1/certs\",\n" +
            "  \"client_x509_cert_url\": \"https://www.googleapis.com/robot/v1/metadata/x509/firebase-adminsdk-cd2fm%40all-video-downloader-318b8.iam.gserviceaccount.com\",\n" +
            "  \"universe_domain\": \"googleapis.com\"\n" +
            "}\n"

    val videoDownloaderApp3Json = "{\n" +
            "  \"type\": \"service_account\",\n" +
            "  \"project_id\": \"video-donwloader3\",\n" +
            "  \"private_key_id\": \"7ca5b9465c50a71a09b8e3ff7aec5e1065599b40\",\n" +
            "  \"private_key\": \"-----BEGIN PRIVATE KEY-----\\nMIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQDIsPjpHdZ05Db4\\n2ITFfUVOlCiMllkPIn+d4act+pWqei1F4Ihw/ArLKygpTALsWSLdmJudTLiAK1HI\\nrqjX7PYNQXEx3tOsS566og/WG8Yh5vQ6X5UD6C7Ongc16GZpyZvr7cu9UyNjhkaa\\nueiz7yvrZuTGuhM9kL1KppvB1YReNgZ0ZYaRkiHHcfyYlUGRLOR92s7Ue2rCr4/G\\nzUBjOCTZO+ulzRLEa0WfY/JrLtEWS96WfeCE/7ZieT1xmX2lD2T1NQ1xub4aGE5w\\nimU+pSjp97e+DcZDkWWdxhC1dNucjYWcc36NlGKqfjPn+Zn/ON4tbSh30zMX6Ejz\\nYloYdGKfAgMBAAECggEAEoWmy1kKIGqpmijdhB6OJXTuEx+TI57y+T7Iv6kXZA73\\nm7Hf1dGlK2AVyk3uHSMS4THC9u8MPiQBXcyk35zKjqmiCVC/53BpO19Wp9OTYzCe\\nDL8ikSQ+IaqbDsIepZfKUKl3OsdwBjDv1jrfO7AQtR6fcandubpghgG/cVHD8C/R\\nS8wGjwyyiSJHXcWN6JYnZ0HpOgBoGAmvOTJSmLzOYwYoCaLVSMuHW88rhHN6PIOn\\nmPgG2dv8Q1JojesLi26Dn0Mwh38IqWflGq0hOVdE0zdIhdmGN0hDCakpDCguv/AT\\nEXk1UFjmtBwP/PgcvOnCMEipkLxETX4Bf6fbhllTxQKBgQD1MgvHWO6UR+xxefzi\\n1LhTP4az6ToWz5h7ipn+E6DXzHEutcHBsrrJU0xIhChItG5Yh6Iscc2CpL44lCyV\\ne/O37Efa2cSXtBhNzoQLr2RH5fZWy/lud83PQUlnuinc3amjMOBPLD9QVIvYbvAC\\nsKeazTBNy/7lG9efunEP+wwEZQKBgQDRiORYQ3v5xX3yOE+LBdfstec51zrj+3rT\\nsfzLzLTcAh/UNCvIcKcE/b+dY/JWBDSqSFnRKCHsU52b0qDiC7Cn8bgx6JVMpCa1\\nNSKQORS6OdEDRpl+QYhySGqvO3J844z4gvf9b1UndIk9fAnLPPB9NetixSWArbAp\\nVP0XJbsQswKBgCZYSkFFpiHoUZC5fBPZIm5aa+1s1tnEY1tGpKh4V1oILdcZM5Dg\\nK5faf/6DNG2SUgNkSrdaoMICk4DzozlJZiboO6B9F+KFlptsZXgSWMNpsimGwp5E\\n/BmiYyFmmq9gtuu/dATNraUZY7lYOA6jo8JwvlIcSeN4hDMFjDLslseFAoGAK7fu\\nPORHt8OXFbTeE9myRbdmeVEI/ox4Ajd+0V7y1Xyz+2ivQfEPSCFRm5tA8uWJv4W9\\nB8Dh4xdHKT33R3K89y2eCvvGOul9Eg32GjVut7Rcgdx3JjqyJ3YonEtBBgHMZgWd\\njIlwMP1FrUh2GquqWdWoOUF9I64ZtWYAMJY0w7UCgYEAxwzc4CrTEpKlxdQeAYPP\\nNU1lvwgK+vAO7yOQtPoobWa9G6Jhha6J2gXtLWlV8LDt2yHEWYYFPoBClprI3VHf\\noyK2XVkQi1sNi7Cnx/7gnSryLpalkdcJnmbA/7s4CULtxOkwhrk/QrLVdJw3NwYB\\njR52rdOqBWON3nvOyzgiWrg=\\n-----END PRIVATE KEY-----\\n\",\n" +
            "  \"client_email\": \"firebase-adminsdk-24kgh@video-donwloader3.iam.gserviceaccount.com\",\n" +
            "  \"client_id\": \"116646607382143345814\",\n" +
            "  \"auth_uri\": \"https://accounts.google.com/o/oauth2/auth\",\n" +
            "  \"token_uri\": \"https://oauth2.googleapis.com/token\",\n" +
            "  \"auth_provider_x509_cert_url\": \"https://www.googleapis.com/oauth2/v1/certs\",\n" +
            "  \"client_x509_cert_url\": \"https://www.googleapis.com/robot/v1/metadata/x509/firebase-adminsdk-24kgh%40video-donwloader3.iam.gserviceaccount.com\",\n" +
            "  \"universe_domain\": \"googleapis.com\"\n" +
            "}\n"

    val prankAppJson = "{\n" +
            "  \"type\": \"service_account\",\n" +
            "  \"project_id\": \"prank-app-8d94c\",\n" +
            "  \"private_key_id\": \"09d6b60bc333a209754c5048b3fb0964da292edb\",\n" +
            "  \"private_key\": \"-----BEGIN PRIVATE KEY-----\\nMIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCNMNWVwQ8jdpcK\\nhXAWCuUoVm760byUCecF0cSNHPQ/kWAId4zigjAjXNaz1LqcHFxCZLF1c80MU789\\n9IwOCyvjrQ8EZpPpak9d6sBdeB+D2Mye8OO7b72dgP70u4Jrje80rAfJl/9Gxoav\\n5KdkaTq2M4RfMIu6M4Gfi15vXAQZGHPi7P903TF2q86lY0NdOUeoKk9ZV7LKJWuY\\n8LTi6sKVeIB6pN/MTzm4eA4Q1lU1sQxH0LCf+bmHupo/DnPV+pNqYIqo76NidIWp\\nJXNmkLGGo2SZ5IFA3y+rWkKbtRvxszT5uK6mijiVY8UlA4XO2i0i4+KnHTZ+1ssE\\nylXp+smhAgMBAAECggEABbWRkXBrgQrbgTP+TA835H7C6+wIFNwQpjTXs+rAOq4m\\nz2OBhCrxBjZhF9z/Mxms0QzQJeMfScNngo/CtmeqaEFiz9H+YwF8QPHhl6CoSj/S\\n8w4OcLwhk1P4cKOAxYIesocj+nl7EQeCl0Fm/mxd5ikPo3zA+FrQVUgAsyk/S4IY\\n/zmqyCT1IO8qkvx5WY9CjK3yG8GxRzdNa0/Y7PSRpWS6FgNo0mPFWhdT70g0G3fa\\nAYNazVs8Nif4nFPfyUHG/GKDQVf4I2NK6EV5H0pj2Yrx5MCcf13DTBmCeaElbDOX\\nLFv/cq6ARWCqEYNW0Gk8FZmkDOZkNsdlVN4SCSnFEQKBgQC/2GWhHc93R/r1Mqbu\\nkV345ptMGnOZn15ZXMcOCfZrY7Qx9BFTMUU852WBwMNoEcuLibQvCJsdNscrXc+e\\n7N20X3Qb2geP+e+visyLIWQFFmhxdsR2QrinHQu3MBDODu/kJSUXvLuALZhZriTM\\nVWv402bORgKmkPHz6tGDX8PwGQKBgQC8Z/lhf28K0G+1Hp+8thhErNq2OB/BAvyG\\n1EA7vo8Pn/wD4N/U2aS39jTEM6jzLWIpHVtnMNtCXgXNPvtYVt6GM9/WSh+M8BCA\\nJ1/6PJNrR5bY7Foh10zHkaZvnkPV14YXTSp/m23Reh1f50Yevny8MgUL9Htaa4+U\\nVTzpQC42yQKBgQCJz4NB984e24A1P0uXOKmOsOmCA8Zi5o66FuGO/i0b+6Vn9PG1\\nF0GrfHX4fWZhjdbvx929o6r5k24DgwIwIespNSCNGVQxYtOBAG3qy/Ozi+M/DpgW\\nc9t9gGn4D/kibKx68QvyP0tZymcUlPouJnbHaeUB7FzfFmQYWehjPRndkQKBgHOt\\n51mss9JQ/nWXkv58U9Q+yZ8eQKjym3hxc+r66r3uPf9noCcBZvioy+c3zOFamS2j\\nX86xGb7bGfbWV976n3CJA0OAiXSwpYD6LBzp+p3g+8a+/+xNVFAopqdb5kyzIxrF\\nf3WQSlJXBxguWUhhLxciIyUe/GodJrAt0dNpW7a5AoGAeDExrkF7krx6b6CH57a2\\nvtZ7A8VRvaHV27daP1/ApuahbWXpl5FHamomt8aac29+mJwYrdOP9GoKUIZ9Aqx9\\nyZMd6aDqtod8LHlJx6ALwDZvgeryurHlee6tVpBgjDB6NwRS1vIGn0Jj/7xHI5zg\\nGNVaT0zSJPIdl7xCL0PGyLA=\\n-----END PRIVATE KEY-----\\n\",\n" +
            "  \"client_email\": \"firebase-adminsdk-nfh5j@prank-app-8d94c.iam.gserviceaccount.com\",\n" +
            "  \"client_id\": \"100779964781762823733\",\n" +
            "  \"auth_uri\": \"https://accounts.google.com/o/oauth2/auth\",\n" +
            "  \"token_uri\": \"https://oauth2.googleapis.com/token\",\n" +
            "  \"auth_provider_x509_cert_url\": \"https://www.googleapis.com/oauth2/v1/certs\",\n" +
            "  \"client_x509_cert_url\": \"https://www.googleapis.com/robot/v1/metadata/x509/firebase-adminsdk-nfh5j%40prank-app-8d94c.iam.gserviceaccount.com\",\n" +
            "  \"universe_domain\": \"googleapis.com\"\n" +
            "}\n"

    val frenchAppJson = "{\n" +
            "  \"type\": \"service_account\",\n" +
            "  \"project_id\": \"english-to-french-221bd\",\n" +
            "  \"private_key_id\": \"c2950dc6fae5f890930ee4287f1b2679dfb000b7\",\n" +
            "  \"private_key\": \"-----BEGIN PRIVATE KEY-----\\nMIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQCXvgQijuGf2HbN\\nMe2AxzvTf8Mome4wC2Z7iwhTFZucm9JfHOBOgmHs97wmmdydbkfzGXeu9XX1xwF2\\nL9S3bbEx5APOtkf8gkYebTtOFEw7EhJeO/0QbDKf8QSRosgi1WO0shBjXBSZKAEz\\nFgCZRj9MOQn4aQNnZ8RutEa1Cj6tlb5rY1XzVC5DxXjq0hnJQsFGUPYYvDK9fyc3\\nxj/uJYH8URNUHnd+x0tbY0ZuuOFQt3kdbd3rGPHY5c/Z2GgmnCMFg5WaH1S0O9AJ\\n/R9xVt+NEhhrtPLUpc61TWHVCHIvKLjucs0nU3znRQTqFixGi3p8NeJ/JOErvfNl\\nbYgAMHLpAgMBAAECggEAIEsCz8T3HODBJbmsqRWddI0R4DPkJiri8ENeLephD9L0\\nkiPP0715MChnzRI9Cm8EFmcS2rPn2vqzY67ZtwC771luewE9cC5cVFDcSGlW8NJP\\ngOkE2gggvPuaxJCvRYSCv9uOU8ruokqKeNADqBr0URkpd0mH/Stu+T1Z9+Dahm/O\\nFG7TUMsWxsMXoGOaT7EL60ATC0w+OgDN1Jzfoic+TWecHrUGUkC1UdA9SGh57cb/\\nDDurcpdGHBx9l3rRtIC3grlBl90dsjQAB0XAuTysrP6LUHKYfs1AFGuMFeAZcpTl\\nLl4d4Tk9YPLNl1N3tfSNXLYHNx0xQBOgMBZ17mCUhQKBgQDPHXvUYmb+uLvM5QUY\\nbIo1zSbi1zyhzH6Tlhjsj9MXvHali8eTSzWx1oekq7lDPRRBwRktdlI8/TT6ow33\\n9TcZilg056/E8LS5Aw01mHV6owTQ26qaXVRzCKok5ab6F6yrb6I0g1wGvf73jKIs\\nUbkNHGM8WL4ldxGGKsbQlRVcdQKBgQC7jrxHyZJG/7CjnKQ7GxYiYIS6p5Zhfn/Z\\nC+8rU6j2srztca7z9pMwzdTMKdFX37Qt6t7qoIxquZXnDQj6paM0ag2fjRM/zdlF\\nB1FEjXUiWONpN2piR1VqrSUIzwSITz2KVfcWIryqGPPsL635F9C4EIuq4Nxop3lc\\n96TgRSb+JQKBgQCrpBuDHymL3zyDySg33XuMqr+XLhipXfdoB/QP2AFwolcRSo3S\\nm3mcL9WpukaGWo/3Djf3XR86O/0z2P0yiJ1pJSWEcp1P8MtUqBrCV97EC2VqUSFJ\\nXB8oVf3rJgcDK6uFR7Z9Hn+ddsdeD8Y2RGO/Yc87q6+pDMwRDFJHecWCIQKBgQC3\\nZXu/ql+JYy4C3gFM9lBvbvd6WLLYREyZHG1SbWyzRdUtTNNpJHuK5kmlFWLpTQov\\nOBGfVTvYg/4LPpjAFkT+1JDbqaPf6NYCBIS3xqZ53ncIBDLXRK9GL2YeNedVrj4b\\nzbFdCLx4iwvAsGKqRlpGEY+wmE2NW+11NYYX8iaNrQKBgG+4wPu5O8Vm9tKPekdN\\nzo+gR/a95cYAh8EOtTFvm3HRRfm7MknJqSlL0huWb5I95kihdoYaYaxDHKrvg9l0\\nhGfoYLXiNDt6vQelhx2gYOQJD4TFbKTyiuD0wOHlkjhl6HZy5WRMG6NLDLByK4Vx\\nHSJCSV2x6L6q+WxgEjK4fHye\\n-----END PRIVATE KEY-----\\n\",\n" +
            "  \"client_email\": \"firebase-adminsdk-8822g@english-to-french-221bd.iam.gserviceaccount.com\",\n" +
            "  \"client_id\": \"113516110266966985502\",\n" +
            "  \"auth_uri\": \"https://accounts.google.com/o/oauth2/auth\",\n" +
            "  \"token_uri\": \"https://oauth2.googleapis.com/token\",\n" +
            "  \"auth_provider_x509_cert_url\": \"https://www.googleapis.com/oauth2/v1/certs\",\n" +
            "  \"client_x509_cert_url\": \"https://www.googleapis.com/robot/v1/metadata/x509/firebase-adminsdk-8822g%40english-to-french-221bd.iam.gserviceaccount.com\",\n" +
            "  \"universe_domain\": \"googleapis.com\"\n" +
            "}\n"

    val newSpanishTranslator = "{\n" +
            "  \"type\": \"service_account\",\n" +
            "  \"project_id\": \"new-spanish-translator\",\n" +
            "  \"private_key_id\": \"ab350ea844d4a73946c242a4d8a4d376bb795bdd\",\n" +
            "  \"private_key\": \"-----BEGIN PRIVATE KEY-----\\nMIIEvwIBADANBgkqhkiG9w0BAQEFAASCBKkwggSlAgEAAoIBAQDnWpkyGo5c7Oz3\\nTHAS+m3MU7tkIgjZWTmvJWfvPy3TIuggAZoz+UNGFNExHSsbRQ2l5zS4gGyTc41Y\\nEytZD6NLRIQfjBJOw2xVgp/fx2SVJoJ5giUw/398cKVIFxSRXEABK/CuIB+mKfLD\\nWugWMHLUHxfYvwl8Enp4Elt3BewlH0tYg6PHg9gg0Y3gbajTIZbH9rjiAjKo4o4e\\nUj3pWWyWA4+GHCVBvXuPf6DwIJxYPgbCrrLS2j2QhfRK97S8SkCKX6lMXYbYKOsB\\nV656p6eCkY48ImGY+VyEpMJ/6U/KJpuYAPVlhGloKw67L4egWDqLIW6gLmOSqF76\\nKK9hBHD7AgMBAAECggEAUbnYajGlXsA3SXjQEnQyuz5M8Sdwts7lKLDvET3hQzeO\\nhlfqkDeagzQxXccvBhgTpSqSniaHtGLaaGWFJ5X1mk4e2kIR6Y7xQxe8wEFgj6ul\\n5aSK3M80ytHEIT49/sd2uLM791bTt1AUONxxJf2BYtuFAgUiJZkleCsL8nS+IbJL\\nax/keICZEYJ/7bsvwLCcgxmiQSGU0cyH1R8odrs87C+XyX9HToFpFkdOVw6CxKMz\\nvAEh+XvhU/L/wO4SntQ8EcOFZzj31oU1cJDeiTUsbXNmuIVI0a5laxBRCAoF4QK+\\nYfLEptDPvGX7l25PD1Re3dkBYPDHjoGn9othP4atCQKBgQD0ovMi8tIQdtjJywMZ\\nm1xFOh0Xp06x2N0i2RKgT/tT1eQFb1bh3bxd5XAvPoaC60mWAGGA5QuryRuMi36j\\nSnK79lTk9dvgga9NydKXMs9bb6CniXPSgeJT9aLh+I4+jyJ4wSOaUSz8o/Pd5rTG\\n4vFuIJgRZEBHA5WfLu4rr2dBvwKBgQDyGbNoAGqYJbENEBXI4sa1qfUgcPa8QVwx\\npuZ+ePXY4wQa7z/Gc1VqDibKmxb/4V9BS+VLuynjHHrfqPBgScUV6VXvr/5Qrapk\\nBGVl5qkpYO8QTGWVowZHmva6znfUY9LhUGCpNSrHPUen7ey4ePthaDRtK0Z4ICv9\\nMiEHRaVnxQKBgQC2BcS4/UmV3IgjZX1yASofjET3Q5KHO+AWPMPiKoDLeTuHW7ee\\nqXituLjHPlOhd+YxySjDWilb8XAhG+3nG87Q0lGKZvDqVDQWwhOCUtj8pMs5vUlD\\nmUbIx90hG+ri22d/x91wxfOeK3OZaT6bOWMAWRos3pYBAMbEQYwPTxyaSwKBgQCB\\n42oOnVKTKH2yDXQyoACOTI34BsNJwyNMfEfjiNAVuc5lCQFFXnFwAgGr58NSKz8o\\n0ChIFjVl5MzDnGbCsjFsDREPFHQ0Ishs+rLQFg2h5qC8NNC3lIx09F31YXqG17u3\\nKKGDhsPZuzXrkcnUOwxbeUXPYE1he5k+MZvow+P3JQKBgQDLft/Df9bAiiNecfvX\\n66MgYUu+RgXUOJLQ68yYk8NL07Z87CdYn85GNOAVDsN6MaRQqnaoc/YN72nrMzSj\\nkUy6dq3mZtLhHMXVlEU/NYcKPHpr6/9brMMxc5BpSpKTi4obvUgi86f4JWPhhDDU\\nBfetnwYRc9LdRyQOB7+dzn/JGQ==\\n-----END PRIVATE KEY-----\\n\",\n" +
            "  \"client_email\": \"firebase-adminsdk-v196i@new-spanish-translator.iam.gserviceaccount.com\",\n" +
            "  \"client_id\": \"102899247567072673672\",\n" +
            "  \"auth_uri\": \"https://accounts.google.com/o/oauth2/auth\",\n" +
            "  \"token_uri\": \"https://oauth2.googleapis.com/token\",\n" +
            "  \"auth_provider_x509_cert_url\": \"https://www.googleapis.com/oauth2/v1/certs\",\n" +
            "  \"client_x509_cert_url\": \"https://www.googleapis.com/robot/v1/metadata/x509/firebase-adminsdk-v196i%40new-spanish-translator.iam.gserviceaccount.com\",\n" +
            "  \"universe_domain\": \"googleapis.com\"\n" +
            "}\n"

    val satelliteMap = "{\n" +
            "  \"type\": \"service_account\",\n" +
            "  \"project_id\": \"satellite-map-e2e5c\",\n" +
            "  \"private_key_id\": \"8966f37fd75c9cbe70caa00ef3f45826f3e26462\",\n" +
            "  \"private_key\": \"-----BEGIN PRIVATE KEY-----\\nMIIEvwIBADANBgkqhkiG9w0BAQEFAASCBKkwggSlAgEAAoIBAQC2Mv9bP8bCBg+C\\nNwbUbjNJY7rhp+rt1appQPbd+TP57gkEtYmJaE1nBIbaRHHWX4Vlx6EHAcuLR/UE\\nPBDvD684qxofaUWjNhJQh0DTVX4nGKcpCx/8r2PD9ZdDXGboDkxYf3Tk2qEh1VQv\\nm8o6zgfSLTEIIR2APRK5GEk5tQjQdmRx5Jqxhtpfl5EH0tKlBFO0j3bts8gF+IQk\\nqVuHmdBqCBemAGSHUBjrZhSQvSF1c3nI4EpguVkFp/3gNudHs6kzr3dc2m1Asbgi\\nvU3nMMmJUgyg33FOFZGQprDOrW/C7ke5aovR3JCDNscBkR2qUnNpOAQj1Q6X5+5Q\\n5c13zVnhAgMBAAECggEAB3RvuVKTNdYcpVXODDwUEiEoANqnhKK07ciQMUXkiAni\\nyZQJ9BrV6+yl/eFGDSDsat0vrAM5SlIf5tP0V2u7XiS2FWnvxP1N44idMOhzGHNs\\nR4Qig2rDuL1gOovZ1A3dttNEO6bsZ998KdSEgkJy1Hkv4+bC97/H99XUDS3olero\\nf+K1pQ47ohR23d1f7DPqfj6zOD74CkklVlu4N65cvC3OeW54OiaCLr83Hi7VuLU5\\nr1A3b2sGZX9eY5MpDNXU7jFmYWQSIG62YABTRHlOSJfDK8XRdo7xY/QXIKUNjef+\\nQ54UcWMQo1G3qfh3rlqOOxT0mXJcm8uUOiRj/RTsIQKBgQDjT4jz+gCvom4taAgn\\no2dprauNLJEQ+jBQBTayuP78l48TGadCKlgMLHfw2/m5DXo/NbfDAlrhZrC64Uvj\\n/tUyAJF7tE9F1v6KnjwwzIA6EA1I+QPU7huVadtaKXNf7WjrhUs9FNkY9NQB8hXa\\nMMu5kjsSEF2B9Qbqn2IWLcNOKQKBgQDNMeZE7m4vrGXHQynrJ28eO6qKJb3rk867\\nQj2qudUqviJFA8kCOfUCvrOI0UPrDSPRdbcu85c9w75rt/rZR1pPrFTGdFOjF7Ub\\nBiHPXS1EHFNAGJuTjkm02JtnwniG+7Q4GxObWvdXD2DQc3kBbWEOLGo9gX+osGrq\\nzXnGVAY0+QKBgQCt51x0o7DArjkyneOXR8lHLWoQ4Ka/YVly7vow852I6/628ypm\\nUXT5I1BDwlekPu5my5ciJ3wV8/WDk/f2nzDGR28GQCVh3iDxNiwAfYQgZ8VyLajD\\nz8LkpY7+xLWTD1P01A6C1Z9eG3jTYD1dp3VFLN3qbQDM+wPmnjdxlmNUOQKBgQC8\\ncBvQp8nGvCKHuJVRX9h6wj6eOYTNR+LtMyrgk2JAq3VbPdul0MXBrJHBjrQ5ssp2\\n/Ayq8Iau8Qj5cW7LhOxaCJ+d1IxOVWI7HAmGnkIIr56AWVjeTChCDT3CLuRyyco6\\nUBtUa1iDuhqls7WnauRbmMxECZ3Ls5+sW+B+EwHUOQKBgQCNDHowHtJKRysY/SZt\\nZLlQkIMOarC+W9xOP2itYZJD8PiT0Z82MQ2F4PIW27Q8l4m5qfxj8MS3iG400FRe\\nbtisyjKvsRsMSWBN1bSkSbHBYjc1F+VA41RMzr4J1tK/gKUKLMiyTg1heb8N8LQg\\npv9SNqIRv1Lf27A4r5B/hLmhFA==\\n-----END PRIVATE KEY-----\\n\",\n" +
            "  \"client_email\": \"firebase-adminsdk-v8570@satellite-map-e2e5c.iam.gserviceaccount.com\",\n" +
            "  \"client_id\": \"112093974944380003257\",\n" +
            "  \"auth_uri\": \"https://accounts.google.com/o/oauth2/auth\",\n" +
            "  \"token_uri\": \"https://oauth2.googleapis.com/token\",\n" +
            "  \"auth_provider_x509_cert_url\": \"https://www.googleapis.com/oauth2/v1/certs\",\n" +
            "  \"client_x509_cert_url\": \"https://www.googleapis.com/robot/v1/metadata/x509/firebase-adminsdk-v8570%40satellite-map-e2e5c.iam.gserviceaccount.com\",\n" +
            "  \"universe_domain\": \"googleapis.com\"\n" +
            "}\n"

    val appList: ArrayList<AppsModel> = arrayListOf(
        AppsModel(
            "https://play-lh.googleusercontent.com/VkXZnvYkBnDghgAQSaKkLBNyxxSMYUTCUv2R0dvxqIshHc7pUmtvarv2OqTV4UOF8Q=w240-h480-rw",
            "All Language Translator",
            "com.language.translate.all.voice.translator.phototranslator",
            allLanguageJson,
            "all-languages-translator-d99a1",
            "https://play.google.com/store/apps/details?id=com.language.translate.all.voice.translator.phototranslator"
        ),
        AppsModel(
            "https://play-lh.googleusercontent.com/_67pBOVXNF75atOy58u1gPEYELSy8O5ugu9GnbvcuSxHd72sazd9VOT2FyuZ9B3cWRo=w240-h480-rw",
            "English Spanish Translator",
            "com.traductor.englishtospanishtranslator.Translatoralllanguages.spanish.english.translatespainlanguage",
            engToSpanishJson,
            "english-to-spanish-trans-73952",
            "https://play.google.com/store/apps/details?id=com.traductor.englishtospanishtranslator.Translatoralllanguages.spanish.english.translatespainlanguage"
        ),
        AppsModel(
            "https://play-lh.googleusercontent.com/-XtIUcOolfHMc04oqTbffq628buUzTwlWmrA0otZaXmoihhA8apELS8PWKrRh2-2Ug=w240-h480-rw",
            "Party Invitation Card Maker",
            "com.invitationmaker.cardmaker.wedding.greetingscard.partyinvitation",
            invitationJson,
            "invitation-maker-2-pro",
            "https://play.google.com/store/apps/details?id=com.invitationmaker.cardmaker.wedding.greetingscard.partyinvitation"
        ),
        AppsModel(
            "https://play-lh.googleusercontent.com/poBhF8T_QzwG30UkqpMjkR9GzQcWdNs9s2yFMaM-MKvTUyIbLja-pAQKQ8XD3ihqFPw=w240-h480-rw",
            "AI Voice Translator & Camera",
            "com.voice.translator.speak.aivoice",
            aiVoiceJson,
            "ai-voice-e5f54",
            "https://play.google.com/store/apps/details?id=com.voice.translator.speak.aivoice"
        ),
        AppsModel(
            "https://play-lh.googleusercontent.com/S-z_iouErVXiupM7ggU9jblp0D338EJ07uuKzS5OnvBFSPY2R9DHoOQD8AjvbAIfK0Q=w240-h480-rw",
            "AI Translator: Voice Translate",
            "com.translatevoice.translate.talkingtranslator.translator.ai",
            aiTranslatorJson,
            "ai-translator-voice-translate",
            "https://play.google.com/store/apps/details?id=com.translatevoice.translate.talkingtranslator.translator.ai"
        ),
//        AppsModel(
//            "https://play-lh.googleusercontent.com/prrg_I4-RV1oEDJP_1ianK3jID0L3Ie9IIHkdZRS66sWu-9GBjhon9zgLC9Mb5v1vQ=w240-h480-rw",
//            "Street View 360: Hd Earth Map",
//            "com.live.streetview.navigation.earthmap.compass.map",
//            liveStreetJson,
//            "live-street-view-maps-3d-earth",
//            "https://play.google.com/store/apps/details?id=com.live.streetview.navigation.earthmap.compass.map"
//        ),
//        AppsModel(
//            "https://play-lh.googleusercontent.com/Y4g3lNjvTLM16UIbD3aua7ZcijSb4FprSulr-70gJ-R5-OEnW-Kxt0Ln34DqE7huAeU=w240-h480-rw",
//            "Live Earth Map: Street View",
//            "com.live.earthmap.streetview.weather.maps",
//            liveEarthJson,
//            "live-earth-map2",
//            "https://play.google.com/store/apps/details?id=com.live.earthmap.streetview.weather.maps"
//        ),
        AppsModel(
            "https://play-lh.googleusercontent.com/if0f7bXZeYVRUvesjx1EgD6zwDnmFQx1Folt7nfvUwsNRn5cbQJ659q-SqcTSO14VJY=w480-h960-rw",
            "GPS Speedometer - HUD Odometer",
            "gps.speedometer.gpsspeedometer.odometer.hud.speed",
            speedometerJson,
            "speedometer-6765c",
            "https://play.google.com/store/apps/details?id=gps.speedometer.gpsspeedometer.odometer.hud.speed"
        ),
        AppsModel(
            "https://play-lh.googleusercontent.com/CKV3jC722nFzCoStznsWpqo2_WM6pSGFDg9tg17YO5sYhR47CXwtCoo7HI16cZCIAQ=w480-h960-rw",
            "All Video Downloader",
            "com.videodownloader.hd.video.allvideodownloader.free",
            allVideoDownloaderJson,
            "all-video-downloader-b2988",
            "https://play.google.com/store/apps/details?id=com.videodownloader.hd.video.allvideodownloader.free"
        ),
        AppsModel(
            "https://play-lh.googleusercontent.com/s3PRU53UGWpgE3WcRcHZm8RPQxLyfKJjGxCgVQzdFi_QlThFcyFNSGBImZdufY31au6F=w480-h960-rw",
            "CV Maker Resume Builder PDF",
            "com.app.resumemaker",
            resumeMakerJson,
            "resume-maker-7f707",
            "https://play.google.com/store/apps/details?id=com.app.resumemaker"
        ),
        AppsModel(
            "https://play-lh.googleusercontent.com/-gLD00y4MEfFlkJ74ccAd1QEY52AirFwS36bCeOG4xCT5j21p2A0BR7Jptyy6VQgIQ=w240-h480-rw",
            "Video Downloader AJ",
            "com.video.downloader.all.videodownload",
            videoDownloaderAJJson,
            "video-downloader-f533a",
            "https://play.google.com/store/apps/details?id=com.video.downloader.all.videodownload"
        ),
        AppsModel(
            "https://play-lh.googleusercontent.com/6g08WrrmVBJ_uaYeWtHDIcar-lOe5Iq-gsj5ixffy7_1quk_ZKPlc09Ur--opHxGli0=w240-h480-rw",
            "Video Downloader AA",
            "com.vidma.vidme.videodownloader.allvideodownloader",
            videoDownloaderAAJson,
            "all-video-downloader-318b8",
            "https://play.google.com/store/apps/details?id=com.vidma.vidme.videodownloader.allvideodownloader"
        ),
        AppsModel(
            "https://play-lh.googleusercontent.com/kIFDZMNOiaOw3pIuG2FSuXUitm1wepmeqeC6u_bUjz0FMxiVLhwOzADlP-J209z2394=w240-h480-rw",
            "Video Downloader App 3",
            "com.video.download.allvideodownloader.videodownloader",
            videoDownloaderApp3Json,
            "video-donwloader3",
            "https://play.google.com/store/apps/details?id=com.video.download.allvideodownloader.videodownloader"
        ),
        AppsModel(
            "https://play-lh.googleusercontent.com/KbK4RDzNQHxT9XKH13zq4EYYpfqLetOkS1d4OqF81JojAtRSKraN8NcvJ-_tQ1iolD0=w240-h480-rw",
            "Prank App: Fart Sound,Air Horn",
            "com.prankapp.funnysounds.pranksound.airhorn2",
            prankAppJson,
            "prank-app-8d94c",
            "https://play.google.com/store/apps/details?id=com.prankapp.funnysounds.pranksound.airhorn"
        ),
        AppsModel(
            "https://play-lh.googleusercontent.com/5yd7dm8aanKgzs8J4MpUwNsDcMgdYkbXolaq64UU6joC73AxNTpXn1vZFwSuanWJrw=w240-h480-rw",
            "French to English Translator",
            "com.traducteu.traductionanglaisfrancais.franchenglishtranslator",
            frenchAppJson,
            "english-to-french-221bd",
            "https://play.google.com/store/apps/details?id=com.traducteu.traductionanglaisfrancais.franchenglishtranslator"
        ),
        AppsModel(
            "https://play-lh.googleusercontent.com/1XoTjJxR1remciFngJHlGA3XyFnqKoiOLB5u2pwtwIm7lEwV3qGZz72h84kBYiBIkOA=w240-h480-rw",
            "Spanish Translator Dictionary",
            "com.traductor.spanishenglishtranslator.translapps.alllanguagestranslator",
            newSpanishTranslator,
            "new-spanish-translator",
            "https://play.google.com/store/apps/details?id=com.traductor.spanishenglishtranslator.translapps.alllanguagestranslator"
        ),
        AppsModel(
            "https://play-lh.googleusercontent.com/RG8yN_sWVXm6AwXQzI38FSlemempO69UU-L99v9L6_q0ZbVBhnE1ICfETkOCh0t6cA4=w240-h480-rw",
            "satellite Map",
            "com.liveearth.streetview.navigation.map.worldradio",
            satelliteMap,
            "satellite-map-e2e5c",
            "https://play.google.com/store/apps/details?id=com.liveearth.streetview.navigation.map.worldradio"
        )

    )

}


