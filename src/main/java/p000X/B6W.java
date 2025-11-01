package p000X;

import android.graphics.drawable.Drawable;

/* loaded from: classes6.dex */
public final class B6W extends AbstractC36459HTy {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C41681s6 A02;

    public B6W(C41681s6 c41681s6, int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
        this.A02 = c41681s6;
    }

    @Override // p000X.AbstractC36459HTy, p000X.InterfaceC60151UAv
    public void C4k(Drawable drawable, Throwable th, long j) {
        if (this.A01 < this.A00) {
            C41681s6 c41681s6 = this.A02;
            if (c41681s6.A02 != null) {
                c41681s6.A0S(AbstractC22359AkK.A0N(), "updateState:FrescoVitoTapToRetryImage.onImageFailure");
            }
        }
    }
}
