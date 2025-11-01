package p000X;

import android.content.Context;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.6pb */
/* loaded from: classes4.dex */
public final class C144916pb {
    public Context A00;
    public InterfaceC880948m A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final C273418w A05;
    public final Map A06;
    public final C4D0 A07;
    public final C0WF A08;
    public final Set A09;
    public final C0WC A0A;

    public C144916pb() {
        C0VW c0vwA00 = AbstractC07270Ab.A00(null);
        this.A0A = c0vwA00;
        this.A08 = c0vwA00;
        this.A05 = C273318u.A00(68270);
        this.A06 = new LinkedHashMap();
        this.A09 = new LinkedHashSet();
        this.A07 = AbstractC43061un.A01(AbstractC43031uk.A02(C0RG.A00));
        this.A02 = true;
        this.A04 = true;
    }

    private final void A00(BRE bre) {
        if (this.A04) {
            this.A06.put(bre.A02, bre);
            return;
        }
        Context context = this.A00;
        if (context == null || !((C105194wj) C273418w.A0D(this.A05)).A00(context)) {
            this.A06.put(bre.A02, bre);
        } else {
            this.A0A.D60(bre);
            this.A09.add(bre.A02);
            this.A03 = true;
        }
        InterfaceC880948m interfaceC880948m = this.A01;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        this.A01 = AbstractC42681u7.A02(null, null, new C22411AlB(this, null, 43), this.A07, 3);
    }

    public static final void A01(C144916pb c144916pb) {
        Map map = c144916pb.A06;
        Object next = null;
        if (map.isEmpty()) {
            return;
        }
        Iterator itA0u = C18O.A0u(map);
        if (itA0u.hasNext()) {
            next = itA0u.next();
            if (itA0u.hasNext()) {
                int i = ((BRE) next).A00;
                do {
                    Object next2 = itA0u.next();
                    int i2 = ((BRE) next2).A00;
                    if (i < i2) {
                        next = next2;
                        i = i2;
                    }
                } while (itA0u.hasNext());
            }
        }
        BRE bre = (BRE) next;
        if (bre != null) {
            map.remove(bre.A02);
            c144916pb.A00(bre);
        }
    }

    public static final void A02(C144916pb c144916pb) {
        c144916pb.A0A.D60(null);
        InterfaceC880948m interfaceC880948m = c144916pb.A01;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        c144916pb.A06.clear();
        c144916pb.A09.clear();
        c144916pb.A03 = false;
        c144916pb.A02 = false;
        c144916pb.A00 = null;
    }

    public final void A03() {
        C0WC c0wc = this.A0A;
        BRE bre = (BRE) c0wc.getValue();
        if (bre != null) {
            bre.A05.invoke();
        }
        c0wc.D60(null);
        this.A03 = false;
        InterfaceC880948m interfaceC880948m = this.A01;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        this.A01 = AbstractC42681u7.A02(null, null, new C22411AlB(this, null, 41), this.A07, 3);
    }

    public final void A04(BRE bre) {
        String str = bre.A02;
        C0WC c0wc = this.A0A;
        BRE bre2 = (BRE) c0wc.getValue();
        if (C24750yX.areEqual(str, bre2 != null ? bre2.A02 : null)) {
            c0wc.D60(bre);
            return;
        }
        if (this.A09.contains(str)) {
            return;
        }
        if ((c0wc.getValue() != null || this.A02) && (this.A02 || this.A03)) {
            this.A06.put(str, bre);
        } else {
            A00(bre);
        }
    }

    public final void A05(String str, boolean z) {
        C24750yX.A0G(str, 0);
        BRE bre = (BRE) this.A0A.getValue();
        if (!str.equals(bre != null ? bre.A02 : null)) {
            this.A06.remove(str);
            return;
        }
        A03();
        if (z) {
            return;
        }
        this.A09.remove(str);
    }

    public final void A06(boolean z) {
        BRE bre;
        boolean z2 = this.A04;
        this.A04 = z;
        if (!z) {
            if (!z2 || this.A02) {
                return;
            }
            A01(this);
            return;
        }
        if (z2 || (bre = (BRE) this.A0A.getValue()) == null) {
            return;
        }
        String str = bre.A02;
        A05(str, false);
        this.A06.put(str, bre);
    }
}
