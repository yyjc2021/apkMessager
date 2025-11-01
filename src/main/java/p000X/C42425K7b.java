package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.widget.CustomFrameLayout;

/* renamed from: X.K7b, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42425K7b implements InterfaceC60151UAv {

    /* renamed from: $t */
    public final int f2372$t;
    public final Object A00;

    public C42425K7b(Object obj, int i) {
        this.f2372$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC60151UAv
    public void C4k(Drawable drawable, Throwable th, long j) {
        if (this.f2372$t == 0) {
            K4X k4x = (K4X) this.A00;
            C2C8 c2c8 = K4X.A0F;
            k4x.A01.setVisibility(0);
            CustomFrameLayout customFrameLayout = k4x.A0C;
            customFrameLayout.setLongClickable(false);
            customFrameLayout.setClickable(false);
        }
    }

    @Override // p000X.InterfaceC60151UAv
    public void C5g(Drawable drawable, C4LF c4lf, int i, long j) {
        if (this.f2372$t != 0) {
            ((C2JG) this.A00).A02();
            return;
        }
        K4X k4x = (K4X) this.A00;
        C2C8 c2c8 = K4X.A0F;
        k4x.A01.setVisibility(8);
        CustomFrameLayout customFrameLayout = k4x.A0C;
        customFrameLayout.setLongClickable(true);
        customFrameLayout.setClickable(true);
    }

    @Override // p000X.InterfaceC60151UAv
    public void C9r(long j, Throwable th) {
    }

    @Override // p000X.InterfaceC60151UAv
    public void C9w(C4LF c4lf, long j) {
        if (this.f2372$t != 0) {
            ((C2JG) this.A00).A02();
        }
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
