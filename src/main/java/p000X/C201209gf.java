package p000X;

import android.view.SurfaceHolder;
import android.view.TextureView;
import com.facebook.scaledtextureview.ScaledTextureView;
import com.google.common.base.Preconditions;

/* renamed from: X.9gf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201209gf {
    public SurfaceHolder.Callback A00;
    public TextureView.SurfaceTextureListener A01;
    public C208869wE A02;
    public C0M4 A03;
    public C0M4 A04;
    public C206119q6 A05;
    public QFA A06;
    public ScaledTextureView A07;

    public void A00(float f) {
        int iA01 = ((C177158Rg) this.A03.get()).A01();
        if (iA01 > 0) {
            ScaledTextureView scaledTextureView = this.A07;
            Preconditions.checkNotNull(scaledTextureView);
            scaledTextureView.A04 = ((C177158Rg) r2.get()).A02() / iA01;
            scaledTextureView.A02 = 0.2d;
            scaledTextureView.A01 = 0.5d;
            scaledTextureView.requestLayout();
        }
        ScaledTextureView scaledTextureView2 = this.A07;
        Preconditions.checkNotNull(scaledTextureView2);
        if (f != scaledTextureView2.A03) {
            scaledTextureView2.A03 = f;
            scaledTextureView2.requestLayout();
            ScaledTextureView.A02(scaledTextureView2);
        }
    }
}
