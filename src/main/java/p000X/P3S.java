package p000X;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes10.dex */
public abstract class P3S extends QQJ {
    public Handler A00;
    public InterfaceC22084AfR A01;

    public static void A00(P3S p3s, Exception exc) {
        if (p3s.A01 != null) {
            Looper looperMyLooper = Looper.myLooper();
            Handler handler = p3s.A00;
            if (looperMyLooper != handler.getLooper()) {
                handler.post(new RQ0(p3s, exc));
                return;
            }
        }
        InterfaceC22084AfR interfaceC22084AfR = p3s.A01;
        if (interfaceC22084AfR != null) {
            interfaceC22084AfR.onFailure(exc);
        }
    }
}
