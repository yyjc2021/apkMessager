package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.K7e, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42428K7e implements InterfaceC60151UAv {
    public final /* synthetic */ InterfaceC881248q A00;
    public final /* synthetic */ C2JG A01;
    public final /* synthetic */ boolean A02;

    public C42428K7e(InterfaceC881248q interfaceC881248q, C2JG c2jg, boolean z) {
        this.A00 = interfaceC881248q;
        this.A02 = z;
        this.A01 = c2jg;
    }

    @Override // p000X.InterfaceC60151UAv
    public void C4k(Drawable drawable, Throwable th, long j) {
        C141626jv c141626jvA01 = AbstractC41826JoJ.A01(IQC.A08, C0RG.A0N, th);
        AbstractC41144Jct.A00(this.A00, c141626jvA01);
        c141626jvA01.A03();
    }

    @Override // p000X.InterfaceC60151UAv
    public void C5g(Drawable drawable, C4LF c4lf, int i, long j) {
        C141626jv c141626jvA01 = AbstractC41826JoJ.A01(IQC.A08, C0RG.A0C, null);
        AbstractC41144Jct.A00(this.A00, c141626jvA01);
        c141626jvA01.A03();
        if (this.A02) {
            this.A01.A02();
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
        C141626jv c141626jvA01 = AbstractC41826JoJ.A01(IQC.A08, C0RG.A01, null);
        AbstractC41144Jct.A00(this.A00, c141626jvA01);
        c141626jvA01.A03();
        if (this.A02) {
            this.A01.A01();
        }
    }
}
