package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.invoice.creation.p087v2.model.InvoiceData;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.google.common.util.concurrent.ListenableFuture;
import java.math.BigDecimal;
import redex.C$StoreFenceHelper;

/* renamed from: X.Id1, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38957Id1 extends N3y {
    public BigDecimal A00;
    public InvoiceData A01;
    public C39205IjB A02;
    public final C273418w A03 = C273318u.A00(82393);

    @Override // p000X.N3y
    public View A0D(Context context, ViewGroup viewGroup) {
        return this.A02;
    }

    @Override // p000X.N3y
    public ListenableFuture A0E(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (this.A01 == null) {
            throw AnonymousClass001.A0O();
        }
        C273418w.A0G(this.A03);
        InvoiceData invoiceData = this.A01;
        C24750yX.A0F(invoiceData);
        return C2AA.A01(new KJ7(this, 4), C41107JcG.A00(fbUserSession, invoiceData.A0A));
    }

    @Override // p000X.N3y
    public Integer A0F() {
        return C0RG.A01;
    }

    @Override // p000X.N3y
    public void A0G(Context context, Bundle bundle, FbUserSession fbUserSession, C62082rd c62082rd, MYY myy, P2pPaymentConfig p2pPaymentConfig, P2pPaymentData p2pPaymentData, N1Y n1y) {
        C24750yX.A0G(context, 0);
        AbstractC22363AkO.A1U(fbUserSession, c62082rd, p2pPaymentData, p2pPaymentConfig);
        C18O.A1P(n1y, 5, myy);
        super.A00 = true;
        this.A01 = p2pPaymentData.A02;
        C39205IjB c39205IjB = new C39205IjB(context, null, 0);
        c39205IjB.A0E(C01932._name_removed__res_0x7f1e0373);
        c39205IjB.A00 = AbstractC93764aE.A0P(c39205IjB, R.id._name_removed__res_0x7f0b0be0);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c39205IjB;
        c39205IjB.A00.setText(context.getString(2132031232));
        C39205IjB c39205IjB2 = this.A02;
        C24750yX.A0F(c39205IjB2);
        c39205IjB2.setVisibility(8);
    }

    @Override // p000X.N3y
    public void A0H(P2pPaymentData p2pPaymentData) {
        C24750yX.A0G(p2pPaymentData, 0);
        BigDecimal bigDecimal = this.A00;
        if (bigDecimal != null) {
            BigDecimal bigDecimal2 = p2pPaymentData.A00().A01;
            C24750yX.A0C(bigDecimal2);
            C39205IjB c39205IjB = this.A02;
            if (c39205IjB != null) {
                c39205IjB.setVisibility(bigDecimal2.compareTo(bigDecimal) > 0 ? 0 : 8);
            }
        }
    }
}
