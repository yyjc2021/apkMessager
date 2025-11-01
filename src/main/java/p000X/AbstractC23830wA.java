package p000X;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.Map;

/* renamed from: X.0wA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC23830wA {
    public static final Map A00 = Collections.synchronizedMap(AnonymousClass001.A0w());

    public static int A00(C0w7 c0w7, String str, int i) {
        boolean zExists;
        FileInputStream fileInputStreamA01;
        DataInputStream dataInputStream;
        Map map = A00;
        Number number = (Number) map.get(str);
        if (number != null) {
            return number.intValue();
        }
        try {
            zExists = A01(c0w7, str).exists();
        } catch (IOException unused) {
        }
        try {
            try {
                if (!zExists) {
                    if (new File(c0w7.A00(), str).exists()) {
                        fileInputStreamA01 = c0w7.A01(str);
                    }
                    map.put(str, Integer.valueOf(i));
                    return i;
                }
                fileInputStreamA01 = new FileInputStream(A01(c0w7, str));
                int i2 = dataInputStream.readInt();
                if (!zExists) {
                    A03(c0w7, str, i2);
                }
                dataInputStream.close();
                if (!zExists) {
                    try {
                        c0w7.A02(str);
                    } catch (SecurityException unused2) {
                    }
                }
                i = i2;
                map.put(str, Integer.valueOf(i));
                return i;
            } finally {
            }
            dataInputStream = new DataInputStream(fileInputStreamA01);
        } catch (Throwable th) {
            if (!zExists) {
                try {
                    c0w7.A02(str);
                } catch (SecurityException unused3) {
                }
            }
            throw th;
        }
    }

    public static void A03(C0w7 c0w7, String str, int i) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        if (c0w7 != null) {
            try {
                File file = new File(c0w7.A00(), "GkBootstrap");
                if (!file.exists()) {
                    if (!file.mkdir()) {
                        return;
                    }
                }
                File fileA01 = A01(c0w7, str);
                try {
                    DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(fileA01));
                    try {
                        dataOutputStream.writeInt(i);
                        dataOutputStream.close();
                    } catch (Throwable th) {
                        try {
                            dataOutputStream.close();
                        } catch (Throwable th2) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        }
                        throw th;
                    }
                } catch (IOException | SecurityException e) {
                    C18960nH.A0L("GkBootstrap", "Unable to persist GK value to %s", e, fileA01);
                }
            } catch (SecurityException e2) {
                C18960nH.A0K("GkBootstrap", "Unable to create %s directory", e2, "GkBootstrap");
            }
        }
    }

    public static File A01(C0w7 c0w7, String str) {
        return new File(new File(c0w7.A00(), "GkBootstrap"), str);
    }

    @Deprecated
    public static void A02(C0w7 c0w7, String str) {
        File fileA01 = A01(c0w7, str).exists() ? A01(c0w7, str) : AnonymousClass001.A0F(c0w7.A00(), str);
        if (fileA01.delete()) {
            return;
        }
        if (fileA01.exists()) {
            C18960nH.A0O("GkBootstrap", "Unable to clean up GK file %s", str);
        }
    }
}
