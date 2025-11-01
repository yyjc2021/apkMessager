package p000X;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NavigableSet;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* renamed from: X.JtP */
/* loaded from: classes8.dex */
public final class C41994JtP {
    public int A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C4BO A06;
    public AbstractC190198xY A07;
    public InterfaceC76243eo A08;
    public Comparator A09;
    public List A0A;
    public NavigableSet A0B;
    public Set A0C;
    public Function0 A0D;

    private final int A00(String str) {
        C80023nd c80023ndA00;
        C80023nd c80023ndA002;
        int i = AbstractC165637oT.A0a(this.A04).A0J - 1;
        boolean zA1P = AnonymousClass001.A1P(AbstractC165637oT.A0a(this.A04).A02, 1);
        C80113nm c80113nmA00 = AbstractC79973nY.A00();
        Iterator it = this.A0B.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            C8MC c8mc = (C8MC) it.next();
            List list = this.A0A;
            String str2 = c8mc.A03.A03;
            int iIndexOf = list.indexOf(str2);
            if (iIndexOf != -1) {
                if (c80113nmA00 != null && (((c80023ndA00 = HTN.A00(c80113nmA00)) == null || !C8JG.A02(c80023ndA00, str)) && (c80023ndA002 = HTN.A00(c80113nmA00)) != null)) {
                    C24750yX.A0C(str2);
                    if (C8JG.A02(c80023ndA002, str2)) {
                        continue;
                    }
                }
                if (!zA1P || iIndexOf < i) {
                    return iIndexOf;
                }
            }
        }
        return -1;
    }

    public static final void A01(C41994JtP c41994JtP) {
        c41994JtP.A0B.addAll(((C4FH) C273418w.A0D(c41994JtP.A02)).B9U());
        Iterator itDescendingIterator = c41994JtP.A0B.descendingIterator();
        C24750yX.A0C(itDescendingIterator);
        while (itDescendingIterator.hasNext()) {
            List list = c41994JtP.A0A;
            if (list.size() >= AbstractC165637oT.A0a(c41994JtP.A04).A06 - 1) {
                return;
            }
            String str = ((C8MC) itDescendingIterator.next()).A03.A03;
            C24750yX.A0C(str);
            list.add(0, str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A02(C41994JtP c41994JtP, String str) {
        List list = c41994JtP.A0A;
        String str2 = str;
        if (list.size() >= AbstractC165637oT.A0a(c41994JtP.A04).A0J - 1) {
            int iA00 = c41994JtP.A00(str);
            boolean zA1W = AbstractC22357AkI.A1W(list.size(), AbstractC165637oT.A0a(c41994JtP.A04).A06 - 1);
            str2 = str;
            if (iA00 != -1) {
                str2 = list.set(iA00, str);
                if (zA1W) {
                }
            } else if (!zA1W) {
                return;
            }
            list.add(str2);
        } else {
            list.add(str2);
        }
        Iterator it = c41994JtP.A0C.iterator();
        while (it.hasNext()) {
            ((InterfaceC44306KuR) it.next()).CP1();
        }
    }

    public static final void A03(C41994JtP c41994JtP, String str) {
        C78353kW c78353kW = C78343kV.A03;
        c78353kW.A05("StableRemoteGridParticipantDataSource", "maybeEnsureParticipantInGrid for participantId: %s", str);
        List list = c41994JtP.A0A;
        if (!list.contains(str)) {
            A02(c41994JtP, str);
            return;
        }
        if (AbstractC165637oT.A0a(c41994JtP.A04).A02 != 1 || list.size() <= AbstractC165637oT.A0a(c41994JtP.A04).A0J - 1) {
            return;
        }
        List list2 = c41994JtP.A0A;
        int iIndexOf = list2.indexOf(str);
        int iA00 = c41994JtP.A00(str);
        c78353kW.A05("StableRemoteGridParticipantDataSource", "maybeSwapParticipantPosition from %s to %s", AnonymousClass001.A1a(Integer.valueOf(iIndexOf), iA00));
        if (iA00 == -1 || iIndexOf == -1) {
            return;
        }
        Object obj = list2.get(iA00);
        list2.set(iA00, str);
        list2.set(iIndexOf, obj);
        Iterator it = c41994JtP.A0C.iterator();
        while (it.hasNext()) {
            ((InterfaceC44306KuR) it.next()).CP1();
        }
    }

    public static final void A04(C41994JtP c41994JtP, String str, boolean z) {
        C8MC c8mcB4a;
        if (str == null || (c8mcB4a = ((C4FH) C273418w.A0D(c41994JtP.A02)).B4a(str)) == null) {
            return;
        }
        NavigableSet navigableSet = c41994JtP.A0B;
        Iterator it = navigableSet.iterator();
        C24750yX.A0C(it);
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (str.equals(((C8MC) it.next()).A03.A03)) {
                it.remove();
                break;
            }
        }
        navigableSet.add(c8mcB4a);
        if (z) {
            A03(c41994JtP, str);
        }
    }

    public final void A05(InterfaceC44306KuR interfaceC44306KuR) {
        Function0 function0A01;
        C24750yX.A0G(interfaceC44306KuR, 0);
        Set set = this.A0C;
        if (set.isEmpty()) {
            C80113nm c80113nmA00 = AbstractC79973nY.A00();
            if (c80113nmA00 == null) {
                C78343kV.A03.A08("StableRemoteGridParticipantDataSource", "RpStore is null when subscribing to StableRemoteGridParticipantDataSource", new Object[0]);
                function0A01 = null;
            } else {
                function0A01 = c80113nmA00.A01(new C190528y9(this, 3), true);
            }
            this.A0D = function0A01;
            ((C4FH) C273418w.A0D(this.A02)).A5e(this.A08);
            ((InterfaceC22287Aj7) C273418w.A0D(this.A04)).A6N(this.A07);
            ((C40561pr) C273418w.A0D(this.A01)).A03(this.A06, C18170lm.A00);
            this.A00 = C8QV.A00(AbstractC165637oT.A0k(this.A01)).callState;
            A01(this);
        }
        set.add(interfaceC44306KuR);
    }

    public final void A06(InterfaceC44306KuR interfaceC44306KuR) {
        C24750yX.A0G(interfaceC44306KuR, 0);
        Set set = this.A0C;
        set.remove(interfaceC44306KuR);
        if (set.isEmpty()) {
            ((C4FH) C273418w.A0D(this.A02)).CoT(this.A08);
            ((InterfaceC22287Aj7) C273418w.A0D(this.A04)).Cow(this.A07);
            ((C40561pr) C273418w.A0D(this.A01)).A02(this.A06);
            this.A00 = 0;
            Function0 function0 = this.A0D;
            if (function0 != null) {
                function0.invoke();
            }
            this.A0B.clear();
            this.A0A.clear();
        }
    }
}
