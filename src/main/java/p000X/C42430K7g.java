package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.K7g, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42430K7g implements InterfaceC60151UAv {

    /* renamed from: $t */
    public final int f2374$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;

    public C42430K7g(C479229a c479229a, C2JG c2jg, C40306J9b c40306J9b, int i, boolean z) {
        this.f2374$t = i;
        this.A01 = c479229a;
        this.A03 = z;
        this.A02 = c40306J9b;
        this.A00 = c2jg;
    }

    @Override // p000X.InterfaceC60151UAv
    public void C4k(Drawable drawable, Throwable th, long j) {
        AbstractC41144Jct.A01(AbstractC41826JoJ.A01(this.f2374$t != 0 ? IPM.A06 : IPL.A06, C0RG.A0N, th), this.A01);
    }

    @Override // p000X.InterfaceC60151UAv
    public void C5g(Drawable drawable, C4LF c4lf, int i, long j) {
        if (this.f2374$t != 0) {
            AbstractC41144Jct.A01(AbstractC41826JoJ.A01(IPM.A06, C0RG.A0C, null), this.A01);
            if (this.A03) {
                C40306J9b c40306J9b = (C40306J9b) this.A02;
                if (c40306J9b == null || c40306J9b.A00 == null) {
                    ((C2JG) this.A00).A02();
                    return;
                }
                return;
            }
            return;
        }
        AbstractC41144Jct.A01(AbstractC41826JoJ.A01(IPL.A06, C0RG.A0C, null), this.A01);
        if (this.A03) {
            C40306J9b c40306J9b2 = (C40306J9b) this.A02;
            if (c40306J9b2 == null || c40306J9b2.A00 == null) {
                ((C2JG) this.A00).A02();
            }
        }
    }

    @Override // p000X.InterfaceC60151UAv
    public void C9r(long j, Throwable th) {
    }

    @Override // p000X.InterfaceC60151UAv
    public void C9w(C4LF c4lf, long j) {
    }

    @Override // p000X.InterfaceC60151UAv
    public void CKE(Drawable drawable, long j) {
    }

    @Override // p000X.InterfaceC60151UAv
    public void COj(long j) {
    }

    @Override // p000X.InterfaceC60151UAv
    public void CXS(long j, Object obj) {
        if (this.f2374$t != 0) {
            AbstractC41144Jct.A01(AbstractC41826JoJ.A01(IPM.A06, C0RG.A01, null), this.A01);
            if (this.A03) {
                C40306J9b c40306J9b = (C40306J9b) this.A02;
                if (c40306J9b == null || c40306J9b.A00 == null) {
                    AbstractC22352AkD.A1T(this.A00);
                    return;
                }
                return;
            }
            return;
        }
        AbstractC41144Jct.A01(AbstractC41826JoJ.A01(IPL.A06, C0RG.A01, null), this.A01);
        if (this.A03) {
            C40306J9b c40306J9b2 = (C40306J9b) this.A02;
            if (c40306J9b2 == null || c40306J9b2.A00 == null) {
                AbstractC22352AkD.A1T(this.A00);
            }
        }
    }
}
