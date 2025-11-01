package p000X;

import java.util.HashMap;

/* renamed from: X.Tez, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58919Tez implements OWG {
    public String A00;
    public final boolean A01;
    public final /* synthetic */ C110815Ho A02;

    public C58919Tez(C110815Ho c110815Ho, String str, boolean z) {
        this.A02 = c110815Ho;
        this.A01 = z;
        this.A00 = str;
    }

    @Override // p000X.OWG
    public void C4e(Throwable th, int i) {
        C110815Ho c110815Ho = this.A02;
        int i2 = C110815Ho.A0A;
        synchronized (c110815Ho.A08) {
            C110835Hq c110835Hq = c110815Ho.A01;
            if (c110835Hq.A01 != this) {
                c110815Ho.A03.A01("onFailure_HeadwindProgram", this.A00);
            } else {
                c110835Hq.A01 = null;
                c110815Ho.A03.A04(this.A00, String.valueOf(i), th, true, true);
            }
        }
    }

    @Override // p000X.OWG
    public void CYA(String str, int i) {
        C110815Ho c110815Ho = this.A02;
        int i2 = C110815Ho.A0A;
        synchronized (c110815Ho.A08) {
            C110835Hq c110835Hq = c110815Ho.A01;
            if (c110835Hq.A01 != this) {
                c110815Ho.A03.A01("onSuccess_HeadwindProgram", this.A00);
                return;
            }
            c110835Hq.A01 = null;
            C110775Hk c110775Hk = c110815Ho.A03;
            String str2 = this.A00;
            boolean z = this.A01;
            c110775Hk.A00.A01(C0RG.A07, str2, null);
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("ping_type", "headwind");
            mapA0w.put("immediate", String.valueOf(z));
            c110775Hk.A01.A05("msisdn_fetch_success", mapA0w);
            c110815Ho.A02.A03(c110815Ho.A00.now(), true);
            C110815Ho.A02(c110815Ho);
            if (z) {
                int i3 = C110815Ho.A0A + 1;
                C110815Ho.A0A = i3;
                if (i3 < 4) {
                    c110815Ho.A06(AbstractC10760Rg.A0V("headwind_immediate_", i3));
                }
            }
        }
    }
}
