package p000X;

import android.os.Build;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;

/* loaded from: classes9.dex */
public abstract class NBD {
    public static final ThreadLocal A00;

    static {
        MF8 mf8 = MF8.A01;
        A00 = new C50284OKf();
    }

    public static AlgorithmParameterSpec A00(final byte[] iv) {
        Integer numValueOf;
        int length = iv.length;
        return (!AbstractC57752iI.A00(System.getProperty("java.vendor"), "The Android Project") || (numValueOf = Integer.valueOf(Build.VERSION.SDK_INT)) == null || numValueOf.intValue() > 19) ? new GCMParameterSpec(128, iv, 0, length) : new IvParameterSpec(iv, 0, length);
    }
}
