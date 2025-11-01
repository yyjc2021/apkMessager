package p000X;

import android.opengl.GLES20;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.8DE, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8DE {
    public C9xR A00;
    public InterfaceC55637Rm0 A01;
    public C8DS A03;
    public QZg A02 = null;
    public final C8DF A04 = new C8DF();
    public final AtomicBoolean A05 = new AtomicBoolean(false);

    /* JADX WARN: Removed duplicated region for block: B:6:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(C8DG c8dg, C8DE c8de, C8DW c8dw, QZg qZg, C8DF c8df) {
        boolean z;
        AtomicBoolean atomicBoolean = c8de.A05;
        if (c8dg.A07) {
            z = ((C8DL) c8dg.A04).Crn();
        }
        atomicBoolean.set(z);
        QPw qPwA00 = c8df.A00();
        GLES20.glBindTexture(qPwA00.A01, qPwA00.A00);
        GLES20.glBindFramebuffer(36160, qZg.A00);
        boolean zC24 = false;
        GLES20.glViewport(0, 0, qZg.A02, qZg.A01);
        long jA07 = AbstractC93734aB.A07(c8de.A01.AMT());
        C8DS c8ds = c8de.A03;
        if (c8dg.A03) {
            InterfaceC22245AiP interfaceC22245AiP = c8dg.A04;
            if (interfaceC22245AiP instanceof InterfaceC22340Ak1) {
                ((InterfaceC22340Ak1) interfaceC22245AiP).CyS(c8ds);
            }
            if (interfaceC22245AiP instanceof InterfaceC22029AeR) {
                ((InterfaceC22029AeR) interfaceC22245AiP).CwI(c8dw);
            }
            zC24 = interfaceC22245AiP.C24(c8df, jA07);
        }
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glBindTexture(3553, 0);
        atomicBoolean.set(false);
        return zC24;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(C8DG c8dg, C8DW c8dw, String str) {
        boolean z;
        QZg qZg;
        AnonymousClass066.A00(this.A00);
        C9xR c9xR = this.A00;
        synchronized (c9xR) {
            if (c9xR.A02 > 0) {
                z = c9xR.A00 > 0;
            }
            AnonymousClass066.A07(z, "Frame buffer provider not initialized");
            AnonymousClass066.A07(c9xR.A01 < 4, "Using more than the expected # of framebuffers");
            List list = c9xR.A03;
            if (list.isEmpty()) {
                GLES20.glDisable(2929);
                qZg = new QZg(c9xR.A02, c9xR.A00);
                qZg.A00();
            } else {
                qZg = (QZg) list.remove(0);
            }
            c9xR.A01++;
        }
        try {
            C8DF c8df = this.A04;
            if (A00(c8dg, this, c8dw, qZg, c8df)) {
                QZg qZg2 = this.A02;
                if (qZg2 != null) {
                    this.A00.A01(qZg2);
                }
                this.A02 = qZg;
                try {
                    QPw qPw = qZg.A03;
                    long j = c8df.A00;
                    C24750yX.A0G(qPw, 0);
                    c8df.A02(qPw, null, null, null, null, j);
                } catch (Throwable th) {
                    throw th;
                }
            } else if (qZg != null) {
                this.A00.A01(qZg);
            }
            AbstractC56314S0i.A02(str, new Object[0]);
        } finally {
        }
    }
}
