package p000X;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;

/* renamed from: X.2Sd */
/* loaded from: classes2.dex */
public final class C2Sd extends AbstractC88894Cm {
    public C41681s6 A00;
    public C2SV A01;
    public final BitSet A02;
    public final String[] A03;

    public C2Sd(C41681s6 c41681s6, C2SV c2sv) {
        super(c2sv, c41681s6, 0, 0);
        this.A03 = new String[]{"section"};
        BitSet bitSet = new BitSet(1);
        this.A02 = bitSet;
        this.A01 = c2sv;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C2SV A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 1);
        C2SV c2sv = this.A01;
        C52052Sj c52052SjNewEventTrigger = c2sv.A0I;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A00, c2sv, -1505688212);
        }
        c2sv.A0I = c52052SjNewEventTrigger;
        C52052Sj c52052SjNewEventTrigger2 = c2sv.A0H;
        if (c52052SjNewEventTrigger2 == null) {
            c52052SjNewEventTrigger2 = C1GB.newEventTrigger(this.A00, c2sv, -238194236);
        }
        c2sv.A0H = c52052SjNewEventTrigger2;
        C52052Sj c52052SjNewEventTrigger3 = c2sv.A0G;
        if (c52052SjNewEventTrigger3 == null) {
            c52052SjNewEventTrigger3 = C1GB.newEventTrigger(this.A00, c2sv, -1017305181);
        }
        c2sv.A0G = c52052SjNewEventTrigger3;
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return c2sv;
    }

    public void A2P(C4FK c4fk) {
        this.A01.A09 = c4fk;
    }

    public void A2Q(C4CK c4ck) {
        if (c4ck != null) {
            C2SV c2sv = this.A01;
            List arrayList = c2sv.A0S;
            if (arrayList == Collections.EMPTY_LIST) {
                arrayList = new ArrayList();
                c2sv.A0S = arrayList;
            }
            arrayList.add(c4ck);
        }
    }

    public void A2R(AbstractC89334Eq abstractC89334Eq) {
        if (abstractC89334Eq != null) {
            C2SV c2sv = this.A01;
            List arrayList = c2sv.A0T;
            if (arrayList == Collections.EMPTY_LIST) {
                arrayList = new ArrayList();
                c2sv.A0T = arrayList;
            }
            arrayList.add(abstractC89334Eq);
        }
    }

    public void A2S(C1GB c1gb) {
        this.A01.A0B = c1gb == null ? null : c1gb.makeShallowCopy();
    }

    public void A2T(C1GB c1gb) {
        this.A01.A0C = c1gb == null ? null : c1gb.makeShallowCopy();
    }

    public void A2U(C1GB c1gb) {
        this.A01.A0D = c1gb == null ? null : c1gb.makeShallowCopy();
    }

    public void A2V(C89744Gn c89744Gn) {
        this.A01.A0F = c89744Gn;
    }

    public void A2W(AbstractC874845h abstractC874845h) {
        this.A01.A0L = abstractC874845h;
        this.A02.set(0);
    }

    public void A2X(C52082Sn c52082Sn) {
        this.A01.A0M = c52082Sn;
    }

    public void A2Y(InterfaceC44603KzN interfaceC44603KzN) {
        this.A01.A0N = interfaceC44603KzN;
    }

    public void A2Z(List list) {
        if (list != null) {
            C2SV c2sv = this.A01;
            if (c2sv.A0T.isEmpty()) {
                c2sv.A0T = list;
            } else {
                c2sv.A0T.addAll(list);
            }
        }
    }

    public void A2a(boolean z) {
        this.A01.A0X = z;
    }
}
