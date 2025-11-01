package p000X;

import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* renamed from: X.Os6, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51381Os6 extends TextureView {
    public C53404QFv A00;

    public void A00(C53404QFv c53404QFv) {
        this.A00 = c53404QFv;
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        C131836Im c131836Im;
        SurfaceTexture surfaceTexture;
        int iA06 = C0DX.A06(-611666345);
        C53404QFv c53404QFv = this.A00;
        if (c53404QFv != null) {
            SurfaceTexture surfaceTexture2 = c53404QFv.A00.A00;
            if (surfaceTexture2 == null || getSurfaceTexture() == surfaceTexture2) {
                hashCode();
                AbstractC18990nK.A00(surfaceTexture2);
                AbstractC18990nK.A00(getSurfaceTexture());
            } else {
                hashCode();
                surfaceTexture2.hashCode();
                AbstractC18990nK.A00(getSurfaceTexture());
                setSurfaceTexture(surfaceTexture2);
            }
        }
        super.onAttachedToWindow();
        C53404QFv c53404QFv2 = this.A00;
        if (c53404QFv2 != null && (surfaceTexture = (c131836Im = c53404QFv2.A00).A00) != null) {
            c131836Im.A0D(surfaceTexture, false);
        }
        C0DX.A0C(1227219556, iA06);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-191577135);
        C53404QFv c53404QFv = this.A00;
        if (c53404QFv != null) {
            hashCode();
            AbstractC18990nK.A00(getSurfaceTexture());
            C131836Im c131836Im = c53404QFv.A00;
            C51064OjR c51064OjR = ((AbstractC51089Ojq) c131836Im).A02;
            if (c51064OjR != null) {
                c51064OjR.A02(c131836Im.A08, c131836Im.A04 ? "clean for reuse (async)" : "clean for reuse");
            }
            if (!c131836Im.A04) {
                c131836Im.A03 = false;
            }
        }
        super.onDetachedFromWindow();
        C0DX.A0C(-375088802, iA06);
    }
}
