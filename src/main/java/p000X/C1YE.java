package p000X;

import android.content.Context;
import com.facebook.systrace.Systrace;
import com.meta.common.appcontext.AppContext;

/* renamed from: X.1YE, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1YE {
    public static final C1YE A01 = new C1YE();
    public final long A00;

    public C1YE() {
        Context context;
        try {
            context = AppContext.A01;
        } catch (IllegalStateException unused) {
        }
        long j = C16320gt.A01(context == null ? AppContext.A01() : context).A88 ? 4503599627370496L : 4L;
        this.A00 = j;
    }

    public void A00() {
        long j = this.A00;
        if (Systrace.A0F(j)) {
            C0CT.A00(j, -1584160076);
        }
    }

    public void A01() {
        long j = this.A00;
        if (Systrace.A0F(j)) {
            C0CT.A00(j, 1421961201);
        }
    }

    public void A02(String str) {
        long j = this.A00;
        if (Systrace.A0F(j)) {
            C0CT.A01(j, AbstractC10760Rg.A0k("Plugin_", str, ".isNeeded"), 2010600690);
        }
    }

    public void A03(String str) {
        long j = this.A00;
        if (Systrace.A0F(j)) {
            C0CT.A01(j, AbstractC10760Rg.A0k("Plugin_", str, ".killSwitch"), -1328369590);
        }
    }

    public void A04(String str, String str2) {
        long j = this.A00;
        if (Systrace.A0F(j)) {
            C0CT.A01(j, AbstractC10760Rg.A0n("Plugin_", str, str2, '.'), -1867504854);
        }
    }

    public void A05(String str, String str2) {
        long j = this.A00;
        if (Systrace.A0F(j)) {
            C0CT.A01(j, AbstractC10760Rg.A0n("Plugin_", str, str2, '.'), 1153307292);
        }
    }
}
