package p000X;

import com.facebook.fbpay.w3c.api.FbW3CGraphApi;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class NpL implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "FbW3CGraphApi$createCardProofMethod$1";
    public final /* synthetic */ FbW3CGraphApi A00;
    public final /* synthetic */ String A01;

    public NpL(FbW3CGraphApi fbW3CGraphApi, String str) {
        this.A00 = fbW3CGraphApi;
        this.A01 = str;
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        boolean z;
        BTS bts = (BTS) obj;
        C24750yX.A0G(bts, 0);
        C46086Lpn c46086Lpn = (C46086Lpn) bts.A00;
        String str = c46086Lpn.A01;
        String str2 = c46086Lpn.A04;
        String str3 = c46086Lpn.A03;
        FbW3CGraphApi fbW3CGraphApi = this.A00;
        ArrayList arrayListA04 = FbW3CGraphApi.A04(fbW3CGraphApi);
        String str4 = this.A01;
        FbW3CGraphApi.A06("device_key_pub", str4, arrayListA04);
        if (str2 != null) {
            FbW3CGraphApi.A06("partner_api_secret_token", "$e2ee", arrayListA04);
            FbW3CGraphApi.A06("platform_trust_token", str2, arrayListA04);
            z = false;
        } else {
            FbW3CGraphApi.A06("partner_api_secret", AbstractC10760Rg.A0n("proof.", str4, str, '.'), arrayListA04);
            z = true;
        }
        String strA04 = ((C30841Pv) C273418w.A0D(fbW3CGraphApi.A05)).A04(C1QL.A17);
        if (strA04 != null) {
            FbW3CGraphApi.A06("family_device_id", strA04, arrayListA04);
        }
        if (str3 != null) {
            FbW3CGraphApi.A06("payment_type", str3, arrayListA04);
        }
        return AbstractC47145Md8.A00("autofill_proof", c46086Lpn.A02, arrayListA04, z);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return "OK";
    }
}
