package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class RZH implements InterfaceC55845Rqs {
    public List A00;

    public static C55394RhA A00(InterfaceC56215RyJ interfaceC56215RyJ) {
        List list = interfaceC56215RyJ.AXb().A00;
        C24750yX.A0G(list, 1);
        return new C55394RhA(list);
    }

    @Override // p000X.InterfaceC55845Rqs
    public Rl4 AVZ() {
        Object objA0Y;
        List list = this.A00;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(((InterfaceC55845Rqs) it.next()).AVZ());
        }
        if (arrayListA1R.size() == 1) {
            objA0Y = AbstractC12100Xa.A0Y(arrayListA1R);
        } else {
            RZR rzr = new RZR();
            rzr.A00 = arrayListA1R;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            objA0Y = rzr;
        }
        return (Rl4) objA0Y;
    }

    @Override // p000X.InterfaceC55845Rqs
    public QNR Cga() {
        List list = this.A00;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(((InterfaceC55845Rqs) it.next()).Cga());
        }
        return AbstractC53812Qbm.A00(arrayListA1R);
    }

    public boolean equals(Object obj) {
        return (obj instanceof RZH) && C24750yX.areEqual(this.A00, ((RZH) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return AbstractC93764aE.A0b("ConcatenatedFormatStructure(", C18O.A0j(", ", this.A00, null));
    }
}
