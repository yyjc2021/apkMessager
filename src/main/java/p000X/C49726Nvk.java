package p000X;

import android.content.Intent;
import com.facebook.payments.p2p.paypal.P2pPaypalFundingOptionsActivity;
import com.facebook.payments.p2p.paypal.PaypalFundingOptionData;

/* renamed from: X.Nvk */
/* loaded from: classes9.dex */
public final class C49726Nvk implements OWj {
    public final /* synthetic */ P2pPaypalFundingOptionsActivity A00;

    public C49726Nvk(P2pPaypalFundingOptionsActivity p2pPaypalFundingOptionsActivity) {
        this.A00 = p2pPaypalFundingOptionsActivity;
    }

    @Override // p000X.OWj
    public void CXv(PaypalFundingOptionData paypalFundingOptionData) {
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.putExtra("funding_option_id", paypalFundingOptionData);
        P2pPaypalFundingOptionsActivity p2pPaypalFundingOptionsActivity = this.A00;
        AbstractC21730s9.A00(p2pPaypalFundingOptionsActivity, intentA03, -1);
        p2pPaypalFundingOptionsActivity.finish();
    }

    @Override // p000X.OWj
    public void onCancel() {
        Intent intentA03 = AbstractC76803hP.A03();
        P2pPaypalFundingOptionsActivity p2pPaypalFundingOptionsActivity = this.A00;
        AbstractC21730s9.A00(p2pPaypalFundingOptionsActivity, intentA03, 0);
        p2pPaypalFundingOptionsActivity.finish();
    }
}
