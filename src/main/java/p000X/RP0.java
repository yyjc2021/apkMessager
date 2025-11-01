package p000X;

import java.text.DecimalFormat;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public final class RP0 implements Runnable {
    public static final String __redex_internal_original_name = "EglRenderer$2";
    public final /* synthetic */ SurfaceHolderCallbackC54154QxH A00;

    public RP0(SurfaceHolderCallbackC54154QxH surfaceHolderCallbackC54154QxH) {
        this.A00 = surfaceHolderCallbackC54154QxH;
    }

    @Override // java.lang.Runnable
    public void run() {
        SurfaceHolderCallbackC54154QxH surfaceHolderCallbackC54154QxH = this.A00;
        UUID uuid = SurfaceHolderCallbackC54154QxH.A0X;
        DecimalFormat decimalFormat = new DecimalFormat("#.0");
        long jNanoTime = System.nanoTime();
        synchronized (surfaceHolderCallbackC54154QxH.A0F) {
            long j = jNanoTime - surfaceHolderCallbackC54154QxH.A09;
            if (j > 0) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Duration: ");
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                sbA0k.append(timeUnit.toMillis(j));
                sbA0k.append(" ms. Frames received: ");
                sbA0k.append(surfaceHolderCallbackC54154QxH.A03);
                sbA0k.append(". Dropped: ");
                sbA0k.append(surfaceHolderCallbackC54154QxH.A02);
                sbA0k.append(". Rendered: ");
                sbA0k.append(surfaceHolderCallbackC54154QxH.A04);
                sbA0k.append(". Render fps: ");
                sbA0k.append(decimalFormat.format((surfaceHolderCallbackC54154QxH.A04 * AbstractC50864Ofz.A0K()) / j));
                sbA0k.append(". Average render time: ");
                long j2 = surfaceHolderCallbackC54154QxH.A08;
                int i = surfaceHolderCallbackC54154QxH.A04;
                sbA0k.append(i <= 0 ? "NA" : AbstractC50865Og0.A0x(timeUnit, i, j2));
                sbA0k.append(". Average swapBuffer time: ");
                long j3 = surfaceHolderCallbackC54154QxH.A07;
                int i2 = surfaceHolderCallbackC54154QxH.A04;
                sbA0k.append(i2 <= 0 ? "NA" : AbstractC50865Og0.A0x(timeUnit, i2, j3));
                SurfaceHolderCallbackC54154QxH.A01(AnonymousClass001.A0e(".", sbA0k), surfaceHolderCallbackC54154QxH);
                SurfaceHolderCallbackC54154QxH.A02(surfaceHolderCallbackC54154QxH, jNanoTime);
            }
        }
        synchronized (surfaceHolderCallbackC54154QxH.A0G) {
            QO7 qo7 = surfaceHolderCallbackC54154QxH.A0Q;
            if (qo7 != null) {
                HandlerC51349OrS handlerC51349OrS = qo7.A03;
                Runnable runnable = surfaceHolderCallbackC54154QxH.A0I;
                handlerC51349OrS.removeCallbacks(runnable);
                AbstractC50865Og0.A1M(surfaceHolderCallbackC54154QxH.A0Q.A03, runnable);
            }
        }
    }
}
