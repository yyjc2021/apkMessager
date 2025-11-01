package p000X;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.media.MediaPlayer;

/* renamed from: X.7JF */
/* loaded from: classes4.dex */
public final class C7JF extends AbstractC56265RzH {
    public MediaPlayer A00;

    @Override // p000X.AbstractC56265RzH
    public void A08(float f) throws IllegalStateException {
        MediaPlayer mediaPlayer = this.A00;
        if (mediaPlayer != null) {
            AbstractC56263RzF abstractC56263RzF = this.A04;
            float[] fArr = abstractC56263RzF.A0w;
            if (fArr == null && abstractC56263RzF.A0y == null) {
                return;
            }
            float f2 = fArr == null ? 0.0f : fArr[0];
            C7JE[] c7jeArr = abstractC56263RzF.A0y;
            C7JE c7je = c7jeArr == null ? null : c7jeArr[0];
            C6QR c6qr = this.A0B;
            float f3 = c6qr.A0E.A00;
            mediaPlayer.setVolume((float) Math.pow(10.0d, C6QZ.A00(c7je, f2, f, f3) / 20.0f), (float) Math.pow(10.0d, C6QZ.A00(c7jeArr != null ? c7jeArr[1] : null, fArr != null ? fArr[1] : 0.0f, f, f3) / 20.0f));
            if (this.A00.isPlaying()) {
                return;
            }
            if (this.A00 != null) {
                float f4 = abstractC56263RzF.A04;
                float duration = ((f - f4) / (abstractC56263RzF.A0E - f4)) * r2.getDuration();
                if (Math.abs(this.A00.getCurrentPosition() - duration) > 0.1f) {
                    this.A00.seekTo((int) duration);
                }
            }
            if (c6qr.A01 == 1) {
                this.A00.start();
            }
        }
    }

    @Override // p000X.AbstractC56265RzH
    public void A09(Canvas canvas) {
    }

    @Override // p000X.AbstractC56265RzH
    public void A0C(RectF rectF) {
        rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
    }
}
