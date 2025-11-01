package p000X;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: X.42Y */
/* loaded from: classes3.dex */
public final class C42Y {
    public UAY A00;
    public C42X A01;
    public AbstractC56250Ryz A02;
    public String A03;
    public String A04;

    public static C4T1 A00(C42Y c42y, C57264Sjx c57264Sjx, byte[] bArr, int i) throws IllegalStateException, C56843SYg, NoSuchAlgorithmException, InvalidKeyException {
        if (c57264Sjx == null) {
            return null;
        }
        if (!c57264Sjx.A00()) {
            throw AnonymousClass001.A0P("Cached token is not redeemable. Neither storage nor ACS should return unredeemable tokens; this should not happen.");
        }
        c57264Sjx.A01++;
        for (Integer num : C0RG.A00(2)) {
            if (i == (1 - num.intValue() != 0 ? 1 : 2)) {
                Mac mac = Mac.getInstance("HmacSHA512");
                if (mac == null) {
                    throw new C56843SYg(AbstractC10760Rg.A0Z("Invalid mac instance: ", "HmacSHA512"));
                }
                mac.init(new SecretKeySpec(c57264Sjx.A05, "HmacSHA512"));
                byte[] bArrDoFinal = mac.doFinal(bArr);
                if (bArrDoFinal == null) {
                    throw new C56843SYg("Generated tag is null.");
                }
                String str = c42y.A04;
                String str2 = c42y.A03;
                String str3 = c57264Sjx.A03;
                byte[] bArr2 = c57264Sjx.A04;
                byte[] bArr3 = c57264Sjx.A05;
                C4T1 c4t1 = new C4T1();
                c4t1.A01 = str;
                c4t1.A00 = str2;
                c4t1.A02 = str3;
                c4t1.A06 = bArrDoFinal;
                c4t1.A04 = bArr2;
                c4t1.A05 = bArr;
                c4t1.A03 = bArr3;
                return c4t1;
            }
        }
        throw new C56843SYg(AbstractC10760Rg.A0V("Unknown cipher suite: ", i));
    }
}
