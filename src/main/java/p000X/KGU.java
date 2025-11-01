package p000X;

import java.util.Iterator;
import java.util.List;
import java.util.NavigableSet;

/* loaded from: classes8.dex */
public final class KGU implements InterfaceC76243eo {
    public final /* synthetic */ C41994JtP A00;

    public KGU(C41994JtP c41994JtP) {
        this.A00 = c41994JtP;
    }

    public static final boolean A00(C8MC c8mc) {
        C1q6 c1q6A00 = c8mc.A03.A00();
        return c1q6A00 == C1q6.CONNECTED || c1q6A00 == C1q6.CONNECTING || c1q6A00 == C1q6.APPROVED;
    }

    @Override // p000X.InterfaceC76243eo
    public void CJC(C8MC c8mc) {
        if (A00(c8mc)) {
            C41994JtP c41994JtP = this.A00;
            String strA00 = ((C8M8) C273418w.A0D(c41994JtP.A03)).A00();
            String str = c8mc.A03.A03;
            if (C24750yX.areEqual(str, strA00)) {
                return;
            }
            c41994JtP.A0B.add(c8mc);
            C24750yX.A0C(str);
            C41994JtP.A02(c41994JtP, str);
        }
    }

    @Override // p000X.InterfaceC76243eo
    public void CJF(C8MC c8mc, C8MC c8mc2) {
        C41994JtP c41994JtP = this.A00;
        String strA00 = ((C8M8) C273418w.A0D(c41994JtP.A03)).A00();
        String str = c8mc2.A03.A03;
        if (C24750yX.areEqual(str, strA00)) {
            return;
        }
        C24750yX.A0C(str);
        C78353kW c78353kW = C78343kV.A03;
        c78353kW.A05("StableRemoteGridParticipantDataSource", "handleParticipantUpdated for participantId: %s", str);
        boolean zA00 = A00(c8mc);
        boolean zA002 = A00(c8mc2);
        if (!zA00) {
            if (zA002) {
                c41994JtP.A0B.add(c8mc2);
                C41994JtP.A02(c41994JtP, str);
                return;
            }
            return;
        }
        if (zA002) {
            NavigableSet navigableSet = c41994JtP.A0B;
            navigableSet.remove(c8mc);
            navigableSet.add(c8mc2);
            if (c8mc2.A01 > c8mc.A01) {
                C41994JtP.A03(c41994JtP, str);
                return;
            }
            return;
        }
        c41994JtP.A0B.remove(c8mc);
        C189568wO c189568wO = (C189568wO) C273418w.A0D(c41994JtP.A05);
        String str2 = c8mc.A03.A03;
        C24750yX.A0C(str2);
        C189568wO.A00();
        c189568wO.A00.remove(str2);
        List list = c41994JtP.A0A;
        int iIndexOf = list.indexOf(str2);
        if (iIndexOf != -1) {
            list.remove(iIndexOf);
            if (c41994JtP.A0B.size() >= AbstractC165637oT.A0a(c41994JtP.A04).A06 - 1) {
                Iterator itDescendingIterator = c41994JtP.A0B.descendingIterator();
                C24750yX.A0C(itDescendingIterator);
                while (true) {
                    if (!itDescendingIterator.hasNext()) {
                        c78353kW.A08("StableRemoteGridParticipantDataSource", "Couldn't find new participant to add to grid after a removal", new Object[0]);
                        break;
                    }
                    C8MC c8mc3 = (C8MC) itDescendingIterator.next();
                    List list2 = c41994JtP.A0A;
                    String str3 = c8mc3.A03.A03;
                    if (!list2.contains(str3)) {
                        C24750yX.A0C(str3);
                        list.add(iIndexOf, str3);
                        break;
                    }
                }
            }
            Iterator it = c41994JtP.A0C.iterator();
            while (it.hasNext()) {
                ((InterfaceC44306KuR) it.next()).CP1();
            }
        }
    }
}
