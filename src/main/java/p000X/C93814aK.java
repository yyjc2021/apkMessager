package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.chatheads.service.ChatHeadService;

/* renamed from: X.4aK */
/* loaded from: classes4.dex */
public final class C93814aK {
    public final Activity A00;
    public final Context A01;
    public final C93824aL A02;
    public final InterfaceC50403ORb A03;

    public C93814aK(Context context) {
        this.A02 = (C93824aL) AbstractC272018e.A07(context, 49153);
        this.A00 = (Activity) AnonymousClass039.A00(context, Activity.class);
        this.A03 = (InterfaceC50403ORb) AnonymousClass039.A00(context, InterfaceC50403ORb.class);
        this.A01 = context;
    }

    public static void A00(C93814aK c93814aK, int i) {
        Activity activity = c93814aK.A00;
        if (activity == null || !(activity instanceof FbFragmentActivity)) {
            c93814aK.A05(i);
            return;
        }
        C07Y c07yA2i = ((FbFragmentActivity) activity).A2i();
        ((C33461c4) c07yA2i.A0F.get()).A01(false);
        c07yA2i.A0h(i);
    }

    public int A01() {
        int iA00 = this.A02.A00();
        if (iA00 == 0) {
            return 1;
        }
        if (iA00 == 1) {
            return 0;
        }
        if (iA00 != 2) {
            return iA00 != 3 ? -1 : 8;
        }
        return 9;
    }

    public void A02() {
        int iA00 = this.A02.A00();
        int i = 1;
        if (iA00 != 0) {
            if (iA00 == 1) {
                i = 0;
            } else if (iA00 != 2) {
                i = 8;
                if (iA00 != 3) {
                    i = -1;
                }
            } else {
                i = 9;
            }
        }
        A05(i);
    }

    public void A03() {
        Activity activity = this.A00;
        if (activity == null || !(activity instanceof FbFragmentActivity)) {
            return;
        }
        ((C33461c4) ((FbFragmentActivity) activity).A2i().A0F.get()).A01(true);
    }

    public void A04() {
        A05(-1);
    }

    public void A05(int i) {
        C56319S0n c56319S0n;
        Activity activity = this.A00;
        if (activity != null) {
            activity.setRequestedOrientation(i);
            return;
        }
        InterfaceC50403ORb interfaceC50403ORb = this.A03;
        if (interfaceC50403ORb == null || (c56319S0n = ((ChatHeadService) interfaceC50403ORb).A06) == null) {
            return;
        }
        c56319S0n.A1O(i);
    }
}
