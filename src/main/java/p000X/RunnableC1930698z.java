package p000X;

import java.util.List;

/* renamed from: X.98z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC1930698z implements Runnable {
    public static final String __redex_internal_original_name = "CameraTransactionManager$2";
    public final /* synthetic */ C8FM A00;

    public RunnableC1930698z(C8FM c8fm) {
        this.A00 = c8fm;
    }

    @Override // java.lang.Runnable
    public void run() {
        C8FM c8fm = this.A00;
        List list = c8fm.A03;
        synchronized (list) {
            if (list.isEmpty()) {
                return;
            }
            C175048Fb c175048Fb = (C175048Fb) list.remove(0);
            if (c175048Fb != null) {
                C8FM.A01(c175048Fb, c8fm);
            }
        }
    }
}
