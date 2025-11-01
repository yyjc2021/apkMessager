package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.auth.pin.model.DeletePaymentPinParams;
import com.google.common.base.Supplier;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O4O implements Supplier {
    public final /* synthetic */ long A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ NG5 A02;
    public final /* synthetic */ String A03;

    public O4O(FbUserSession fbUserSession, NG5 ng5, String str, long j) {
        this.A02 = ng5;
        this.A00 = j;
        this.A03 = str;
        this.A01 = fbUserSession;
    }

    @Override // com.google.common.base.Supplier
    public /* bridge */ /* synthetic */ Object get() {
        NjG njG = this.A02.A06;
        long j = this.A00;
        String str = this.A03;
        FbUserSession fbUserSession = this.A01;
        Bundle bundleA0G = C18N.A0G();
        DeletePaymentPinParams deletePaymentPinParams = new DeletePaymentPinParams();
        AbstractC44812L6r.A1V(str);
        deletePaymentPinParams.A01 = str;
        deletePaymentPinParams.A00 = j;
        deletePaymentPinParams.A02 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        bundleA0G.putParcelable("deletePaymentPinParams", deletePaymentPinParams);
        return NjG.A00(bundleA0G, fbUserSession, njG, "delete_payment_pin");
    }
}
