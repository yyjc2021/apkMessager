package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.p2p.service.model.cards.EditPaymentCardParams;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OP5 extends C0RQ implements Function1 {
    public final /* synthetic */ String $billingZip;
    public final /* synthetic */ String $credentialId;
    public final /* synthetic */ int $expiryMonth;
    public final /* synthetic */ int $expiryYear;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ NjN $paymentProtocolUtil;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OP5(FbUserSession fbUserSession, NjN njN, String str, String str2, int i, int i2) {
        super(1);
        this.$paymentProtocolUtil = njN;
        this.$fbUserSession = fbUserSession;
        this.$credentialId = str;
        this.$expiryMonth = i;
        this.$expiryYear = i2;
        this.$billingZip = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C82663sU c82663sU = (C82663sU) obj;
        C24750yX.A0G(c82663sU, 0);
        NjN njN = this.$paymentProtocolUtil;
        FbUserSession fbUserSession = this.$fbUserSession;
        String str = this.$credentialId;
        int i = this.$expiryMonth;
        int i2 = this.$expiryYear;
        String str2 = this.$billingZip;
        String str3 = (String) c82663sU.A00;
        Bundle bundleA0G = C18N.A0G();
        EditPaymentCardParams editPaymentCardParams = new EditPaymentCardParams();
        editPaymentCardParams.A03 = str;
        editPaymentCardParams.A00 = i;
        editPaymentCardParams.A01 = i2;
        editPaymentCardParams.A05 = "$e2ee";
        editPaymentCardParams.A02 = str2;
        editPaymentCardParams.A04 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        bundleA0G.putParcelable("editPaymentCardParams", editPaymentCardParams);
        return C49872O1y.A00((C0TY) c82663sU.A01, L7T.A00(NjN.A01(bundleA0G, fbUserSession, njN, C18M.A00(1247)), njN, 35));
    }
}
