package p000X;

import java.util.Collections;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9fs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC200799fs {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00() {
        int i;
        C176208Kl c176208Kl;
        InterfaceC21880Abz interfaceC21880AbzA01;
        if (!(this instanceof C1916591g)) {
            C9RJ c9rj = (C9RJ) this;
            switch (c9rj.f693$t) {
                case 0:
                    C197389Rl.A05((C197389Rl) c9rj.A00, C18N.A0g());
                    break;
                case 1:
                    C8KY c8ky = (C8KY) c9rj.A00;
                    C8KY.A03(c8ky);
                    c8ky.A0d(null);
                    break;
            }
            return;
        }
        C1916591g c1916591g = (C1916591g) this;
        switch (c1916591g.f623$t) {
            case 0:
                C8GI c8gi = (C8GI) c1916591g.A00;
                boolean zA0P = C8GI.A09(c8gi).A0P();
                C8GI.A08(c8gi).A0A(zA0P ? C0RG.A0N : C0RG.A00);
                C8KV c8kvA06 = C8GI.A06(c8gi);
                c8kvA06.A0M = zA0P;
                C8JB c8jbA09 = C8GI.A09(c8gi);
                C8JC c8jc = c8jbA09.A02;
                if (c8jc == C8JC.A07 || c8jc == C8JC.A02) {
                    boolean z = ((C8GR) AbstractC165627oS.A0d(c8jbA09.A0K)).A02 == 2;
                    c8kvA06.A0Q = z;
                    c8kvA06.A00 = C8GI.A00(c8gi);
                    c8kvA06.A06 = C8GI.A03(c8gi);
                    c8kvA06.A0L = C8GI.A0H(c8gi);
                    interfaceC21880AbzA01 = new C8KW(c8kvA06);
                    c176208Kl = c8gi;
                    break;
                }
                break;
            case 1:
                C176168Kf c176168Kf = (C176168Kf) c1916591g.A00;
                C0M4 c0m4 = c176168Kf.A06.A00;
                if (AbstractC165607oQ.A0l(c0m4).A02 == C8JC.A08) {
                    c0m4.get();
                    i = 3;
                } else {
                    i = 0;
                }
                interfaceC21880AbzA01 = C176168Kf.A01(c176168Kf, null, Integer.valueOf(i));
                c176208Kl = c176168Kf;
                break;
            case 2:
                C8Kn c8Kn = (C8Kn) c1916591g.A00;
                if (AbstractC165627oS.A0h(c8Kn.A05).A02 == C8JC.A08) {
                    C0M4 c0m42 = c8Kn.A02.A00;
                    if (((InterfaceC22289Aj9) c0m42.get()).AXR() == 34) {
                        ((InterfaceC22289Aj9) c0m42.get()).AFp();
                    }
                }
                C8Kn.A00(c8Kn);
                return;
            case 3:
                C8Km.A02((C8Km) c1916591g.A00);
                return;
            case 4:
                C176208Kl c176208Kl2 = (C176208Kl) c1916591g.A00;
                C207039rv c207039rvA00 = C176208Kl.A00(c176208Kl2);
                C0M4 c0m43 = c176208Kl2.A02.A00;
                C8JC c8jc2 = AbstractC165607oQ.A0l(c0m43).A02;
                c207039rvA00.A00 = c8jc2;
                C2N6.A07(c8jc2, "effectMenu");
                if (!c207039rvA00.A01.contains("effectMenu")) {
                    HashSet hashSetA0y = C18N.A0y(c207039rvA00.A01);
                    c207039rvA00.A01 = hashSetA0y;
                    hashSetA0y.add("effectMenu");
                }
                C8JB c8jbA0l = AbstractC165607oQ.A0l(c0m43);
                Integer numValueOf = Integer.valueOf(c8jbA0l.A0A(c8jbA0l.A0C()));
                C21226ADh c21226ADh = new C21226ADh();
                c21226ADh.A01 = numValueOf;
                c21226ADh.A00 = c207039rvA00.A00;
                c21226ADh.A02 = Collections.unmodifiableSet(c207039rvA00.A01);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC21880AbzA01 = c21226ADh;
                c176208Kl = c176208Kl2;
                break;
            case 5:
                C176158Ke.A02((C176158Ke) c1916591g.A00);
                return;
            case 6:
                C176148Kd c176148Kd = (C176148Kd) c1916591g.A00;
                if (AbstractC165627oS.A0h(c176148Kd.A07).A0P()) {
                    AbstractC165627oS.A0d(c176148Kd.A02).DAQ(34);
                    return;
                }
                return;
            default:
                return;
        }
        c176208Kl.A0a(interfaceC21880AbzA01);
    }
}
