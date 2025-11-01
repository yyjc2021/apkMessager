package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* renamed from: X.QiT, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53911QiT {
    public static C53911QiT A08;
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public final C8F9 A07 = AbstractC50863Ofy.A0U();
    public Handler A06 = new Handler(Looper.getMainLooper(), new C54132Qpv(this));

    public static synchronized C53911QiT A00() {
        C53911QiT c53911QiT;
        c53911QiT = A08;
        if (c53911QiT == null) {
            c53911QiT = new C53911QiT();
            A08 = c53911QiT;
        }
        return c53911QiT;
    }

    public static void A01(C53911QiT c53911QiT, int i, long j) {
        if (c53911QiT.A07.A00.isEmpty()) {
            return;
        }
        Handler handler = c53911QiT.A06;
        Message messageObtain = Message.obtain(handler, i);
        messageObtain.arg1 = (int) AbstractC50863Ofy.A0I(j);
        handler.sendMessage(messageObtain);
    }

    public void A02() {
        long j = this.A02;
        if (j == 0) {
            this.A02 = SystemClock.elapsedRealtime();
            A01(this, 5, this.A00);
        } else {
            A01(this, 3, j);
            this.A02 = SystemClock.elapsedRealtime();
        }
    }

    public void A03() {
        long j = this.A01;
        if (j == 0) {
            this.A01 = SystemClock.elapsedRealtime();
            A01(this, 4, this.A00);
        } else {
            A01(this, 2, j);
            this.A01 = SystemClock.elapsedRealtime();
        }
    }
}
