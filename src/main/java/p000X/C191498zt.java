package p000X;

import android.telephony.PhoneStateListener;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8zt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C191498zt extends PhoneStateListener {

    /* renamed from: $t */
    public final int f609$t;
    public final Object A00;

    @NeverInline
    public C191498zt(Object obj, int i) {
        this.f609$t = i;
        this.A00 = obj;
    }

    @Override // android.telephony.PhoneStateListener
    public void onCallStateChanged(int i, String str) {
        C176488Lz c176488LzA01;
        if (this.f609$t != 0) {
            if (i == 2) {
                C8BY c8by = (C8BY) this.A00;
                if (((C174218Bn) c8by.A0T.get()).A08) {
                    return;
                }
                c8by.A0e(1, "User engaged in PSTN call");
                return;
            }
            return;
        }
        C8C3 c8c3 = (C8C3) this.A00;
        c8c3.audioManagerQplLogger.Bin("on_call_state_changed", AbstractC10760Rg.A0V("state=", i));
        C174278Bu c174278Bu = ((AbstractC190368xq) c8c3).A05;
        if (c174278Bu != null && (c176488LzA01 = c174278Bu.A01()) != null) {
            c176488LzA01.A00(AbstractC10760Rg.A0V("on_call_state_changed: ", i));
        }
        boolean z = false;
        if (i != 0) {
            if (i == 1) {
                C8C1 c8c1 = c8c3.A07;
                C174298Bw c174298Bw = c8c1.A06;
                int i2 = c174298Bw.A00;
                z = i2 == 1 || i2 == 2 || (c174298Bw.A07.A04() && c8c1.A02);
            } else if (i != 2) {
                return;
            }
        } else if (!c8c3.A04) {
            return;
        } else {
            c8c3.AES(C8C9.A02);
        }
        c8c3.A04 = z;
    }
}
