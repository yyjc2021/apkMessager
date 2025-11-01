package p000X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.core.view.inputmethod.EditorInfoCompat;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Properties;

/* renamed from: X.1dY */
/* loaded from: classes2.dex */
public final class C34191dY {
    public static final C64112vN A00(Context context, C64112vN c64112vN, boolean z) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Properties properties = new Properties();
        KeyPair keyPair = c64112vN.A01;
        properties.setProperty("pub", Base64.encodeToString(keyPair.getPublic().getEncoded(), 11));
        properties.setProperty("pri", Base64.encodeToString(keyPair.getPrivate().getEncoded(), 11));
        properties.setProperty("cre", String.valueOf(c64112vN.A00));
        File fileA04 = A04(context);
        try {
            fileA04.createNewFile();
            RandomAccessFile randomAccessFile = new RandomAccessFile(fileA04, "rw");
            try {
                FileChannel channel = randomAccessFile.getChannel();
                try {
                    channel.lock();
                    if (z && channel.size() > 0) {
                        try {
                            channel.position(0L);
                            C64112vN c64112vNA03 = A03(channel);
                            channel.close();
                            randomAccessFile.close();
                            return c64112vNA03;
                        } catch (C3mH | IOException e) {
                            C18P.A1L("FirebaseInstanceId", e);
                        }
                    }
                    channel.position(0L);
                    properties.store(Channels.newOutputStream(channel), (String) null);
                    channel.close();
                    randomAccessFile.close();
                    return c64112vN;
                } finally {
                }
            } finally {
            }
        } catch (IOException e2) {
            String strValueOf = String.valueOf(e2);
            Log.w("FirebaseInstanceId", C18P.A0n("Failed to write key: ", strValueOf, AnonymousClass001.A0l(C18O.A04(strValueOf) + 21)));
            return null;
        }
    }

    public static C64112vN A01(SharedPreferences sharedPreferences) throws C3mH, NoSuchAlgorithmException, NumberFormatException {
        long j;
        String string = sharedPreferences.getString(C34181dW.A00("|P|"), null);
        String string2 = sharedPreferences.getString(C34181dW.A00("|K|"), null);
        if (string == null || string2 == null) {
            return null;
        }
        KeyPair keyPairA05 = A05(string, string2);
        String string3 = sharedPreferences.getString(C34181dW.A00("cre"), null);
        if (string3 != null) {
            try {
                j = Long.parseLong(string3);
            } catch (NumberFormatException unused) {
            }
        } else {
            j = 0;
        }
        return new C64112vN(keyPairA05, j);
    }

    public static final C64112vN A02(File file) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileChannel channel = fileInputStream.getChannel();
            try {
                channel.lock(0L, Long.MAX_VALUE, true);
                C64112vN c64112vNA03 = A03(channel);
                channel.close();
                fileInputStream.close();
                return c64112vNA03;
            } finally {
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    fileInputStream.close();
                    throw th2;
                } finally {
                    AbstractC47536Mjz.A00.A00(th, th);
                }
            }
        }
    }

    public static C64112vN A03(FileChannel fileChannel) throws C3mH, IOException {
        Properties properties = new Properties();
        properties.load(Channels.newInputStream(fileChannel));
        String property = properties.getProperty("pub");
        String property2 = properties.getProperty("pri");
        if (property == null || property2 == null) {
            throw new C3mH("Invalid properties file");
        }
        try {
            return new C64112vN(A05(property, property2), Long.parseLong(properties.getProperty("cre")));
        } catch (NumberFormatException e) {
            throw new C3mH(e);
        }
    }

    public static File A04(Context context) {
        String strA0e;
        if (TextUtils.isEmpty("")) {
            strA0e = "com.google.InstanceId.properties";
        } else {
            try {
                String strEncodeToString = Base64.encodeToString("".getBytes("UTF-8"), 11);
                StringBuilder sbA0l = AnonymousClass001.A0l(C18O.A04(strEncodeToString) + 33);
                sbA0l.append("com.google.InstanceId_");
                sbA0l.append(strEncodeToString);
                strA0e = AnonymousClass001.A0e(".properties", sbA0l);
            } catch (UnsupportedEncodingException e) {
                throw AnonymousClass001.A0J(e);
            }
        }
        File noBackupFilesDir = context.getNoBackupFilesDir();
        if (noBackupFilesDir == null || !noBackupFilesDir.isDirectory()) {
            Log.w("FirebaseInstanceId", "noBackupFilesDir doesn't exist, using regular files directory instead");
            noBackupFilesDir = context.getFilesDir();
        }
        return new File(noBackupFilesDir, strA0e);
    }

    public static KeyPair A05(String str, String str2) throws C3mH, NoSuchAlgorithmException {
        try {
            byte[] bArrDecode = Base64.decode(str, 8);
            byte[] bArrDecode2 = Base64.decode(str2, 8);
            try {
                KeyFactory keyFactory = KeyFactory.getInstance("RSA");
                return new KeyPair(keyFactory.generatePublic(new X509EncodedKeySpec(bArrDecode)), keyFactory.generatePrivate(new PKCS8EncodedKeySpec(bArrDecode2)));
            } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
                String strValueOf = String.valueOf(e);
                Log.w("FirebaseInstanceId", C18P.A0n("Invalid key stored ", strValueOf, AnonymousClass001.A0l(C18O.A04(strValueOf) + 19)));
                throw new C3mH(e);
            }
        } catch (IllegalArgumentException e2) {
            throw new C3mH(e2);
        }
    }

    public static final void A06(Context context, C64112vN c64112vN) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        try {
            if (c64112vN.equals(A01(sharedPreferences))) {
                return;
            }
        } catch (C3mH unused) {
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        String strA00 = C34181dW.A00("|P|");
        KeyPair keyPair = c64112vN.A01;
        editorEdit.putString(strA00, Base64.encodeToString(keyPair.getPublic().getEncoded(), 11));
        editorEdit.putString(C34181dW.A00("|K|"), Base64.encodeToString(keyPair.getPrivate().getEncoded(), 11));
        editorEdit.putString(C34181dW.A00("cre"), String.valueOf(c64112vN.A00));
        editorEdit.commit();
    }

    public final C64112vN A07(Context context) throws IllegalAccessException, NoSuchAlgorithmException, IOException, IllegalArgumentException, InvocationTargetException {
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
            keyPairGenerator.initialize(EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
            C64112vN c64112vN = new C64112vN(keyPairGenerator.generateKeyPair(), System.currentTimeMillis());
            C64112vN c64112vNA00 = A00(context, c64112vN, true);
            if (c64112vNA00 != null && !c64112vNA00.equals(c64112vN)) {
                return c64112vNA00;
            }
            A06(context, c64112vN);
            return c64112vN;
        } catch (NoSuchAlgorithmException e) {
            throw AnonymousClass001.A0J(e);
        }
    }
}
