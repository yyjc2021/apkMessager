package p000X;

import android.content.Intent;
import android.database.SQLException;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.p014gk.store.GatekeeperWriter;

/* renamed from: X.Lxj */
/* loaded from: classes9.dex */
public final class C46353Lxj extends AbstractC35721Gzp {
    public FbUserSession A00;
    public GatekeeperWriter A01;
    public LZQ A02;
    public N1Z A03;

    @Override // p000X.AbstractC35721Gzp
    public Bundle A00(C34199GCc c34199GCc) throws SQLException {
        boolean zBooleanValue = ((C59204Tk8) C56615SLq.A00((C56615SLq) c34199GCc.A02, 9)).enabled.booleanValue();
        C1A9 c1a9 = (C1A9) this.A01;
        int iB2l = c1a9.A06.B2l();
        TriState[] triStateArr = new TriState[iB2l];
        TriState[] triStateArr2 = new TriState[iB2l];
        triStateArr[33] = TriState.valueOf(zBooleanValue);
        C1A9.A02(c1a9, triStateArr, triStateArr2, false);
        this.A02.A04(AbstractC33639Fsy.A05, Integer.toString(TriState.valueOf(zBooleanValue).getDbValue()));
        N1Z n1z = this.A03;
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.putExtra("extra_payment_account_enabled_status", zBooleanValue);
        intentA03.setAction("com.facebook.messaging.payment.ACTION_PAYMENT_ACCOUNT_ENABLED_STATUS_UPDATED");
        n1z.A00.Cur(intentA03);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("newPaymentsResult", null);
        return bundleA0G;
    }

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) {
    }
}
