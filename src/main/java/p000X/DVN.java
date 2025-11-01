package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* loaded from: classes6.dex */
public final class DVN implements C4FA {
    public float A00;

    @Override // p000X.C4FA
    public boolean BX5(C4FA c4fa) {
        return AbstractC22359AkK.A1Z(c4fa, this);
    }

    @Override // p000X.C4FA
    public C2HS Bdb(C2HH c2hh, long j) {
        long jA01 = C2HI.A01(this.A00, j);
        return new C2HS(C2HK.A00(jA01), (int) (jA01 & KeyPairVersion.UINT32MAX), null);
    }

    @Override // p000X.C4BZ
    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        return AbstractC22359AkK.A1Z(obj, this);
    }
}
