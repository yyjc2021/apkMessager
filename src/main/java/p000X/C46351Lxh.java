package p000X;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Lxh */
/* loaded from: classes9.dex */
public final class C46351Lxh extends AbstractC35721Gzp {
    public FbUserSession A00;
    public C49191Niy A01;
    public N1Z A02;

    @Override // p000X.AbstractC35721Gzp
    public Bundle A00(C34199GCc c34199GCc) {
        try {
            this.A01.A00();
            N1Z n1z = this.A02;
            Intent intentA03 = AbstractC76803hP.A03();
            intentA03.setAction("com.facebook.messaging.payment.ACTION_PAYMENT_CARD_UPDATED");
            n1z.A00.Cur(intentA03);
        } catch (Exception unused) {
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("newPaymentsResult", null);
        return bundleA0G;
    }

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) {
    }
}
