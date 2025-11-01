package p000X;

import com.facebook.payments.paymentmethods.model.FbPaymentCardType;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nxo, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49760Nxo implements OUY {
    public FbPaymentCardType A00;
    public String A01;

    public static C49760Nxo A00(LSr lSr) {
        String strA0g = lSr.A05.A0g();
        FbPaymentCardType fbPaymentCardType = lSr.A04;
        C49760Nxo c49760Nxo = new C49760Nxo();
        c49760Nxo.A01 = strA0g;
        c49760Nxo.A00 = fbPaymentCardType;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c49760Nxo;
    }

    @Override // p000X.OUY
    public String AtM() {
        return this.A01;
    }
}
