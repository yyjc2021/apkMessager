package p000X;

import android.content.Context;
import android.os.Build;
import com.facebook.inject.FbInjector;
import com.facebook.systrace.Systrace;

/* renamed from: X.1CY */
/* loaded from: classes2.dex */
public final class C1CY {
    public static final void A00() {
        if (Build.VERSION.SDK_INT >= 30) {
            Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
            long j = Systrace.A00;
            AbstractC23620vY.A00(contextA00);
        }
    }
}
