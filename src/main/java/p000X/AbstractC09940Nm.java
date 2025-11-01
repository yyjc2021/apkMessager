package p000X;

import android.util.Log;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.0Nm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC09940Nm {
    public static final AtomicReference A00 = new AtomicReference();

    @NeverInline
    public static void A00(String str, String str2, Throwable th) {
        InterfaceC14680e0 interfaceC14680e0 = (InterfaceC14680e0) A00.get();
        if (interfaceC14680e0 != null) {
            interfaceC14680e0.DMm(str, str2, th);
        } else {
            Log.e(str, str2, th);
        }
    }
}
