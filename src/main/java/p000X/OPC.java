package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.p2p.service.model.cards.AddPaymentCardParams;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OPC extends C0RQ implements Function1 {
    public final /* synthetic */ String $billingCountry;
    public final /* synthetic */ String $billingZip;
    public final /* synthetic */ int $expiryMonth;
    public final /* synthetic */ int $expiryYear;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ String $firstSix;
    public final /* synthetic */ String $lastFour;
    public final /* synthetic */ NjN $paymentProtocolUtil;
    public final /* synthetic */ String $productID;
    public final /* synthetic */ String $productType;
    public final /* synthetic */ String $userID;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OPC(FbUserSession fbUserSession, NjN njN, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, int i2) {
        super(1);
        this.$paymentProtocolUtil = njN;
        this.$fbUserSession = fbUserSession;
        this.$expiryMonth = i;
        this.$expiryYear = i2;
        this.$billingZip = str;
        this.$billingCountry = str2;
        this.$userID = str3;
        this.$productType = str4;
        this.$productID = str5;
        this.$firstSix = str6;
        this.$lastFour = str7;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C82663sU c82663sU = (C82663sU) obj;
        C24750yX.A0G(c82663sU, 0);
        NjN njN = this.$paymentProtocolUtil;
        FbUserSession fbUserSession = this.$fbUserSession;
        int i = this.$expiryMonth;
        int i2 = this.$expiryYear;
        String str = this.$billingZip;
        String str2 = this.$billingCountry;
        String str3 = this.$userID;
        String str4 = this.$productType;
        String str5 = this.$productID;
        String str6 = (String) c82663sU.A00;
        String str7 = this.$firstSix;
        String str8 = this.$lastFour;
        Bundle bundleA0G = C18N.A0G();
        AddPaymentCardParams addPaymentCardParams = new AddPaymentCardParams();
        addPaymentCardParams.A04 = "$e2ee";
        addPaymentCardParams.A00 = i;
        addPaymentCardParams.A01 = i2;
        addPaymentCardParams.A0A = "$e2ee";
        addPaymentCardParams.A03 = str;
        addPaymentCardParams.A02 = str2;
        addPaymentCardParams.A0B = str3;
        addPaymentCardParams.A09 = str4;
        addPaymentCardParams.A08 = str5;
        addPaymentCardParams.A07 = str6;
        addPaymentCardParams.A05 = str7;
        addPaymentCardParams.A06 = str8;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        bundleA0G.putParcelable("addPaymentCardParams", addPaymentCardParams);
        return C49872O1y.A00((C0TY) c82663sU.A01, L7T.A00(NjN.A01(bundleA0G, fbUserSession, njN, C18M.A00(917)), njN, 34));
    }
}
