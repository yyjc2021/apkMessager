package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.K7a, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42424K7a implements InterfaceC60151UAv {
    public final /* synthetic */ C50909Ogp A00;
    public final /* synthetic */ String A01;

    public C42424K7a(C50909Ogp c50909Ogp, String str) {
        this.A01 = str;
        this.A00 = c50909Ogp;
    }

    @Override // p000X.InterfaceC60151UAv
    public void C4k(Drawable drawable, Throwable th, long j) {
        AbstractC17300kB.A04(C50909Ogp.class, AbstractC10760Rg.A0Z("Failed to load thumbnail from URL: ", this.A01), th);
        this.A00.A0F = null;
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
