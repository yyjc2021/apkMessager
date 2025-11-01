package p000X;

import android.content.Context;
import android.view.WindowManager;
import com.facebook.inject.FbInjector;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;

/* renamed from: X.5R1 */
/* loaded from: classes4.dex */
public final class C5R1 {
    public Context A00;
    public final Context A01;
    public final WindowManager A02;
    public final C5R2 A03;
    public volatile int A04;
    public volatile int A05;
    public volatile int A06;
    public volatile int A07;
    public volatile int A08;

    public C5R1() {
        this.A01 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A03 = (C5R2) AbstractC272018e.A05(68590);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A00 = contextA00;
        C24750yX.A0B(contextA00);
        this.A02 = (WindowManager) C28231Dh.A01(contextA00, 131208);
    }

    public static final int A00(C5R1 c5r1) {
        return ((C40691qE) C273418w.A0D(c5r1.A03.A00)).A05(C18M.A00(488)) ? AppLinksTransportProvider.DATAX_OUTGOING_MTU : C18N.A08(C1CO.A08(), 36592614558598162L);
    }

    public static int A01(Integer num) {
        switch (num.intValue()) {
            case 0:
                return 175;
            case 1:
                return 130;
            case 2:
                return 280;
            default:
                return 320;
        }
    }

    public final int A02() {
        if (this.A04 == 0) {
            Context context = this.A01;
            C24750yX.A0B(context);
            this.A04 = C0CS.A00(context, A01(C0RG.A0C));
        }
        return this.A04;
    }

    public final int A03() {
        if (this.A05 == 0) {
            Context context = this.A01;
            C24750yX.A0B(context);
            this.A05 = C0CS.A00(context, A01(C0RG.A0Y));
            this.A05 = Math.min(this.A05, context.getResources().getDisplayMetrics().widthPixels - C0CS.A00(context, 120.0f));
        }
        return this.A05;
    }

    public final int A04() {
        if (this.A06 == 0) {
            Context context = this.A01;
            C24750yX.A0B(context);
            this.A06 = C0CS.A00(context, A01(C0RG.A0N));
            this.A06 = Math.min(this.A06, context.getResources().getDisplayMetrics().widthPixels - C0CS.A00(context, 120.0f));
        }
        return this.A06;
    }

    public final int A05() {
        if (this.A07 == 0) {
            Context context = this.A01;
            C24750yX.A0B(context);
            this.A07 = C0CS.A00(context, A01(C0RG.A01));
        }
        return this.A07;
    }

    public final int A06() {
        if (this.A08 == 0) {
            Context context = this.A01;
            C24750yX.A0B(context);
            this.A08 = C0CS.A00(context, A01(C0RG.A00));
        }
        return this.A08;
    }

    public final synchronized int A07() {
        return A03();
    }

    public final synchronized int A08() {
        return A06();
    }

    public final synchronized int A09() {
        return A05();
    }
}
