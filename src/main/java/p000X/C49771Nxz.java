package p000X;

import android.content.Intent;
import com.facebook.payments.webview.PaymentsWebViewActivity;

/* renamed from: X.Nxz */
/* loaded from: classes9.dex */
public final class C49771Nxz implements InterfaceC50538OXm {
    public final /* synthetic */ PaymentsWebViewActivity A00;

    public C49771Nxz(PaymentsWebViewActivity paymentsWebViewActivity) {
        this.A00 = paymentsWebViewActivity;
    }

    @Override // p000X.InterfaceC50538OXm
    public void C4R() {
        PaymentsWebViewActivity paymentsWebViewActivity = this.A00;
        paymentsWebViewActivity.setResult(700);
        paymentsWebViewActivity.finish();
    }

    @Override // p000X.InterfaceC50538OXm
    public void COE(String str) {
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.putExtra("auth_data", str);
        PaymentsWebViewActivity paymentsWebViewActivity = this.A00;
        AbstractC21730s9.A00(paymentsWebViewActivity, intentA03, 710);
        paymentsWebViewActivity.finish();
    }

    @Override // p000X.InterfaceC50538OXm
    public void onSuccess(String str) {
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.putExtra("success_uri", str);
        PaymentsWebViewActivity paymentsWebViewActivity = this.A00;
        AbstractC21730s9.A00(paymentsWebViewActivity, intentA03, -1);
        paymentsWebViewActivity.finish();
    }
}
