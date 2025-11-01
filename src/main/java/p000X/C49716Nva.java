package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.p2p.phases.PaymentPhaseActivity;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.Nva, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49716Nva implements OWi {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C37782HxO A01;
    public final /* synthetic */ KFM A02;
    public final /* synthetic */ C48698NLi A03;

    public C49716Nva(FbUserSession fbUserSession, C37782HxO c37782HxO, KFM kfm, C48698NLi c48698NLi) {
        this.A02 = kfm;
        this.A03 = c48698NLi;
        this.A00 = fbUserSession;
        this.A01 = c37782HxO;
    }

    public void A00(InterfaceC50609ObP interfaceC50609ObP) {
        String strAXD = interfaceC50609ObP.AXD();
        if ("P2P_GENERAL_CONTINUE".equals(strAXD)) {
            this.A03.A03();
            return;
        }
        if ("P2P_DISMISS_FLOW".equals(strAXD)) {
            PaymentPhaseActivity paymentPhaseActivity = (PaymentPhaseActivity) this.A03.A01;
            paymentPhaseActivity.setResult(-1);
            paymentPhaseActivity.finish();
        } else {
            ((OWi) C28231Dh.A01(this.A02.A00, 115127)).BPq(this.A01.getContext(), this, new N2Z(null, null, null, null, null, null, null, null, null, null, null, null, null), null, interfaceC50609ObP, null);
        }
    }

    @Override // p000X.OWi
    @Deprecated
    public ListenableFuture BPp(N2Z n2z, ML3 ml3, InterfaceC50609ObP interfaceC50609ObP) {
        A00(interfaceC50609ObP);
        return AbstractC76803hP.A0E(true);
    }

    @Override // p000X.OWi
    public ListenableFuture BPq(Context context, OWi oWi, N2Z n2z, ML3 ml3, InterfaceC50609ObP interfaceC50609ObP, String str) {
        A00(interfaceC50609ObP);
        return AbstractC76803hP.A0E(true);
    }

    public C49716Nva() {
    }
}
