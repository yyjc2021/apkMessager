package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class K5D implements U83 {
    public long A00;
    public long A01;
    public FbUserSession A02;
    public C40379JBw A03;
    public C36474HUq A04;
    public C58443TFz A05;
    public InterfaceC90164Io A06;
    public boolean A07;

    @Override // p000X.U83
    public void C6y(int i) throws InterruptedException {
        int iMax = Math.max(1, i);
        C36474HUq c36474HUq = this.A04;
        C36474HUq.A00(c36474HUq);
        int i2 = c36474HUq.A02;
        long jMin = this.A01 + ((Math.min(Math.max(Math.round(iMax / i2) - 1, 0), 100) + 1) * i2);
        this.A01 = jMin;
        long j = this.A00;
        if (j <= 0 || jMin <= 0) {
            return;
        }
        try {
            Thread.sleep(j * i2);
        } catch (InterruptedException unused) {
        }
        this.A01 = 0L;
    }
}
