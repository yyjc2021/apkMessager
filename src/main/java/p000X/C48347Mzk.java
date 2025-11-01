package p000X;

import java.net.InetAddress;
import java.net.UnknownHostException;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mzk, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48347Mzk {
    public long A00;
    public C22I A01;
    public MVF A02;

    public void A00(Integer num, String str, long j, long j2, long j3) {
        String str2;
        String strA0Z;
        String str3;
        MVF mvf = this.A02;
        Integer num2 = mvf.A01;
        Integer num3 = C0RG.A00;
        if (num2 == num3) {
            num3 = C0RG.A01;
        }
        try {
            str2 = mvf.A02;
            strA0Z = AbstractC10760Rg.A0h(InetAddress.getByName(str2).getHostAddress(), ":", 443);
        } catch (UnknownHostException unused) {
            String strA00 = C18M.A00(739);
            str2 = mvf.A02;
            strA0Z = AbstractC10760Rg.A0Z(strA00, str2);
        }
        Integer num4 = C0RG.A01;
        boolean zA1S = AnonymousClass001.A1S(str);
        if (num != null) {
            switch (num.intValue()) {
                case 1:
                    str3 = "CONNECTION";
                    break;
                case 2:
                    str3 = "GENERATE_REQUEST_PAYLOAD";
                    break;
                case 3:
                    str3 = "WRITE_REQUEST_PAYLOAD";
                    break;
                case 4:
                    str3 = "DISCONNECTION_AFTER_INTERRUPTION";
                    break;
                case 5:
                    str3 = "READ_RESPONSE";
                    break;
                case 6:
                    str3 = "DISCONNECTION";
                    break;
                default:
                    str3 = "INITIALIZATION";
                    break;
            }
        } else {
            str3 = null;
        }
        MW1 mw1 = new MW1();
        mw1.A06 = num4;
        mw1.A05 = num3;
        mw1.A09 = strA0Z;
        mw1.A0A = str2;
        mw1.A0B = zA1S;
        mw1.A07 = str;
        mw1.A08 = str3;
        mw1.A04 = j2;
        mw1.A02 = System.currentTimeMillis();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mw1.A00 = this.A00;
        mw1.A03 = j;
        mw1.A01 = j3;
        this.A01.A05(mw1);
    }
}
