package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1VI */
/* loaded from: classes2.dex */
public final class C1VI {
    public final List A01 = new ArrayList();
    public final C273418w A00 = C273518x.A00(67769);

    public final void A00(C4A3 c4a3) {
        C24750yX.A0G(c4a3, 0);
        List list = this.A01;
        synchronized (list) {
            list.add(c4a3);
        }
    }

    public final void A01(C4A3 c4a3) {
        C24750yX.A0G(c4a3, 0);
        List list = this.A01;
        synchronized (list) {
            list.remove(c4a3);
        }
    }

    public final void A02(String str, long j, short s) {
        List list = this.A01;
        synchronized (list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C63112tL c63112tL = (C63112tL) ((C4A3) it.next());
                switch (c63112tL.f219$t) {
                    case 0:
                        c63112tL.A01("cold_start_tti", "cold_start_tti_state", str, j, s);
                        break;
                    case 1:
                        c63112tL.A03("cold_start_tti", "cold_start_tti_state", str, j, s);
                        break;
                    case 2:
                        c63112tL.A02("cold_start_tti", "cold_start_tti_state", str, j, s);
                        break;
                    default:
                        c63112tL.A04("cold_start_tti", "cold_start_tti_state", str, j, s);
                        break;
                }
            }
        }
        C1Oq c1Oq = (C1Oq) this.A00.A00.get();
        C1VX c1vx = new C1VX();
        Integer num = C0RG.A00;
        C24750yX.A0G(num, 0);
        c1vx.A00 = num;
        c1vx.A04(C0RG.A01);
        c1vx.A02 = Short.valueOf(s);
        c1vx.A04 = str;
        c1Oq.A0A(c1vx.A02());
    }

    public final void A03(String str, long j, short s) {
        List list = this.A01;
        synchronized (list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C63112tL c63112tL = (C63112tL) ((C4A3) it.next());
                switch (c63112tL.f219$t) {
                    case 0:
                        c63112tL.A01("lukewarm_start_tti", "lukewarm_start_tti_state", str, j, s);
                        break;
                    case 1:
                        c63112tL.A03("lukewarm_start_tti", "lukewarm_start_tti_state", str, j, s);
                        break;
                    case 2:
                        c63112tL.A02("lukewarm_start_tti", "lukewarm_start_tti_state", str, j, s);
                        break;
                    default:
                        c63112tL.A04("lukewarm_start_tti", "lukewarm_start_tti_state", str, j, s);
                        break;
                }
            }
        }
        C1Oq c1Oq = (C1Oq) this.A00.A00.get();
        C1VX c1vx = new C1VX();
        Integer num = C0RG.A01;
        C24750yX.A0G(num, 0);
        c1vx.A00 = num;
        c1vx.A01 = num;
        c1vx.A02 = Short.valueOf(s);
        c1vx.A04 = str;
        c1Oq.A0A(c1vx.A02());
    }

    public final void A04(String str, long j, short s) {
        List list = this.A01;
        synchronized (list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C63112tL c63112tL = (C63112tL) ((C4A3) it.next());
                switch (c63112tL.f219$t) {
                    case 0:
                        c63112tL.A01("warm_start_tti", "warm_start_tti_state", str, j, s);
                        break;
                    case 1:
                        c63112tL.A03("warm_start_tti", "warm_start_tti_state", str, j, s);
                        break;
                    case 2:
                        c63112tL.A02("warm_start_tti", "warm_start_tti_state", str, j, s);
                        break;
                    default:
                        c63112tL.A04("warm_start_tti", "warm_start_tti_state", str, j, s);
                        break;
                }
            }
        }
        C1Oq c1Oq = (C1Oq) C273418w.A0D(this.A00);
        C1VX c1vx = new C1VX();
        Integer num = C0RG.A0C;
        C24750yX.A0G(num, 0);
        c1vx.A00 = num;
        C1VX.A01(c1vx, C0RG.A01, s);
        c1vx.A04 = str;
        c1Oq.A0A(c1vx.A02());
    }
}
