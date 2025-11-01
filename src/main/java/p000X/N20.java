package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class N20 {
    public final C273418w A00 = C273318u.A00(131541);
    public final C0M4 A02 = ECG.A0M();
    public final InterfaceC056402f A01 = ((C056302e) C272118f.A01(66309)).A00("pw_enc_key");

    public C48120Mu5 A00() {
        Integer num;
        if (!((C48242Mxj) C273418w.A0D(this.A00)).A00()) {
            C0M4 c0m4 = this.A02;
            return new C48120Mu5(C18N.A08(C18N.A0N(c0m4), 18579208183809665L), ((MobileConfigUnsafeContext) C18N.A0N(c0m4)).BGE(18860683160584672L, ""), 1000L);
        }
        InterfaceC056402f interfaceC056402f = this.A01;
        int i = interfaceC056402f.getInt("pw_enc_key_id", -1);
        String string = interfaceC056402f.getString("pw_enc_public_key", null);
        long j = interfaceC056402f.getLong("pw_enc_key_expiry_timestamp_ms", -1L);
        String string2 = interfaceC056402f.getString("pw_enc_key_state", null);
        if (i == -1 || string == null || j == -1 || string2 == null) {
            return null;
        }
        if (string2.equals("ENCRYPTION_WITH_TAGGING")) {
            num = C0RG.A00;
        } else {
            if (!string2.equals("PLAINTEXT_WITH_TAGGING")) {
                throw AnonymousClass001.A0L(string2);
            }
            num = C0RG.A01;
        }
        C24750yX.A0G(num, 4);
        C48120Mu5 c48120Mu5 = new C48120Mu5();
        c48120Mu5.A00 = i;
        c48120Mu5.A03 = string;
        c48120Mu5.A01 = j;
        c48120Mu5.A02 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c48120Mu5;
    }

    public void A01(C48120Mu5 c48120Mu5) {
        C24750yX.A0G(c48120Mu5, 0);
        if (((C48242Mxj) C273418w.A0D(this.A00)).A00()) {
            int i = c48120Mu5.A00;
            String str = c48120Mu5.A03;
            long j = c48120Mu5.A01;
            String str2 = 1 - c48120Mu5.A02.intValue() != 0 ? "ENCRYPTION_WITH_TAGGING" : "PLAINTEXT_WITH_TAGGING";
            C06F c06fAQD = this.A01.AQD();
            c06fAQD.A08("pw_enc_key_id", i);
            c06fAQD.A0A("pw_enc_public_key", str);
            c06fAQD.A09("pw_enc_key_expiry_timestamp_ms", j);
            c06fAQD.A0A("pw_enc_key_state", str2);
            c06fAQD.A0D();
        }
    }
}
