package com.facebook.msys.mci;

import android.net.Uri;
import android.text.TextUtils;
import com.facebook.common.dextricks.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C06D;
import p000X.C0C4;
import p000X.C0DH;
import p000X.C18960nH;
import p000X.C18N;

/* loaded from: classes2.dex */
public class DefaultCrypto implements Crypto {
    public static final Crypto A00 = new DefaultCrypto();

    @Override // com.facebook.msys.mci.Crypto
    public byte[] computeMd5(byte[] bArr) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(String.format("%02x", Byte.valueOf(b)));
            }
            return sb.toString().getBytes();
        } catch (NoSuchAlgorithmException e) {
            throw C18N.A0r("MD5 algorithm was not found. Should not happen", e);
        }
    }

    @Override // com.facebook.msys.mci.Crypto
    public byte[] computeMd5V2(byte[] bArr) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            return C0DH.A00(messageDigest.digest(), false).toLowerCase(Locale.US).getBytes();
        } catch (NoSuchAlgorithmException e) {
            throw C18N.A0r("MD5 algorithm was not found. Should not happen", e);
        }
    }

    @Override // com.facebook.msys.mci.Crypto
    public String computeSHA256(String str, String str2) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        int i;
        try {
            try {
                Uri uriA04 = C0C4.A04(str);
                String scheme = uriA04.getScheme();
                if (TextUtils.isEmpty(scheme)) {
                    throw AbstractC10760Rg.A04("Invalid fileUrlString: ", str);
                }
                if (!scheme.equalsIgnoreCase("file")) {
                    throw AbstractC10760Rg.A04("Url MUST be of 'file:' scheme. Found: ", scheme);
                }
                String path = uriA04.getPath();
                if (TextUtils.isEmpty(path)) {
                    throw AbstractC10760Rg.A04("Invalid input file Url: ", str);
                }
                File fileA0G = AnonymousClass001.A0G(path);
                if (!fileA0G.exists()) {
                    throw new FileNotFoundException(AbstractC10760Rg.A0Z("File does not exist. Url: ", str));
                }
                String path2 = fileA0G.getPath();
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        FileInputStream fileInputStream = new FileInputStream(path2);
                                        try {
                                            File fileA0G2 = AnonymousClass001.A0G(path2);
                                            byte[] bArr = new byte[Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED];
                                            long length = fileA0G2.length();
                                            Mac mac = Mac.getInstance("HmacSHA256");
                                            mac.init(new SecretKeySpec(str2.getBytes(), "HmacSHA256"));
                                            long j = length;
                                            long j2 = 0;
                                            boolean zA1O = true;
                                            while (j > 0 && (i = fileInputStream.read(bArr)) != -1) {
                                                for (int i2 = 0; zA1O && i2 < 8192; i2++) {
                                                    zA1O = AnonymousClass001.A1O(bArr[i2]);
                                                }
                                                int iMin = Math.min((int) j, i);
                                                mac.update(bArr, 0, iMin);
                                                j2 += i;
                                                j -= iMin;
                                            }
                                            if (zA1O || j2 != length || j != 0) {
                                                C18960nH.A0C(DefaultCrypto.class, "Read bytes failed.TotalBytesRead: %d, FileSize: %d", Long.valueOf(j2), Long.valueOf(length));
                                                throw AnonymousClass001.A0T("Unable to read all bytes from file");
                                            }
                                            String lowerCase = C0DH.A00(mac.doFinal(), false).toLowerCase(Locale.US);
                                            fileInputStream.close();
                                            return lowerCase;
                                        } catch (Throwable th) {
                                            try {
                                                fileInputStream.close();
                                            } catch (Throwable th2) {
                                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                            }
                                            throw th;
                                        }
                                    } catch (UnsupportedEncodingException e) {
                                        throw C18N.A0r("UTF_8 encoding is not supported.", e);
                                    } catch (InvalidKeyException e2) {
                                        throw C18N.A0r("Invalid secret key.", e2);
                                    }
                                } catch (IllegalStateException e3) {
                                    throw C18N.A0r("Couldn't update the hash.", e3);
                                }
                            } catch (IOException e4) {
                                throw C18N.A0r("Couldn't read the content.", e4);
                            }
                        } catch (NoSuchAlgorithmException e5) {
                            throw C18N.A0r("HMAC SHA256 algorithm is not found.", e5);
                        }
                    } catch (IllegalArgumentException e6) {
                        throw C18N.A0r("Invalid arguments", e6);
                    }
                } catch (Exception e7) {
                    throw C18N.A0r("Unexpected exception", e7);
                }
            } catch (FileNotFoundException | IllegalArgumentException | SecurityException e8) {
                throw C18N.A0r("Exception while parsing fileUrl", e8);
            }
        } catch (RuntimeException e9) {
            C18960nH.A05(DefaultCrypto.class, "computeSHA256 with fileUrl: exception occurred", e9);
            return null;
        }
    }

    @Override // com.facebook.msys.mci.Crypto
    public String computeSHA256(byte[] bArr, String str) throws NoSuchAlgorithmException, InvalidKeyException {
        C06D.A03(bArr, "file bytes can not be null");
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(str.getBytes("UTF-8"), "HmacSHA256"));
            return C0DH.A00(mac.doFinal(bArr), false).toLowerCase(Locale.US);
        } catch (UnsupportedEncodingException e) {
            throw C18N.A0r("UTF_8 encoding is not supported.", e);
        } catch (InvalidKeyException e2) {
            throw C18N.A0r("Invalid secret key.", e2);
        } catch (NoSuchAlgorithmException e3) {
            throw C18N.A0r("HMAC SHA256 algorithm is not found.", e3);
        }
    }
}
