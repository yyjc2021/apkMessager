package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbpay.w3c.api.FbW3CGraphApi;
import com.fbpay.w3c.security.SecurityProviderEphemeral;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OP4 extends C0RQ implements Function1 {
    public final /* synthetic */ String $cardId;
    public final /* synthetic */ String $deviceKey;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ String $paymentType;
    public final /* synthetic */ String $pttString;
    public final /* synthetic */ FbW3CGraphApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OP4(FbUserSession fbUserSession, FbW3CGraphApi fbW3CGraphApi, String str, String str2, String str3, String str4) {
        super(1);
        this.this$0 = fbW3CGraphApi;
        this.$fbUserSession = fbUserSession;
        this.$deviceKey = str;
        this.$cardId = str2;
        this.$pttString = str3;
        this.$paymentType = str4;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Exception {
        SecurityProviderEphemeral securityProviderEphemeral = (SecurityProviderEphemeral) obj;
        C24750yX.A0G(securityProviderEphemeral, 0);
        C1UK c1uk = (C1UK) C273418w.A0D(this.this$0.A04);
        NpL npL = new NpL(this.this$0, this.$deviceKey);
        String str = this.$cardId;
        String str2 = this.$pttString;
        String str3 = this.$paymentType;
        C24750yX.A0G(str, 1);
        C46086Lpn c46086Lpn = new C46086Lpn();
        c46086Lpn.A02 = str;
        c46086Lpn.A01 = "$e2ee";
        c46086Lpn.A04 = str2;
        c46086Lpn.A03 = str3;
        c46086Lpn.A00 = null;
        c46086Lpn.A05 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Object objA05 = c1uk.A05(null, npL, null, new BTS(c46086Lpn, securityProviderEphemeral));
        if (objA05 != null) {
            return objA05;
        }
        throw AnonymousClass001.A0O();
    }
}
