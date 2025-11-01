package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QTn {
    public static void A00(Integer num, InterfaceC56213RyH interfaceC56213RyH) {
        C53419QGk c53419QGk;
        C24750yX.A0G(num, 1);
        C55406RhM c55406RhM = new C55406RhM(QDV.A02, 2);
        c55406RhM.A00 = num;
        RZM rzmA00 = RZM.A00(c55406RhM);
        RZL rzl = new RZL();
        rzl.A01 = rzmA00;
        rzl.A02 = true;
        C09H c09hA1O = AbstractC16950jO.A1O();
        AbstractC53296QAx.A00(c09hA1O, rzmA00);
        C09H c09hA1P = AbstractC16950jO.A1P(c09hA1O);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator<E> it = c09hA1P.iterator();
        while (it.hasNext()) {
            AbstractC52806Pti abstractC52806PtiAoh = ((InterfaceC55896Rrx) it.next()).Aoh();
            if ((abstractC52806PtiAoh instanceof C55393Rh9) && (c53419QGk = ((C55393Rh9) abstractC52806PtiAoh).A04) != null) {
                arrayListA0t.add(c53419QGk);
            }
        }
        Set setA0x = AbstractC12100Xa.A0x(arrayListA0t);
        rzl.A00 = setA0x;
        if (setA0x.isEmpty()) {
            throw AnonymousClass001.A0L("Signed format must contain at least one field with a sign");
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC56213RyH.A5z(rzl);
    }

    public static void A01(Integer num, InterfaceC56213RyH interfaceC56213RyH) {
        C24750yX.A0G(num, 1);
        C55404RhK c55404RhK = new C55404RhK(QDV.A00, 2);
        c55404RhK.A00 = num;
        interfaceC56213RyH.A5z(RZM.A00(c55404RhK));
    }
}
