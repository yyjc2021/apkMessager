package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.facebook.payments.p2p.p092ui.P2pPaymentMemoView;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import redex.C$StoreFenceHelper;

/* renamed from: X.Icy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38954Icy extends N3y {
    public P2pPaymentData A00;
    public C39210IjG A01;

    @Override // p000X.N3y
    public View A0D(Context context, ViewGroup viewGroup) {
        return this.A01;
    }

    @Override // p000X.N3y
    public Integer A0F() {
        return C0RG.A0C;
    }

    @Override // p000X.N3y
    public void A0G(Context context, Bundle bundle, FbUserSession fbUserSession, C62082rd c62082rd, MYY myy, P2pPaymentConfig p2pPaymentConfig, P2pPaymentData p2pPaymentData, N1Y n1y) {
        String str;
        super.A00 = true;
        C39210IjG c39210IjG = new C39210IjG(context, null, 0);
        c39210IjG.A0E(C01932._name_removed__res_0x7f1e0372);
        P2pPaymentMemoView p2pPaymentMemoView = (P2pPaymentMemoView) AbstractC07540Bh.A02(c39210IjG, R.id._name_removed__res_0x7f0b10d4);
        c39210IjG.A00 = p2pPaymentMemoView;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c39210IjG;
        this.A00 = p2pPaymentData;
        if (p2pPaymentData != null && (str = p2pPaymentData.A0B) != null) {
            p2pPaymentMemoView.A0G(str);
        }
        p2pPaymentMemoView.A04 = new KFN(this, myy);
        ((C42148JyT) p2pPaymentMemoView.A01.get()).A00 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
        p2pPaymentMemoView.A0F(p2pPaymentConfig.A01());
    }

    @Override // p000X.N3y
    public void A0H(P2pPaymentData p2pPaymentData) {
        this.A00 = p2pPaymentData;
    }
}
