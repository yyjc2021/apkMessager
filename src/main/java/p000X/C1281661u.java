package p000X;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.61u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1281661u {
    public Set A00;
    public final AnonymousClass796 A01;
    public final C4CM A02;

    public C1281661u(AnonymousClass796 anonymousClass796, C4CM c4cm) {
        this.A01 = anonymousClass796;
        this.A02 = c4cm;
    }

    public static void A00(C1281561t c1281561t, C1281661u c1281661u) {
        C1279160u.A00();
        try {
            Set linkedHashSet = c1281661u.A00;
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet();
                c1281661u.A00 = linkedHashSet;
            }
            linkedHashSet.add(c1281561t);
            if (c1281661u.A00.size() == 1) {
                AnonymousClass796 anonymousClass796 = c1281661u.A01;
                if (anonymousClass796 instanceof C1281461s) {
                    C1281461s c1281461s = (C1281461s) anonymousClass796;
                    c1281461s.A00.A6p(c1281461s);
                } else if (anonymousClass796 instanceof C139966gp) {
                    C139966gp c139966gp = (C139966gp) anonymousClass796;
                    c139966gp.A0A(c139966gp.A00.get());
                }
            }
        } finally {
            C1279160u.A00();
        }
    }

    public static void A01(C1281561t c1281561t, C1281661u c1281661u) {
        C1279160u.A00();
        try {
            Set set = c1281661u.A00;
            if (set != null && !set.isEmpty()) {
                c1281661u.A00.remove(c1281561t);
                if (c1281661u.A00.isEmpty()) {
                    c1281661u.A01.A0C();
                }
            }
        } finally {
            C1279160u.A00();
        }
    }

    public static void A02(C1281661u c1281661u, Object obj) {
        C1279160u.A00();
        try {
            Set set = c1281661u.A00;
            if (set != null && !set.isEmpty()) {
                Iterator it = c1281661u.A00.iterator();
                while (it.hasNext()) {
                    ((C1281561t) it.next()).A00.A08(obj);
                }
            }
        } finally {
            C1279160u.A00();
        }
    }

    public void A03(final int i) {
        if (i != 0 && i != 1 && i != 3 && i != 4) {
            throw AbstractC10760Rg.A05("FetchType ", " is not supported in Emitter", i);
        }
        String strA0V = AbstractC10760Rg.A0V("Emitter_delegateFetch_", i);
        C1279160u.A00();
        try {
            C4CM c4cm = this.A02;
            if (c4cm.BZf()) {
                this.A01.A0D(i);
            } else {
                c4cm.Chr(new Runnable() { // from class: X.6CL
                    public static final String __redex_internal_original_name = "Emitter$4";

                    @Override // java.lang.Runnable
                    public void run() {
                        this.A01.A01.A0D(i);
                    }
                }, strA0V);
            }
        } finally {
            C1279160u.A00();
        }
    }
}
