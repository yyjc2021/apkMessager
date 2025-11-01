package p000X;

import android.os.Handler;
import android.view.Surface;
import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.RQz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54874RQz implements Runnable {
    public static final String __redex_internal_original_name = "SurfaceVideoEncoderImpl$1";
    public final /* synthetic */ R5Z A00;
    public final /* synthetic */ R7D A01;

    public RunnableC54874RQz(R5Z r5z, R7D r7d) {
        this.A01 = r7d;
        this.A00 = r5z;
    }

    @Override // java.lang.Runnable
    public void run() {
        R7D r7d = this.A01;
        R5Z r5z = this.A00;
        Handler handlerA00 = r5z.A00();
        StringBuilder sb = r7d.A06;
        sb.append("asyncStop, ");
        try {
            if (r7d.A00 != null) {
                if (r7d.A0B) {
                    r7d.A00.signalEndOfInputStream();
                    R7D.A02(r7d, true);
                } else {
                    r7d.A03 = true;
                }
            }
            Surface surface = r7d.A02;
            if (surface != null) {
                surface.release();
            }
            if (r7d.A00 != null) {
                if (r7d.A0B) {
                    r7d.A00.stop();
                }
                r7d.A00.release();
            }
            r7d.A0A = C0RG.A0N;
            r7d.A00 = null;
            r7d.A02 = null;
            r7d.A01 = null;
            sb.append("asyncStop end, ");
            if (r7d.A03) {
                AbstractC53611QSv.A01(r5z, handlerA00);
                return;
            }
            C51781P2m c51781P2m = new C51781P2m(23303, "Codec not in End-Of-Stream stage when stopping");
            c51781P2m.A04(TraceFieldType.CurrentState, Q6G.A00(r7d.A0A));
            c51781P2m.A04("method_invocation", sb.toString());
            AbstractC53611QSv.A00(handlerA00, c51781P2m, r5z);
        } catch (Exception e) {
            C51781P2m c51781P2m2 = new C51781P2m(23303, e);
            R7D.A01(c51781P2m2, r7d, e);
            r7d.A0A = C0RG.A0N;
            r7d.A00 = null;
            r7d.A02 = null;
            r7d.A01 = null;
            AbstractC53611QSv.A00(handlerA00, c51781P2m2, r5z);
        }
    }
}
