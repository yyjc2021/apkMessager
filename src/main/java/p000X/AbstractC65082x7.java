package p000X;

import java.util.Collections;
import java.util.List;

/* renamed from: X.2x7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC65082x7 {
    public static final C38661ln A00 = C38661ln.A00;

    public C38661ln A0A() {
        return ((C36r) this).A00;
    }

    public C57f A0B() {
        return null;
    }

    public AbstractC38111ku A0C() {
        AbstractC65042x3 abstractC65042x3 = ((C36r) this).A04;
        return abstractC65042x3 == null ? C38101kt.A05 : abstractC65042x3.A04();
    }

    public C57z A0D() {
        return ((C36r) this).A02;
    }

    public C38981mM A0E() {
        return ((C36r) this).A03;
    }

    public C38981mM A0F() {
        return null;
    }

    public C57W A0G() {
        AbstractC65042x3 abstractC65042x3 = ((C36r) this).A04;
        if (abstractC65042x3 instanceof C57W) {
            return (C57W) abstractC65042x3;
        }
        return null;
    }

    public C1084557k A0H() {
        AbstractC65042x3 abstractC65042x3 = ((C36r) this).A04;
        if (abstractC65042x3 instanceof C1084557k) {
            C1084557k c1084557k = (C1084557k) abstractC65042x3;
            if (c1084557k.A0F() == 0) {
                return c1084557k;
            }
        }
        return null;
    }

    public C1084557k A0I() {
        AbstractC65042x3 abstractC65042x3 = ((C36r) this).A04;
        if (abstractC65042x3 instanceof C1084557k) {
            C1084557k c1084557k = (C1084557k) abstractC65042x3;
            if (c1084557k.A0F() == 1) {
                return c1084557k;
            }
        }
        return null;
    }

    public C1085257t A0J() {
        AbstractC65042x3 abstractC65042x3 = ((C36r) this).A04;
        if (abstractC65042x3 instanceof C1085257t) {
            return (C1085257t) abstractC65042x3;
        }
        return null;
    }

    public C3LL A0K() {
        return null;
    }

    public Class A0L() {
        AbstractC65042x3 abstractC65042x3 = ((C36r) this).A04;
        return abstractC65042x3 == null ? Object.class : abstractC65042x3.A05();
    }

    public String A0M() {
        return ((C36r) this).A03._simpleName;
    }

    public List A0N() {
        List listA0r;
        C36r c36r = (C36r) this;
        AbstractC65042x3 abstractC65042x3 = c36r.A04;
        return (abstractC65042x3 == null || (listA0r = c36r.A01.A0r(abstractC65042x3)) == null) ? Collections.emptyList() : listA0r;
    }

    public boolean A0O() {
        return (A0J() == null && A0I() == null && A0G() == null) ? false : true;
    }

    public boolean A0P() {
        return ((C36r) this).A04 instanceof C1085257t;
    }

    public boolean A0Q() {
        return ((C36r) this).A04 instanceof C57W;
    }

    public boolean A0R() {
        return AnonymousClass001.A1S(A0I());
    }

    public boolean A0S() {
        return false;
    }

    public boolean A0T() {
        return false;
    }

    public Class[] A0U() {
        return null;
    }
}
