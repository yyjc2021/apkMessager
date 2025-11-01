package p000X;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.Qh7, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53841Qh7 {
    public static int A00 = 270;
    public static String A01 = "/sdcard/e2e/media/fineYoungGentleman.jpg";
    public static Boolean A02;

    public static boolean A00() {
        boolean zBooleanValue;
        synchronized (C53841Qh7.class) {
            Boolean boolValueOf = A02;
            if (boolValueOf == null) {
                try {
                    Boolean bool = (Boolean) Class.forName("com.facebook.endtoend.EndToEnd").getMethod("isRunningEndToEndTest", null).invoke(null, null);
                    boolValueOf = (bool == null || !bool.booleanValue()) ? false : Boolean.valueOf(AnonymousClass001.A1V(A01));
                } catch (ClassNotFoundException | IllegalAccessException | NoClassDefFoundError | NoSuchMethodError | NoSuchMethodException | InvocationTargetException unused) {
                    boolValueOf = false;
                }
                A02 = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } else {
                zBooleanValue = boolValueOf.booleanValue();
            }
        }
        return zBooleanValue;
    }

    public static byte[] A01() throws IOException {
        try {
            File fileA0G = AnonymousClass001.A0G(A01);
            FileInputStream fileInputStream = new FileInputStream(fileA0G);
            byte[] bArr = new byte[(int) fileA0G.length()];
            fileInputStream.read(bArr);
            return bArr;
        } catch (IOException e) {
            throw AnonymousClass001.A0U(e);
        }
    }
}
