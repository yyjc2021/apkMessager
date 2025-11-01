package p000X;

import android.os.SystemClock;
import java.util.Map;

/* renamed from: X.Tvc, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59690Tvc implements Runnable {
    public static final String __redex_internal_original_name = "MqttConnectionManager$3";
    public final /* synthetic */ SLN A00;
    public final /* synthetic */ C59153TjH A01;
    public final /* synthetic */ C259213c A02;

    public RunnableC59690Tvc(SLN sln, C59153TjH c59153TjH, C259213c c259213c) {
        this.A00 = sln;
        this.A02 = c259213c;
        this.A01 = c59153TjH;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zA1T;
        C259213c c259213c = this.A02;
        synchronized (c259213c) {
            zA1T = AnonymousClass001.A1T(((C13R) c259213c).A00);
        }
        if (zA1T) {
            SLN sln = this.A00;
            Map map = SLN.A05;
            SystemClock.elapsedRealtime();
            sln.A02.A01(this.A01.A00);
        }
    }
}
