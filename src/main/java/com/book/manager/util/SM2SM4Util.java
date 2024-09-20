package com.book.manager.util;

import org.bouncycastle.jce.provider.BouncyCastleProvider;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import java.security.*;

public class SM2SM4Util {

    //使用SM2公钥对SM4密钥加密
    public static byte[] SM2EncryptSM4(String sm4Key, PublicKey publicKey) throws Exception {
        Security.addProvider(new BouncyCastleProvider());

        //使用SM2公钥对SM4密钥进行加密并返回加密后的SM4密钥
        byte[] encryptedData = SM2Util.encryptWithSM2(sm4Key, publicKey);
        //System.out.println("Encrypted Data: " + Hex.toHexString(encryptedData));
        return encryptedData;
    }

    //使用SM2私钥对SM4密钥进行解密从而得到SM4密钥
    public static String SM2DecodeSM4(byte[] encryptedData, PrivateKey privateKey) throws NoSuchPaddingException, NoSuchAlgorithmException, IllegalBlockSizeException, BadPaddingException, NoSuchProviderException, InvalidKeyException {
        String decryptedData = SM2Util.decryptWithSM2(encryptedData, privateKey);
        //System.out.println("Decrypted Data: " + decryptedData);
        return decryptedData;
    }

    //使用SM2SM4对数据进行加密
    public static String SM2SM4Encode(String plainText) throws Exception {

        //加载SM2密钥对
        KeyPair keyPair = SM2Util.generateKeyPair();
        PrivateKey privateKey = keyPair.getPrivate();
        PublicKey publicKey = keyPair.getPublic();

        //获取SM4密钥
        String sm4Key = "nFImeDLxQQ1MLbpldu59xA==";

        //使用SM2公钥对SM4密钥加密
        byte[] encryptedData = SM2SM4Util.SM2EncryptSM4(sm4Key, publicKey);

        //使用SM2私钥对SM4密钥进行解密从而得到SM4密钥
        sm4Key = SM2SM4Util.SM2DecodeSM4(encryptedData, privateKey);

        //使用SM4密钥对字符串plainText进行加密，得到加密后的密文cipherText
        String cipherText = SM4Util.encodeText(plainText, sm4Key);
        return cipherText;

    }

    public static String SM2SM4Decode(String cipherText) throws Exception {
        //获取SM4密钥
        String sm4Key = "nFImeDLxQQ1MLbpldu59xA==";
        String plainText = SM4Util.decodeText(cipherText, sm4Key);
        return plainText;
    }

}
