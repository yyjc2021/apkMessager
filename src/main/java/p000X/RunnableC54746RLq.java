package p000X;

import android.media.ImageReader;

/* renamed from: X.RLq, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54746RLq implements Runnable {
    public static final String __redex_internal_original_name = "InputFramesProvider$4";
    public final /* synthetic */ C54122Qpj A00;

    public RunnableC54746RLq(C54122Qpj c54122Qpj) {
        this.A00 = c54122Qpj;
    }

    @Override // java.lang.Runnable
    public void run() {
        C54122Qpj c54122Qpj = this.A00;
        ImageReader imageReader = c54122Qpj.A03;
        if (imageReader == null || imageReader.getWidth() != c54122Qpj.A02 || c54122Qpj.A03.getHeight() != c54122Qpj.A01) {
            C54122Qpj.A01(c54122Qpj);
            C54122Qpj.A00(c54122Qpj);
        }
        if (c54122Qpj.A0E) {
            c54122Qpj.A04.open();
        }
    }
}
