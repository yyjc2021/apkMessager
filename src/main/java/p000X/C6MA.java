package p000X;

import android.os.SystemClock;
import androidx.media3.common.util.Util;

/* renamed from: X.6MA, reason: invalid class name */
/* loaded from: classes4.dex */
public class C6MA implements InterfaceC164067lW {
    public C6K1 A00 = C6K1.A03;
    public long A01;
    public long A02;
    public boolean A03;
    public final InterfaceC111315Jt A04;

    public C6MA(InterfaceC111315Jt interfaceC111315Jt) {
        this.A04 = interfaceC111315Jt;
    }

    public void A00() {
        if (this.A03) {
            return;
        }
        this.A01 = SystemClock.elapsedRealtime();
        this.A03 = true;
    }

    public void A01() {
        if (this.A03) {
            A02(B6f());
            this.A03 = false;
        }
    }

    public void A02(long j) {
        this.A02 = j;
        if (this.A03) {
            this.A01 = SystemClock.elapsedRealtime();
        }
    }

    @Override // p000X.InterfaceC164067lW
    public C6K1 B61() {
        return this.A00;
    }

    @Override // p000X.InterfaceC164067lW
    public long B6f() {
        long j = this.A02;
        if (!this.A03) {
            return j;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.A01;
        return j + (this.A00.A01 == 1.0f ? Util.A0B(jElapsedRealtime) : jElapsedRealtime * r4.A02);
    }

    @Override // p000X.InterfaceC164067lW
    public void D2u(C6K1 c6k1) {
        if (this.A03) {
            A02(B6f());
        }
        this.A00 = c6k1;
    }
}
