package p000X;

import android.content.Context;
import android.os.Build;
import com.facebook.inject.FbInjector;

/* renamed from: X.2mr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC59502mr {
    public static final C59542mx A00() {
        Context contextA00 = FbInjector.A00();
        if (Build.VERSION.SDK_INT < 29) {
            return null;
        }
        return C59542mx.A00(contextA00);
    }

    public static final C59512ms A01() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        if (Build.VERSION.SDK_INT < 29) {
            return null;
        }
        return C59512ms.A00(contextA00);
    }
}
