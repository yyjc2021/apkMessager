package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.K7d */
/* loaded from: classes8.dex */
public final class C42427K7d implements InterfaceC60151UAv {

    /* renamed from: $t */
    public final int f2373$t;
    public final Object A00;
    public final Object A01;

    public C42427K7d(Object obj, Object obj2, int i) {
        this.f2373$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    @Override // p000X.InterfaceC60151UAv
    public void C4k(Drawable drawable, Throwable th, long j) {
        if (this.f2373$t == 0) {
            AbstractC22352AkD.A1R(this.A00);
        } else {
            AbstractC41144Jct.A01(AbstractC41826JoJ.A01(C38573IQp.A04, C0RG.A0N, th), this.A01);
            AbstractC22352AkD.A1T(this.A00);
        }
    }

    @Override // p000X.InterfaceC60151UAv
    public void C5g(Drawable drawable, C4LF c4lf, int i, long j) {
        if (this.f2373$t != 0) {
            AbstractC41144Jct.A01(AbstractC41826JoJ.A01(C38573IQp.A04, C0RG.A0C, null), this.A01);
        } else {
            AbstractC22352AkD.A1R(this.A01);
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
        if (this.f2373$t != 0) {
            AbstractC41144Jct.A01(AbstractC41826JoJ.A01(C38573IQp.A04, C0RG.A01, null), this.A01);
        }
    }
}
