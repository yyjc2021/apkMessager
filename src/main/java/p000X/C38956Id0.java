package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.facebook.payments.p2p.p092ui.P2pPaymentMemoView;

/* renamed from: X.Id0 */
/* loaded from: classes8.dex */
public final class C38956Id0 extends N3y {
    public C62082rd A00;
    public P2pPaymentData A01;
    public JOK A02;
    public P2pPaymentMemoView A03;
    public MYY A04;
    public final C6UO A05 = AbstractC36440HSv.A0Q();

    @Override // p000X.N3y
    public View A0D(Context context, ViewGroup viewGroup) {
        return this.A03;
    }

    @Override // p000X.N3y
    public Integer A0F() {
        return C0RG.A0C;
    }

    @Override // p000X.N3y
    public void A0G(Context context, Bundle bundle, FbUserSession fbUserSession, C62082rd c62082rd, MYY myy, P2pPaymentConfig p2pPaymentConfig, P2pPaymentData p2pPaymentData, N1Y n1y) {
        super.A00 = true;
        this.A00 = c62082rd;
        this.A03 = new P2pPaymentMemoView(context, null);
        this.A01 = p2pPaymentData;
        this.A04 = myy;
        this.A00.mFragmentManager.A0a("theme_picker_fragment_tag");
        P2pPaymentMemoView p2pPaymentMemoView = this.A03;
        p2pPaymentMemoView.A04 = new KFO(fbUserSession, this, p2pPaymentData);
        p2pPaymentMemoView.A0G(p2pPaymentData.A0B);
        this.A03.A0F(p2pPaymentConfig.A01());
    }

    @Override // p000X.N3y
    public void A0H(P2pPaymentData p2pPaymentData) {
        this.A01 = p2pPaymentData;
        P2pPaymentMemoView p2pPaymentMemoView = this.A03;
        if (p2pPaymentMemoView != null) {
            p2pPaymentMemoView.A0G(p2pPaymentData.A0B);
        }
    }
}
