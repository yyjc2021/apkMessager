package p000X;

import java.security.GeneralSecurityException;
import java.security.Signature;

/* loaded from: classes9.dex */
public final class O1Y implements OXA {
    public final /* synthetic */ C49867O1t A00;
    public final /* synthetic */ C48643NDz A01;
    public final /* synthetic */ C48365N0g A02;
    public final /* synthetic */ byte[] A03;

    public O1Y(C49867O1t c49867O1t, C48643NDz c48643NDz, C48365N0g c48365N0g, byte[] bArr) {
        this.A00 = c49867O1t;
        this.A01 = c48643NDz;
        this.A03 = bArr;
        this.A02 = c48365N0g;
    }

    @Override // p000X.OXA
    public void BqU(Throwable th) {
        this.A02.A00(null, th);
    }

    @Override // p000X.OXA
    public void BqV(MT7 mt7) {
        try {
            Signature signatureA01 = mt7.A02;
            if (signatureA01 == null) {
                signatureA01 = NM4.A01(this.A00.A00.A07, this.A01.A03);
            }
            byte[] bArr = this.A03;
            C24750yX.A0G(signatureA01, 0);
            signatureA01.update(bArr);
            byte[] bArrSign = signatureA01.sign();
            C24750yX.A0C(bArrSign);
            this.A02.A00(AbstractC44812L6r.A16(AbstractC47411Mhg.A00(bArrSign)), null);
        } catch (GeneralSecurityException e) {
            this.A02.A00(null, e);
        } catch (Throwable th) {
            this.A02.A00(null, null);
            throw th;
        }
    }
}
