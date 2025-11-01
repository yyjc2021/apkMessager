package p000X;

import android.os.Bundle;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OP9 extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f3055$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final boolean A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OP9(Object obj, Object obj2, Object obj3, String str, String str2, String str3, int i, boolean z) {
        super(1);
        this.f3055$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = obj3;
        this.A03 = str;
        this.A04 = str2;
        this.A05 = str3;
        this.A06 = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws JSONException {
        TS6 ts6;
        TGV tgv;
        if (this.f3055$t == 0) {
            C24750yX.A0G(obj, 0);
            Object obj2 = this.A01;
            C46090Lpv c46090Lpv = (C46090Lpv) this.A02;
            String strA16 = AbstractC44812L6r.A16(c46090Lpv.A00.A00);
            String str = this.A03;
            String str2 = this.A04;
            String str3 = this.A05;
            C18P.A1I(str, str2);
            C24750yX.A0G(str3, 3);
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            jSONObjectA15.put("rp", AbstractC44811L6q.A0r(obj, "challenge", jSONObjectA15).put("id", str).put("name", "Meta"));
            jSONObjectA15.put("excludeCredentials", AbstractC44810L6p.A12());
            jSONObjectA15.put("timeout", 60000);
            jSONObjectA15.put("attestation", "direct");
            jSONObjectA15.put("user", AbstractC44811L6q.A0r(AbstractC44811L6q.A0r(AbstractC44810L6p.A12().put(AnonymousClass001.A15().put("type", "public-key").put("alg", -7)).put(AnonymousClass001.A15().put("type", "public-key").put("alg", -257)), "pubKeyCredParams", jSONObjectA15).put("residentKey", "preferred"), "authenticatorSelection", jSONObjectA15).put("id", str2).put("name", str3).put("displayName", str3));
            AbstractC47101McJ.A00(strA16, jSONObjectA15);
            String strA03 = C24750yX.A03(jSONObjectA15);
            boolean z = this.A06;
            try {
                JSONObject jSONObject = C18N.A18(strA03).getJSONObject("user");
                String string = jSONObject.getString("name");
                String string2 = jSONObject.isNull("displayName") ? null : jSONObject.getString("displayName");
                C24750yX.A0C(string);
                C46822MRm c46822MRm = new C46822MRm();
                c46822MRm.A01 = string;
                c46822MRm.A00 = string2;
                c46822MRm.A02 = null;
                if (string.length() <= 0) {
                    throw AnonymousClass001.A0L("userId should not be empty");
                }
                Bundle bundleA07 = ECG.A07();
                bundleA07.putString("androidx.credentials.BUNDLE_KEY_SUBTYPE", "androidx.credentials.BUNDLE_VALUE_SUBTYPE_CREATE_PUBLIC_KEY_CREDENTIAL_REQUEST");
                bundleA07.putString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON", strA03);
                bundleA07.putByteArray("androidx.credentials.BUNDLE_KEY_CLIENT_DATA_HASH", null);
                Bundle bundleA04 = ECH.A04("androidx.credentials.BUNDLE_KEY_SUBTYPE", "androidx.credentials.BUNDLE_VALUE_SUBTYPE_CREATE_PUBLIC_KEY_CREDENTIAL_REQUEST");
                bundleA04.putString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON", strA03);
                bundleA04.putByteArray("androidx.credentials.BUNDLE_KEY_CLIENT_DATA_HASH", null);
                LKJ lkj = new LKJ();
                lkj.A03 = "androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL";
                lkj.A01 = bundleA07;
                ((MTF) lkj).A00 = bundleA04;
                lkj.A02 = c46822MRm;
                bundleA07.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
                bundleA07.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
                bundleA04.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lkj.A00 = strA03;
                if (strA03.length() != 0) {
                    try {
                        new JSONObject(strA03);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC42681u7.A02(null, null, new C22389Akp(obj2, lkj, c46090Lpv, (InterfaceC09350Kg) null, 32), AbstractC93754aD.A10(), 3);
                    } catch (Exception unused) {
                    }
                }
                throw AnonymousClass001.A0L("requestJson must not be empty, and must be a valid JSON");
            } catch (Exception unused2) {
                throw AnonymousClass001.A0L("user.name must be defined in requestJson");
            }
        }
        InterfaceC60094U7o interfaceC60094U7o = (InterfaceC60094U7o) obj;
        C24750yX.A0G(interfaceC60094U7o, 0);
        if (this.A06) {
            JYC jyc = (JYC) this.A02;
            String str4 = this.A04;
            String str5 = this.A05;
            String str6 = this.A03;
            Object obj3 = this.A00;
            Object obj4 = this.A01;
            interfaceC60094U7o.Cvk(AbstractC58316T9g.A05, new TGV(str4, new C50368OOe(obj3, 40)));
            if (jyc.A03.A04.getValue() == EnumC39778Iul.A04) {
                HU8 hu8 = new HU8(26, obj4, jyc, jyc);
                ts6 = AbstractC58316T9g.A06;
                tgv = new TGV(str5, hu8);
            } else if (jyc.A01()) {
                HUP hup = new HUP(16, obj4, jyc);
                ts6 = AbstractC58316T9g.A01;
                tgv = new TGV(str6, hup);
            }
            interfaceC60094U7o.Cvk(ts6, tgv);
        }
        return C0Es.A00;
    }
}
