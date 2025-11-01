package p000X;

import android.os.StrictMode;
import java.lang.reflect.Method;

/* renamed from: X.0IL, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0IL {
    public static Method A00;
    public static final boolean A01;

    static {
        boolean z;
        try {
            A00 = StrictMode.VmPolicy.Builder.class.getMethod("permitNonSdkApiUsage", null);
            z = true;
        } catch (NoClassDefFoundError | NoSuchMethodException unused) {
            z = false;
        }
        A01 = z;
    }
}
