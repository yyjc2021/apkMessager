package p000X;

import android.graphics.drawable.Drawable;
import com.google.common.base.Platform;

/* renamed from: X.K7c, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42426K7c implements InterfaceC60151UAv {
    public final /* synthetic */ C40983JaD A00;
    public final /* synthetic */ boolean A01;

    public C42426K7c(C40983JaD c40983JaD, boolean z) {
        this.A00 = c40983JaD;
        this.A01 = z;
    }

    @Override // p000X.InterfaceC60151UAv
    public void C4k(Drawable drawable, Throwable th, long j) {
        C53512a1 c53512a1;
        C53512a1 c53512a12;
        C40983JaD c40983JaD = this.A00;
        boolean z = this.A01;
        C7n7 c7n7 = c40983JaD.A0B;
        if ((c7n7 == null || !c7n7.BRS()) && z && (c53512a1 = c40983JaD.A0I) != null) {
            String str = c53512a1.A07;
            if (Platform.stringIsNullOrEmpty(str)) {
                return;
            }
            C53872ab c53872ab = c40983JaD.A0L;
            if (c53872ab == null || !c53872ab.A02(str)) {
                C40983JaD.A00(C1075053c.A03().A03(c40983JaD.A05.getResources(), null, c40983JaD.A0A, null, c40983JaD.A0D, C5LL.A01(((C51182Of) c40983JaD.A0G.get()).A02(c53512a1), null), c40983JaD.A09, false), c40983JaD, false);
                return;
            }
            c40983JaD.A0C = null;
            if (c40983JaD.A0L == null || (c53512a12 = c40983JaD.A0I) == null || c53512a12.A06 != EnumC51172Oe.A0c) {
                return;
            }
            c40983JaD.A0G.get();
            int iA00 = C51182Of.A00(c53512a12);
            c40983JaD.A04 = iA00;
            C53872ab c53872ab2 = c40983JaD.A0L;
            c53872ab2.A05 = true;
            c53872ab2.A00 = iA00;
        }
    }

    @Override // p000X.InterfaceC60151UAv
    public void C5g(Drawable drawable, C4LF c4lf, int i, long j) {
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
    }
}
