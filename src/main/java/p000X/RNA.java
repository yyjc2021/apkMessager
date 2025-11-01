package p000X;

import java.util.Iterator;

/* loaded from: classes10.dex */
public final class RNA implements Runnable {
    public static final String __redex_internal_original_name = "CameraLifecycleNotifier$4";
    public final /* synthetic */ QP5 A00;

    public RNA(QP5 qp5) {
        this.A00 = qp5;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator it = this.A00.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC55806Rq0) it.next()).CW2();
        }
    }
}
