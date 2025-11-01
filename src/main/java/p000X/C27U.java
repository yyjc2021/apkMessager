package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.StringLocaleUtil;

/* renamed from: X.27U */
/* loaded from: classes2.dex */
public final class C27U {
    public long A02;
    public final C0M4 A05 = new C271818c(16837);
    public final C0M4 A06 = new C271818c(16836);
    public final C0M4 A07 = new C271818c(65750);
    public C0C8 A03 = C0C8.DISCONNECTED;
    public long A00 = -1;
    public long A01 = -1;
    public boolean A04 = false;

    public synchronized long A00() {
        return this.A00;
    }

    public synchronized C0C8 A01() {
        return this.A03;
    }

    public void A02(C2j2 c2j2) {
        Integer num;
        ((C0Js) this.A07.get()).now();
        ((AbstractC63572uI) this.A06.get()).A00(new C58202jA(c2j2.toString()));
        synchronized (this) {
            long j = c2j2.A02;
            if (j >= this.A02) {
                this.A02 = j;
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                C0C8 c0c8 = c2j2.A03;
                long j2 = c2j2.A00;
                long j3 = c2j2.A01;
                if (c0c8 == C0C8.CONNECT_SENT) {
                    this.A04 = true;
                    c0c8 = C0C8.CONNECTED;
                } else {
                    this.A04 = false;
                }
                C0C8 c0c82 = this.A03;
                this.A03 = c0c8;
                this.A00 = j2;
                this.A01 = j3;
                if (c0c8 != c0c82) {
                    int iOrdinal = c0c8.ordinal();
                    if (iOrdinal == 0) {
                        num = C0RG.A00;
                    } else if (iOrdinal == 2) {
                        num = C0RG.A01;
                    } else {
                        if (iOrdinal != 3) {
                            throw AnonymousClass001.A0P(StringLocaleUtil.A00("Received a state I did not expect %s", c0c8));
                        }
                        num = C0RG.A0C;
                    }
                    C58212jB c58212jB = (C58212jB) this.A05.get();
                    Intent intent = new Intent("com.facebook.push.mqtt.ACTION_CHANNEL_STATE_CHANGED");
                    intent.putExtra("event", AbstractC58222jC.A00(num));
                    c58212jB.A01.Cur(intent);
                }
            }
        }
    }

    public synchronized boolean A03() {
        return this.A03 == C0C8.CONNECTED;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean A04() {
        boolean z;
        if (!A03()) {
            z = this.A03 == C0C8.CONNECTING;
        }
        return z;
    }
}
