package p000X;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;

/* renamed from: X.Ork */
/* loaded from: classes10.dex */
public final class HandlerC51364Ork extends Handler implements InterfaceC55779RpF {
    public int A00;
    public C54054QnB A01;
    public QPP A02;
    public boolean A03;

    @Override // p000X.InterfaceC55779RpF
    public void ARe(Object obj, C52823Pu2 c52823Pu2) {
        C53682QWp c53682QWpA00 = C53682QWp.A00(obj, c52823Pu2);
        synchronized (this) {
            this.A02.A01(c53682QWpA00);
            if (!this.A03) {
                this.A03 = true;
                if (!sendMessage(obtainMessage())) {
                    throw new C55172Rbl("Could not send handler message");
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0034, code lost:
    
        if (sendMessage(obtainMessage()) == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0036, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0041, code lost:
    
        throw new p000X.C55172Rbl("Could not send handler message");
     */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0028 A[EDGE_INSN: B:66:0x0028->B:49:0x0028 BREAK  A[LOOP:0: B:39:0x0005->B:68:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[LOOP:0: B:39:0x0005->B:68:?, LOOP_END, SYNTHETIC] */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void handleMessage(Message message) {
        boolean z = false;
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            while (true) {
                QPP qpp = this.A02;
                C53682QWp c53682QWpA00 = qpp.A00();
                if (c53682QWpA00 == null) {
                    synchronized (this) {
                        try {
                            c53682QWpA00 = qpp.A00();
                            if (c53682QWpA00 == null) {
                                break;
                            }
                            this.A01.A08(c53682QWpA00);
                            if (SystemClock.uptimeMillis() - jUptimeMillis < this.A00) {
                                break;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else {
                    this.A01.A08(c53682QWpA00);
                    if (SystemClock.uptimeMillis() - jUptimeMillis < this.A00) {
                    }
                }
            }
        } finally {
            this.A03 = false;
        }
    }
}
