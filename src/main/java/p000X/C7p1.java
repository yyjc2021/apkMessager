package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.7p1, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C7p1 implements InterfaceC44631Kzp {
    public final List A00;

    public C7p1(InterfaceC44631Kzp... interfaceC44631KzpArr) {
        this.A00 = AbstractC061004r.A0C(interfaceC44631KzpArr);
    }

    @Override // p000X.InterfaceC44631Kzp
    public boolean BZY(InterfaceC21908AcS interfaceC21908AcS, int i) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        List list = this.A00;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!((InterfaceC44631Kzp) it.next()).BZY(interfaceC21908AcS, i)) {
                    return false;
                }
            }
        }
        return true;
    }
}
