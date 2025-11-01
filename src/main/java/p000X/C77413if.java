package p000X;

import android.content.Context;
import android.os.Build;
import com.facebook.inject.FbInjector;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.3if, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C77413if {
    public static final C77423ig A03 = new C77423ig();
    public Function1 A00;
    public Function2 A01;
    public volatile C77443ii A02;

    public C77413if() {
        C77423ig c77423ig = A03;
        this.A01 = new C77433ih(c77423ig);
        this.A00 = new C4Mh(c77423ig);
    }

    public static final Integer A00(C77443ii c77443ii) {
        int i = c77443ii.A02;
        if (i == 0) {
            return C0RG.A00;
        }
        double d = i;
        double d2 = c77443ii.A01 / d;
        double d3 = c77443ii.A00 / d;
        return (Math.abs(d2 - 2.0d) >= 0.2d || d3 < 1.05d) ? (Math.abs(d2 - 1.0d) >= 0.2d || d3 > 0.95d) ? C0RG.A0N : C0RG.A01 : C0RG.A0C;
    }

    public final C77443ii A01() {
        C77443ii c77443ii = this.A02;
        if (c77443ii != null) {
            return c77443ii;
        }
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        Function1 function1 = this.A00;
        if (contextA00 == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        Object objInvoke = function1.invoke(contextA00);
        C77443ii c77443ii2 = new C77443ii();
        Function2 function2 = this.A01;
        c77443ii2.A02 = ((Number) function2.invoke(objInvoke, "\u1000")).intValue();
        c77443ii2.A01 = ((Number) function2.invoke(objInvoke, "\u1000\u1039\u1000")).intValue();
        c77443ii2.A00 = ((Number) function2.invoke(objInvoke, "\u104e")).intValue();
        c77443ii2.A03 = Build.VERSION.SDK_INT;
        this.A02 = c77443ii2;
        return c77443ii2;
    }

    public final Integer A02() {
        try {
            return A00(A01());
        } catch (Exception e) {
            C18960nH.A0H("ZawgyiFontDetector", "Exception in detectDeviceBurmeseFontSupport", e);
            return C0RG.A00;
        }
    }
}
