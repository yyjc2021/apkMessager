package p000X;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.90k */
/* loaded from: classes5.dex */
public final class C90k extends C4IT {

    /* renamed from: $t */
    public final int f617$t;
    public final Object A00;

    public C90k(Object obj, int i) {
        this.f617$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4H8
    public void CJD() {
        switch (this.f617$t) {
            case 0:
                HashSet hashSetA0x = AnonymousClass001.A0x();
                C1919793a c1919793a = (C1919793a) this.A00;
                List listA09 = C8R2.A09(AbstractC186988qx.A00(c1919793a.A00.A00));
                Set set = c1919793a.A04;
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (!listA09.contains(next)) {
                        hashSetA0x.add(next);
                        it.remove();
                    }
                }
                set.addAll(listA09);
                synchronized (c1919793a) {
                    Iterator itA12 = AnonymousClass001.A12(c1919793a.A03);
                    while (itA12.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                        Set set2 = (Set) entryA13.getValue();
                        set2.removeAll(hashSetA0x);
                        if (set2.isEmpty()) {
                            itA12.remove();
                            C1919793a.A00(c1919793a, AnonymousClass001.A07(entryA13.getKey()));
                        }
                    }
                }
                return;
            case 1:
                C189598wT.A00((C189598wT) this.A00);
                return;
            case 2:
                AnonymousClass981.A00((AnonymousClass981) this.A00);
                return;
            case 3:
                Iterator itA0z = C18N.A0z(((C190238xc) this.A00).A0A);
                while (itA0z.hasNext()) {
                    ((AbstractC1929398j) itA0z.next()).A00();
                }
                return;
            default:
                AGZ agz = (AGZ) this.A00;
                agz.A05.updateParticipants(agz.A04.AdH());
                return;
        }
    }

    @Override // p000X.C4IT, p000X.C4H8
    public void CJE() {
        switch (this.f617$t) {
            case 1:
                C189598wT.A00((C189598wT) this.A00);
                break;
            case 2:
                AnonymousClass981.A00((AnonymousClass981) this.A00);
                break;
            case 4:
                AGZ agz = (AGZ) this.A00;
                agz.A05.updateParticipants(agz.A04.AdH());
                break;
        }
    }
}
