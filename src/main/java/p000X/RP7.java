package p000X;

import org.webrtc.Logging;

/* loaded from: classes10.dex */
public final class RP7 implements Runnable {
    public static final String __redex_internal_original_name = "SurfaceTextureHelper$3";
    public final /* synthetic */ QZ1 A00;

    public RP7(QZ1 qz1) {
        this.A00 = qz1;
    }

    @Override // java.lang.Runnable
    public void run() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Setting listener to ");
        QZ1 qz1 = this.A00;
        Logging.m493d("SurfaceTextureHelper", AnonymousClass001.A0b(qz1.A0A, sbA0k));
        qz1.A09 = qz1.A0A;
        qz1.A0A = null;
        if (qz1.A0C) {
            synchronized (InterfaceC56097Rvm.A00) {
                qz1.A04.updateTexImage();
            }
            qz1.A0C = false;
        }
    }
}
