package p000X;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import com.facebook.fury.context.ReqContext;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.5rV */
/* loaded from: classes4.dex */
public final class C123435rV {
    public static C123435rV A02 = new C123435rV();
    public Choreographer A00;
    public final Handler A01;

    public C123435rV() {
        if (C2IO.A03()) {
            this.A00 = Choreographer.getInstance();
            return;
        }
        Handler handler = new Handler(Looper.getMainLooper());
        this.A01 = handler;
        handler.post(new Runnable() { // from class: X.2wI
            public static final String __redex_internal_original_name = "ChoreographerCompatImpl$1";

            @Override // java.lang.Runnable
            public void run() {
                C123435rV c123435rV = this.A00;
                C123435rV c123435rV2 = C123435rV.A02;
                c123435rV.A00 = Choreographer.getInstance();
            }
        });
    }

    public static C123435rV A00() {
        return A02;
    }

    public void A01(C48Z c48z) {
        ReqContext reqContextA04;
        AtomicReference atomicReference = c48z.A02;
        C29651Kg c29651Kg = AbstractC29661Kh.A00;
        if (c29651Kg == null) {
            reqContextA04 = null;
        } else {
            reqContextA04 = C03H.A04("ChoreographerCompat_postFrameCallback", ((C45q) c29651Kg).A00);
            reqContextA04.close();
        }
        atomicReference.set(reqContextA04);
        Choreographer choreographer = this.A00;
        if (choreographer != null) {
            Choreographer.FrameCallback choreographerFrameCallbackC56260RzC = c48z.A00;
            if (choreographerFrameCallbackC56260RzC == null) {
                choreographerFrameCallbackC56260RzC = new ChoreographerFrameCallbackC56260RzC(c48z, 1);
                c48z.A00 = choreographerFrameCallbackC56260RzC;
            }
            choreographer.postFrameCallback(choreographerFrameCallbackC56260RzC);
            return;
        }
        Handler handler = this.A01;
        Runnable s0o = c48z.A01;
        if (s0o == null) {
            s0o = new S0O(c48z);
            c48z.A01 = s0o;
        }
        handler.postDelayed(s0o, 0L);
    }

    public void A02(C48Z c48z, long j) {
        ReqContext reqContextA04;
        AtomicReference atomicReference = c48z.A02;
        C29651Kg c29651Kg = AbstractC29661Kh.A00;
        if (c29651Kg == null) {
            reqContextA04 = null;
        } else {
            reqContextA04 = C03H.A04("ChoreographerCompat_postFrameCallbackDelayed", ((C45q) c29651Kg).A00);
            reqContextA04.close();
        }
        atomicReference.set(reqContextA04);
        Choreographer choreographer = this.A00;
        if (choreographer != null) {
            Choreographer.FrameCallback choreographerFrameCallbackC56260RzC = c48z.A00;
            if (choreographerFrameCallbackC56260RzC == null) {
                choreographerFrameCallbackC56260RzC = new ChoreographerFrameCallbackC56260RzC(c48z, 1);
                c48z.A00 = choreographerFrameCallbackC56260RzC;
            }
            choreographer.postFrameCallbackDelayed(choreographerFrameCallbackC56260RzC, j);
            return;
        }
        Handler handler = this.A01;
        Runnable s0o = c48z.A01;
        if (s0o == null) {
            s0o = new S0O(c48z);
            c48z.A01 = s0o;
        }
        handler.postDelayed(s0o, j + 17);
    }
}
