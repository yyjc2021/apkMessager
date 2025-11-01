package p000X;

import com.facebook.inject.FbInjector;
import java.util.List;

/* renamed from: X.5Hj */
/* loaded from: classes4.dex */
public final class C110765Hj {
    public final C110815Ho A00;
    public final C110785Hl A01;
    public final C110755Hi A02;

    public C110765Hj(InterfaceC17960lN interfaceC17960lN, C110755Hi c110755Hi, C5Hb c5Hb, C110725Hf c110725Hf, C110715He c110715He, C110705Hd c110705Hd, C110745Hh c110745Hh, C5Hc c5Hc) {
        C110775Hk c110775Hk = new C110775Hk(c110725Hf, c110715He);
        C110785Hl c110785Hl = new C110785Hl(interfaceC17960lN, c110775Hk, c5Hb, c5Hc);
        this.A01 = c110785Hl;
        this.A00 = new C110815Ho(interfaceC17960lN, c110785Hl, c110775Hk, c5Hb, c110705Hd, c110745Hh);
        this.A02 = c110755Hi;
        if (c110755Hi.A03.getAndSet(true)) {
            return;
        }
        C110705Hd c110705Hd2 = c110755Hi.A02;
        C110845Hr c110845Hr = new C110845Hr(c110755Hi.A00, c110755Hi.A01);
        synchronized (c110705Hd2) {
            C1079755c c1079755c = (C1079755c) c110705Hd2.A09.get();
            synchronized (c1079755c) {
                c1079755c.A00 = c110845Hr;
            }
        }
    }

    public static C110795Hm A00(C0M4 c0m4) {
        return ((C110765Hj) c0m4.get()).A01.A01;
    }

    public int A01() {
        int i;
        C110795Hm c110795Hm = this.A01.A01;
        synchronized (c110795Hm) {
            i = c110795Hm.A00;
        }
        return i;
    }

    public C118455hk A02(String str) {
        C118455hk c118455hkA00;
        C110785Hl c110785Hl = this.A01;
        C110795Hm c110795Hm = c110785Hl.A01;
        synchronized (c110795Hm) {
            String str2 = c110795Hm.A09;
            List list = c110795Hm.A0D;
            if (str2 != null) {
                C5Hc c5Hc = c110785Hl.A04;
                c118455hkA00 = AbstractC93754aD.A0P(c5Hc.A01, AbstractC93754aD.A0N(FbInjector.A00())).A00(str2, str, list);
            } else {
                c118455hkA00 = C110785Hl.A00(c110785Hl, c110795Hm.A0C);
            }
        }
        C110785Hl.A01(c118455hkA00, c110785Hl, "account_access", str);
        return c118455hkA00;
    }

    public String A03() {
        String str;
        C110795Hm c110795Hm = this.A01.A01;
        synchronized (c110795Hm) {
            str = c110795Hm.A0A;
        }
        return str;
    }
}
