package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.CxY */
/* loaded from: classes6.dex */
public final class C27559CxY {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public Integer A03;
    public String A04;
    public InterfaceC880948m A05;
    public C0WC A06;
    public C0WF A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public volatile boolean A0B;

    public static final void A00(Context context, C27559CxY c27559CxY, C4D0 c4d0, int i) {
        c27559CxY.A05 = AbstractC42681u7.A02(null, null, new C43332KdZ(c27559CxY, context, null, i, 1), c4d0, 3);
    }

    public final void A01(Context context, C4D0 c4d0, boolean z) {
        Integer num;
        C24750yX.A0G(context, 0);
        if (this.A0B) {
            return;
        }
        C34841eo c34841eo = (C34841eo) C273418w.A0D(this.A01);
        FbUserSession fbUserSession = this.A00;
        if (c34841eo.A04(fbUserSession) && z && ((num = this.A03) == C0RG.A01 || num == C0RG.A0C)) {
            return;
        }
        if (!this.A08) {
            AbstractC22356AkH.A1U(this.A06, new BT9(true, 123));
        }
        this.A04 = null;
        this.A09 = true;
        this.A0B = true;
        this.A08 = true;
        InterfaceC880948m interfaceC880948m = this.A05;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        A00(context, this, c4d0, (int) ((C34841eo) C273418w.A0D(this.A01)).A02(fbUserSession));
    }
}
