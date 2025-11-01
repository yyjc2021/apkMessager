package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.Tag, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58669Tag implements U9D {
    public final /* synthetic */ UBM A00;

    public C58669Tag(UBM ubm) {
        this.A00 = ubm;
    }

    @Override // p000X.U9D
    public void BUL(float f, float f2, float f3, float f4) {
        C58667Tae c58667Tae = ((C58666Tad) this.A00).A02;
        C58450TGl c58450TGl = c58667Tae.A02;
        UB7 ub7 = c58450TGl.A01;
        long j = c58450TGl.A00;
        long jA0T = AbstractC56226RyZ.A0T(AbstractC36439HSu.A01(j) - (f3 + f), AbstractC56224RyX.A04(j, KeyPairVersion.UINT32MAX) - (f4 + f2));
        if (AbstractC36439HSu.A01(jA0T) < 0.0f || AbstractC56224RyX.A04(jA0T, KeyPairVersion.UINT32MAX) < 0.0f) {
            throw AnonymousClass001.A0L("Width and height must be greater than or equal to zero");
        }
        c58667Tae.A02.A00 = jA0T;
        ub7.DFr(f, f2);
    }

    @Override // p000X.U9D
    public void DFr(float f, float f2) {
        ((C58666Tad) this.A00).A02.A02.A01.DFr(f, f2);
    }
}
