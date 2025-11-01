package p000X;

import android.graphics.Rect;
import android.os.SystemClock;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public final class Tu5 implements Runnable {
    public static final String __redex_internal_original_name = "GiftBoxReleaseView$updateRunnable$1";
    public final /* synthetic */ S3S A00;

    public Tu5(S3S s3s) {
        this.A00 = s3s;
    }

    @Override // java.lang.Runnable
    public final void run() {
        S3S s3s = this.A00;
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = s3s.A04;
        if (j == 0) {
            j = jUptimeMillis - 16;
            s3s.A04 = j;
        }
        float f = (jUptimeMillis - j) / 1000.0f;
        s3s.A04 = jUptimeMillis;
        List list = s3s.A07;
        int size = list.size();
        while (true) {
            size--;
            if (-1 >= size) {
                break;
            }
            C57164ShW c57164ShW = (C57164ShW) list.get(size);
            TG4 tg4 = c57164ShW.A02;
            TFF tff = c57164ShW.A03;
            Rect bounds = c57164ShW.A01.getBounds();
            C24750yX.A0C(bounds);
            if (c57164ShW.A00 == 0.0f && s3s.getWidth() > 0) {
                c57164ShW.A00 = tff.A05 + ((float) bounds.centerX()) > AbstractC36435HSq.A04(s3s) * 0.5f ? -1.0f : 1.0f;
            }
            tg4.A00(f);
            float f2 = c57164ShW.A00;
            float f3 = tg4.A09;
            float f4 = f2 * (-f3);
            tg4.A08 = f4 * (f3 >= 0.0f ? 0.125f : 0.5f);
            tg4.A04 = f4 * (f3 < 0.0f ? 0.1f : 0.05f);
            float f5 = f3 / s3s.A01;
            if (f5 < 0.0f) {
                f5 = 0.0f;
            }
            tg4.A05 = f5;
            tg4.A06 = f5;
            tg4.A01(tff, f);
            if (s3s.getHeight() != 0) {
                Rect bounds2 = c57164ShW.A01.getBounds();
                C24750yX.A0C(bounds2);
                int iMax = Math.max(bounds2.width(), bounds2.height());
                TFF tff2 = c57164ShW.A03;
                if ((bounds2.top + tff2.A06) - (tff2.A03 * iMax) > AbstractC36435HSq.A05(s3s)) {
                    list.remove(size);
                }
            }
            C56353S2i c56353S2i = c57164ShW.A01;
            float f6 = c56353S2i.A02;
            float fMin = Math.min(f6 + (s3s.A02 * f), s3s.A03);
            if (f6 != fMin) {
                c56353S2i.A02 = fMin;
                c56353S2i.A0H = true;
                c56353S2i.invalidateSelf();
            }
            float f7 = tg4.A09 / 260.0f;
            C62D c62d = c56353S2i.A0F;
            if (c62d != null) {
                c62d.A02();
            }
            c56353S2i.A0F = null;
            if (c56353S2i.A00 != f7) {
                c56353S2i.A00 = f7;
                c56353S2i.invalidateSelf();
            }
        }
        s3s.invalidate();
        if (!list.isEmpty()) {
            s3s.postOnAnimation(s3s.A06);
            return;
        }
        s3s.A04 = 0L;
        Function1 function1 = s3s.A08;
        if (function1 != null) {
            function1.invoke(s3s);
        }
    }
}
