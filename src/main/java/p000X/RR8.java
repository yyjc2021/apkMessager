package p000X;

import java.util.Iterator;

/* loaded from: classes10.dex */
public final class RR8 implements Runnable {
    public static final String __redex_internal_original_name = "CameraLifecycleNotifier$6";
    public final /* synthetic */ C55177Rbq A00;
    public final /* synthetic */ QP5 A01;

    public RR8(C55177Rbq c55177Rbq, QP5 qp5) {
        this.A01 = qp5;
        this.A00 = c55177Rbq;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator it = this.A01.A00.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }
}
