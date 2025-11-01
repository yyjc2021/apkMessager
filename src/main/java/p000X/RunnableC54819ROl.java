package p000X;

import java.text.DecimalFormat;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* renamed from: X.ROl */
/* loaded from: classes10.dex */
public final class RunnableC54819ROl implements Runnable {
    public static final String __redex_internal_original_name = "AlphaMaskEglRenderer$logStatisticsRunnable$1";
    public final /* synthetic */ TextureViewSurfaceTextureListenerC54163QxS A00;

    public RunnableC54819ROl(TextureViewSurfaceTextureListenerC54163QxS textureViewSurfaceTextureListenerC54163QxS) {
        this.A00 = textureViewSurfaceTextureListenerC54163QxS;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextureViewSurfaceTextureListenerC54163QxS textureViewSurfaceTextureListenerC54163QxS = this.A00;
        UUID uuid = TextureViewSurfaceTextureListenerC54163QxS.A0Z;
        DecimalFormat decimalFormat = new DecimalFormat("#.0");
        long jNanoTime = System.nanoTime();
        synchronized (textureViewSurfaceTextureListenerC54163QxS.A0I) {
            long j = jNanoTime - textureViewSurfaceTextureListenerC54163QxS.A09;
            if (j > 0) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Duration: ");
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                sbA0k.append(timeUnit.toMillis(j));
                sbA0k.append(" ms. Frames received: ");
                sbA0k.append(textureViewSurfaceTextureListenerC54163QxS.A03);
                sbA0k.append(". Dropped: ");
                sbA0k.append(textureViewSurfaceTextureListenerC54163QxS.A02);
                sbA0k.append(". Rendered: ");
                sbA0k.append(textureViewSurfaceTextureListenerC54163QxS.A04);
                sbA0k.append(". Render fps: ");
                sbA0k.append(decimalFormat.format((textureViewSurfaceTextureListenerC54163QxS.A04 * AbstractC50864Ofz.A0K()) / j));
                sbA0k.append(". Average render time: ");
                long j2 = textureViewSurfaceTextureListenerC54163QxS.A08;
                int i = textureViewSurfaceTextureListenerC54163QxS.A04;
                sbA0k.append(i <= 0 ? "NA" : AbstractC50865Og0.A0x(timeUnit, i, j2));
                sbA0k.append(". Average swapBuffer time: ");
                long j3 = textureViewSurfaceTextureListenerC54163QxS.A07;
                int i2 = textureViewSurfaceTextureListenerC54163QxS.A04;
                sbA0k.append(i2 <= 0 ? "NA" : AbstractC50865Og0.A0x(timeUnit, i2, j3));
                TextureViewSurfaceTextureListenerC54163QxS.A01(textureViewSurfaceTextureListenerC54163QxS, AnonymousClass001.A0g(sbA0k, '.'));
                TextureViewSurfaceTextureListenerC54163QxS.A00(textureViewSurfaceTextureListenerC54163QxS, jNanoTime);
            }
        }
        synchronized (textureViewSurfaceTextureListenerC54163QxS.A0J) {
            QO7 qo7 = textureViewSurfaceTextureListenerC54163QxS.A0R;
            if (qo7 != null) {
                HandlerC51349OrS handlerC51349OrS = qo7.A03;
                Runnable runnable = textureViewSurfaceTextureListenerC54163QxS.A0L;
                handlerC51349OrS.removeCallbacks(runnable);
                AbstractC50865Og0.A1M(qo7.A03, runnable);
            }
        }
    }
}
