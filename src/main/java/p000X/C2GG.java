package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* renamed from: X.2GG, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2GG extends AbstractC88894Cm {
    public C2GF A00;
    public C41681s6 A01;

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A00;
    }

    public final void A2O() {
        A2U(ImageView.ScaleType.CENTER);
    }

    public void A2P(int i) {
        this.A00.A00 = i;
    }

    public void A2Q(int i) {
        this.A00.A00 = this.A02.A08(i, 0);
    }

    public void A2R(int i) {
        this.A00.A00 = this.A02.A03(i);
    }

    public void A2S(int i) {
        this.A00.A01 = this.A02.A0A(i);
    }

    public void A2T(Drawable drawable) {
        this.A00.A01 = drawable;
    }

    public void A2U(ImageView.ScaleType scaleType) {
        this.A00.A02 = scaleType;
    }
}
