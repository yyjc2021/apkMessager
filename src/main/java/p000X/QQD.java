package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.EffectServiceHost;
import com.facebook.smartcapture.facetracker.FaceTrackerModelsProvider;
import com.facebook.smartcapture.facetracker.FbTrackerProvider;
import com.facebook.smartcapture.logging.SmartCaptureLogger;
import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: classes10.dex */
public final class QQD {
    public long A00;
    public Handler A01;
    public O03 A02;
    public FaceTrackerModelsProvider A03;
    public FbTrackerProvider A04;
    public SmartCaptureLogger A05;
    public String A06;
    public WeakReference A07;
    public WeakReference A08;
    public volatile C53472QIw A09;
    public volatile Map A0A;
    public volatile boolean A0B;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r7v0 X.QQD) */
    public static final synchronized void A00(QQD qqd) {
        synchronized (qqd) {
            Context context = (Context) qqd.A08.get();
            if (context != null && !qqd.A0B) {
                qqd.A01();
                Map map = qqd.A0A;
                if (map != null) {
                    try {
                        SmartCaptureLogger smartCaptureLogger = qqd.A05;
                        smartCaptureLogger.qplMarkerStart(33888866);
                        smartCaptureLogger.qplMarkerAnnotate(33888866, "event", "init");
                        smartCaptureLogger.qplMarkerAnnotate(33888866, "tracker", qqd.A06);
                        qqd.A09 = new C53472QIw(context, map);
                        smartCaptureLogger.qplMarkerEnd(33888866, true);
                    } catch (Exception e) {
                        qqd.A05.qplMarkerEnd(33888866, false);
                        qqd.A02(e);
                    }
                } else {
                    qqd.A0B = true;
                    qqd.A01.post(new RRF(qqd, C0RG.A01));
                    C53032Yd.A03(new RYD(qqd, 25), C53032Yd.A0C);
                }
            }
        }
    }

    public final void A01() {
        C53472QIw c53472QIw = this.A09;
        if (c53472QIw != null) {
            C52587Ppu c52587Ppu = c53472QIw.A00;
            EffectServiceHost effectServiceHostA00 = c52587Ppu.A01;
            if (effectServiceHostA00 == null) {
                effectServiceHostA00 = c52587Ppu.A02.A00(c52587Ppu.A00);
                c52587Ppu.A01 = effectServiceHostA00;
            }
            effectServiceHostA00.cleanupServices();
        }
        this.A09 = null;
        this.A0B = false;
    }

    public final synchronized void A02(Exception exc) {
        this.A05.logError("Failed to fetch face tracker models", exc);
        this.A01.post(new RRF(this, C0RG.A0C));
    }
}
