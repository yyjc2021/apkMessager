package p000X;

import com.facebook.fbpay.w3c.api.FbW3CGraphApi;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class NpM implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "FbW3CGraphApi$createDemaskMethod$1";
    public final /* synthetic */ FbW3CGraphApi A00;
    public final /* synthetic */ String A01;

    public NpM(FbW3CGraphApi fbW3CGraphApi, String str) {
        this.A00 = fbW3CGraphApi;
        this.A01 = str;
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        boolean z;
        BTS bts = (BTS) obj;
        C24750yX.A0G(bts, 0);
        FbW3CGraphApi fbW3CGraphApi = this.A00;
        M7X m7xA09 = fbW3CGraphApi.A09(this.A01);
        C46086Lpn c46086Lpn = (C46086Lpn) bts.A00;
        String str = c46086Lpn.A01;
        String str2 = c46086Lpn.A04;
        ArrayList arrayListA04 = FbW3CGraphApi.A04(fbW3CGraphApi);
        FbW3CGraphApi.A06("device_key_pub", AbstractC44812L6r.A16(m7xA09.A02()), arrayListA04);
        NGK ngk = (NGK) bts.A01;
        FbW3CGraphApi.A06("encryption_key_pub", AbstractC44812L6r.A16(ngk.A02()), arrayListA04);
        FbW3CGraphApi.A06("encryption_key_signature", m7xA09.A01(ngk.A02()), arrayListA04);
        if (str2 != null) {
            FbW3CGraphApi.A06("csc_token", str, arrayListA04);
            FbW3CGraphApi.A06("platform_trust_token", str2, arrayListA04);
            z = false;
        } else {
            FbW3CGraphApi.A06("csc", str, arrayListA04);
            z = true;
        }
        String strA04 = ((C30841Pv) C273418w.A0D(fbW3CGraphApi.A05)).A04(C1QL.A17);
        if (strA04 != null) {
            FbW3CGraphApi.A06("family_device_id", strA04, arrayListA04);
        }
        String str3 = c46086Lpn.A00;
        if (str3 != null) {
            FbW3CGraphApi.A06("ads_payment_account_id", str3, arrayListA04);
        }
        FbW3CGraphApi.A06("should_copy_card", String.valueOf(c46086Lpn.A05), arrayListA04);
        return AbstractC47145Md8.A00("autofill", c46086Lpn.A02, arrayListA04, z);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        AbstractC38141kx abstractC38141kxA01;
        AbstractC38141kx abstractC38141kxA0G;
        String strA0L;
        NGK ngk;
        BTS bts = (BTS) obj;
        return (c867842a == null || (abstractC38141kxA01 = c867842a.A01()) == null || (abstractC38141kxA0G = abstractC38141kxA01.A0G("encrypted_card_number")) == null || (strA0L = abstractC38141kxA0G.A0L()) == null || bts == null || (ngk = (NGK) bts.A01) == null) ? "" : ngk.A00(strA0L);
    }
}
