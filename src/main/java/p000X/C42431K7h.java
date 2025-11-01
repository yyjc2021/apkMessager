package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.K7h */
/* loaded from: classes8.dex */
public final class C42431K7h implements InterfaceC60151UAv {

    /* renamed from: $t */
    public final int f2375$t;
    public final int A00;
    public final Object A01;
    public final Object A02;

    public C42431K7h(int i, int i2, Object obj, Object obj2) {
        this.f2375$t = i2;
        this.A02 = obj2;
        this.A00 = i;
        this.A01 = obj;
    }

    public static C141626jv A00(C42431K7h c42431K7h, Integer num, Integer num2, Throwable th) {
        C141626jv c141626jvA01 = AbstractC41826JoJ.A01(num, num2, th);
        c141626jvA01.A04(EnumC40018Iyh.A07, "search_summary");
        AbstractC41143Jcs.A00(c141626jvA01, c42431K7h.A00);
        AbstractC41144Jct.A00((InterfaceC881248q) c42431K7h.A01, c141626jvA01);
        return c141626jvA01;
    }

    public static C141626jv A01(C42431K7h c42431K7h, Integer num, Integer num2, Throwable th) {
        C141626jv c141626jvA01 = AbstractC41826JoJ.A01(num, num2, th);
        c141626jvA01.A05(((C38533IPa) c42431K7h.A02).A00);
        AbstractC41144Jct.A00((InterfaceC881248q) c42431K7h.A01, c141626jvA01);
        AbstractC41143Jcs.A00(c141626jvA01, c42431K7h.A00);
        return c141626jvA01;
    }

    @Override // p000X.InterfaceC60151UAv
    public void C4k(Drawable drawable, Throwable th, long j) {
        (this.f2375$t != 0 ? A01(this, C0RG.A1G, C0RG.A0N, th) : A00(this, C38581IQx.A06, C0RG.A0N, th)).A03();
    }

    @Override // p000X.InterfaceC60151UAv
    public void C5g(Drawable drawable, C4LF c4lf, int i, long j) {
        (this.f2375$t != 0 ? A01(this, C0RG.A1G, C0RG.A0C, null) : A00(this, C38581IQx.A06, C0RG.A0C, null)).A03();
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
        (this.f2375$t != 0 ? A01(this, C0RG.A1G, C0RG.A01, null) : A00(this, C38581IQx.A06, C0RG.A01, null)).A03();
    }
}
