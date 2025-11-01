package p000X;

import android.text.TextUtils;
import com.google.common.collect.ImmutableList;
import org.apache.http.message.BasicNameValuePair;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nod */
/* loaded from: classes9.dex */
public final class C49457Nod implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "GetResumableUploadStatusMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        BasicNameValuePair basicNameValuePair;
        C46860MTg c46860MTg = (C46860MTg) obj;
        ImmutableList.Builder builder = ImmutableList.builder();
        String str = c46860MTg.A02;
        if (str != null) {
            builder.add((Object) new BasicNameValuePair(ECE.A00(131), AbstractC10760Rg.A0k("sha256", " ", str)));
        }
        if (!TextUtils.isEmpty(c46860MTg.A01)) {
            String str2 = c46860MTg.A01;
            if (!TextUtils.isEmpty(str2)) {
                basicNameValuePair = new BasicNameValuePair(ECE.A00(411), str2);
            }
            C864640t c864640tA0G = AbstractC44810L6p.A0G();
            AbstractC44810L6p.A1F(c864640tA0G, "get_resumable_upload_session");
            c864640tA0G.A0F = AbstractC10760Rg.A0Z(c46860MTg.A00.mNamespace, c46860MTg.A03);
            c864640tA0G.A0Y = true;
            c864640tA0G.A0J = builder.build();
            Integer num = C0RG.A01;
            c864640tA0G.A06 = num;
            c864640tA0G.A08 = num;
            return c864640tA0G.A01();
        }
        basicNameValuePair = new BasicNameValuePair("X-Rupload-Edge-Routing", "LATENCY");
        builder.add((Object) basicNameValuePair);
        C864640t c864640tA0G2 = AbstractC44810L6p.A0G();
        AbstractC44810L6p.A1F(c864640tA0G2, "get_resumable_upload_session");
        c864640tA0G2.A0F = AbstractC10760Rg.A0Z(c46860MTg.A00.mNamespace, c46860MTg.A03);
        c864640tA0G2.A0Y = true;
        c864640tA0G2.A0J = builder.build();
        Integer num2 = C0RG.A01;
        c864640tA0G2.A06 = num2;
        c864640tA0G2.A08 = num2;
        return c864640tA0G2.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        AbstractC38141kx abstractC38141kxA0h = ECG.A0h(c867842a);
        Integer numValueOf = Integer.valueOf(C0FA.A02(abstractC38141kxA0h.A0G("offset"), 0));
        Boolean boolValueOf = Boolean.valueOf(AbstractC93744aC.A1T(abstractC38141kxA0h, "duplicate", false));
        String strA0J = C0FA.A0J(abstractC38141kxA0h.A0G("dc"), "");
        MSR msr = new MSR();
        msr.A01 = numValueOf;
        msr.A00 = boolValueOf;
        msr.A02 = strA0J;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return msr;
    }
}
