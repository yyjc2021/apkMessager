package p000X;

import com.facebook.fbpay.w3c.api.FbW3CGraphApi;
import com.fbpay.w3c.security.SecurityProviderEphemeral;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OP2 extends C0RQ implements Function1 {
    public final /* synthetic */ String $adsPaymentAccountId;
    public final /* synthetic */ String $boundDeviceKey;
    public final /* synthetic */ String $cardId;
    public final /* synthetic */ boolean $shouldSaveAdsBillingCardToMetaPay;
    public final /* synthetic */ FbW3CGraphApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OP2(FbW3CGraphApi fbW3CGraphApi, String str, String str2, String str3, boolean z) {
        super(1);
        this.this$0 = fbW3CGraphApi;
        this.$boundDeviceKey = str;
        this.$cardId = str2;
        this.$adsPaymentAccountId = str3;
        this.$shouldSaveAdsBillingCardToMetaPay = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Exception {
        C1UK c1uk = (C1UK) C273418w.A0D(this.this$0.A04);
        FbW3CGraphApi fbW3CGraphApi = this.this$0;
        NpM npM = new NpM(fbW3CGraphApi, this.$boundDeviceKey);
        SecurityProviderEphemeral securityProviderEphemeral = (SecurityProviderEphemeral) fbW3CGraphApi.A07.A00;
        C24750yX.A0K(securityProviderEphemeral, AbstractC22351AkC.A00(173));
        String str = this.$cardId;
        String str2 = this.$adsPaymentAccountId;
        boolean z = this.$shouldSaveAdsBillingCardToMetaPay;
        C24750yX.A0G(str, 1);
        C46086Lpn c46086Lpn = new C46086Lpn();
        c46086Lpn.A02 = str;
        c46086Lpn.A01 = "$e2ee";
        c46086Lpn.A04 = (String) obj;
        c46086Lpn.A03 = null;
        c46086Lpn.A00 = str2;
        c46086Lpn.A05 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Object objA05 = c1uk.A05(null, npM, null, new BTS(c46086Lpn, securityProviderEphemeral));
        if (objA05 != null) {
            return objA05;
        }
        throw AnonymousClass001.A0O();
    }
}
