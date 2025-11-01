package p000X;

import java.security.PrivateKey;
import java.security.Signature;

/* renamed from: X.O1r, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49865O1r implements OVE {
    public final /* synthetic */ C48655NEu A00;

    public C49865O1r(C48655NEu c48655NEu) {
        this.A00 = c48655NEu;
    }

    @Override // p000X.OVE
    public final void DAp(C48643NDz c48643NDz, C48365N0g c48365N0g, byte[] bArr) {
        boolean zA0V = C24750yX.A0V(c48643NDz, bArr);
        try {
            boolean zAreEqual = C24750yX.areEqual(c48643NDz.A04, "MFT_TRUSTED_DEVICE");
            C48655NEu c48655NEu = this.A00;
            String strA0Z = c48643NDz.A03;
            C24750yX.A0C(strA0Z);
            boolean z = !zAreEqual;
            String str = c48655NEu.A01;
            C24750yX.A0G(str, zA0V ? 1 : 0);
            if (z) {
                strA0Z = AbstractC10760Rg.A0Z(str, strA0Z);
            }
            NEt nEt = c48655NEu.A00;
            if (nEt == null) {
                throw AbstractC44810L6p.A0w("Key Store is null!");
            }
            C06D.A02(nEt.A01);
            PrivateKey privateKey = (PrivateKey) nEt.A01.getKey(strA0Z, null);
            boolean zEqualsIgnoreCase = "RSA".equalsIgnoreCase(privateKey.getAlgorithm());
            Signature signature = Signature.getInstance(zEqualsIgnoreCase ? "SHA256withRSA" : "SHA256withECDSA");
            signature.initSign(privateKey);
            signature.update(bArr);
            byte[] bArrSign = signature.sign();
            if (!zEqualsIgnoreCase) {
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
