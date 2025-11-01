package p000X;

import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.Signature;

/* renamed from: X.O1s */
/* loaded from: classes9.dex */
public final class C49866O1s implements OVE {
    public final /* synthetic */ NM4 A00;

    public C49866O1s(NM4 nm4) {
        this.A00 = nm4;
    }

    @Override // p000X.OVE
    public void DAp(C48643NDz c48643NDz, C48365N0g c48365N0g, byte[] bArr) {
        PrivateKey privateKey;
        boolean zEqualsIgnoreCase;
        Signature signature;
        C24750yX.A0I(c48643NDz, bArr);
        try {
            NM4 nm4 = this.A00;
            String str = c48643NDz.A03;
            if (str.equalsIgnoreCase("MFT_TRUSTED_DEVICE")) {
                M7X m7x = new M7X("autofill_key");
                zEqualsIgnoreCase = true;
                signature = Signature.getInstance("SHA256withRSA");
                privateKey = m7x.A01.getPrivate();
            } else {
                NEt nEt = nm4.A01;
                if (nEt == null) {
                    throw AbstractC44810L6p.A0w("Key Store is null!");
                }
                String strA0Z = AbstractC10760Rg.A0Z(nm4.A03, str);
                KeyStore keyStore = nEt.A01;
                C06D.A02(keyStore);
                privateKey = (PrivateKey) keyStore.getKey(strA0Z, null);
                zEqualsIgnoreCase = "RSA".equalsIgnoreCase(privateKey.getAlgorithm());
                signature = Signature.getInstance(zEqualsIgnoreCase ? "SHA256withRSA" : "SHA256withECDSA");
            }
            signature.initSign(privateKey);
            boolean z = !zEqualsIgnoreCase;
            signature.update(bArr);
            byte[] bArrSign = signature.sign();
            if (z) {
                C24750yX.A0C(bArrSign);
                bArrSign = AbstractC47411Mhg.A00(bArrSign);
            }
            c48365N0g.A00(AbstractC44812L6r.A16(bArrSign), null);
        } catch (Exception e) {
            c48365N0g.A00(null, e);
        } catch (Throwable th) {
            c48365N0g.A00(null, null);
            throw th;
        }
    }
}
