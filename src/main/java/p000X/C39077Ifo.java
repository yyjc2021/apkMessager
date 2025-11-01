package p000X;

import android.graphics.Color;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.widget.TextView;
import com.facebook.common.perftest.DrawFrameLogger;
import com.facebook.messaging.montage.composer.capturebutton.CaptureButton;
import java.lang.ref.WeakReference;
import java.util.Date;

/* renamed from: X.Ifo */
/* loaded from: classes8.dex */
public final class C39077Ifo extends AbstractC56277RzT {

    /* renamed from: $t */
    public final int f2265$t;
    public final Object A00;

    public C39077Ifo(Object obj, int i) {
        this.f2265$t = i;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC56277RzT
    public void A04(long j) {
        int i;
        UAL ual;
        switch (this.f2265$t) {
            case 0:
                long j2 = j / 1000000;
                DrawFrameLogger drawFrameLogger = (DrawFrameLogger) this.A00;
                long j3 = drawFrameLogger.A00;
                if (j3 == -1) {
                    drawFrameLogger.A00 = j2;
                } else {
                    long j4 = j2 - j3;
                    drawFrameLogger.A00 = j2;
                    C02M.A05("BullyDrawFrameLogger.logFrameTime", -680087538);
                    try {
                        int i2 = DrawFrameLogger.A06;
                        if (i2 >= 6000) {
                            i = 846994005;
                        } else {
                            DrawFrameLogger.A0A[i2] = j2;
                            long[] jArr = DrawFrameLogger.A08;
                            jArr[i2] = j4;
                            DrawFrameLogger.A09[i2] = System.currentTimeMillis();
                            if (jArr[i2] > 34 && !DrawFrameLogger.A07) {
                                try {
                                    Thread.sleep(2L);
                                } catch (InterruptedException unused) {
                                }
                                DrawFrameLogger.A05 = (System.nanoTime() / 1000000) - j2;
                                DrawFrameLogger.A07 = true;
                            }
                            DrawFrameLogger.A06++;
                            i = 2140380998;
                        }
                        C02M.A00(i);
                    } catch (Throwable th) {
                        C02M.A00(-1319962434);
                        throw th;
                    }
                }
                drawFrameLogger.A01.Chx(drawFrameLogger.A02);
                return;
            case 1:
                C37851Hyq c37851Hyq = (C37851Hyq) this.A00;
                if (!c37851Hyq.A09.get()) {
                    C37851Hyq.A00(c37851Hyq);
                    return;
                }
                c37851Hyq.A02();
                WeakReference weakReference = c37851Hyq.A00;
                if (weakReference != null && weakReference.get() != null) {
                    AbstractC36435HSq.A0h(weakReference).setVisibility(0);
                    Date date = c37851Hyq.A08;
                    date.setTime(j / 1000000);
                    SpannableString spannableStringA0d = AbstractC36435HSq.A0d(AbstractC10760Rg.A0Z("frame start time: ", c37851Hyq.A07.format(date)));
                    AbstractC36440HSv.A0v(spannableStringA0d, new BackgroundColorSpan(Color.argb(128, 0, 0, 0)));
                    ((TextView) c37851Hyq.A00.get()).setText(spannableStringA0d);
                    ual = c37851Hyq.A04;
                    ual.Cok(this);
                    break;
                } else {
                    return;
                }
                break;
            default:
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                CaptureButton captureButton = (CaptureButton) this.A00;
                float f = CaptureButton.A0b;
                long j5 = jElapsedRealtime - captureButton.A04;
                Long l = captureButton.A09;
                if (l == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (j5 >= l.longValue()) {
                    CaptureButton.A01(captureButton);
                    return;
                } else {
                    captureButton.setProgress(j5 / l.floatValue());
                    ual = (UAL) C273418w.A0D(captureButton.A0O);
                    break;
                }
        }
        ual.Chx(this);
    }
}
