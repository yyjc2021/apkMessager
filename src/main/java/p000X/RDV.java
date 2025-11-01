package p000X;

import java.util.AbstractCollection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.TreeSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RDV implements InterfaceC165517o7 {
    public static final Comparator A05 = RX2.A00;
    public final int A00;
    public final C52772Pt8 A01;
    public final C52669PrM A02;
    public final InterfaceC55542RkB A03;
    public final boolean A04;

    public RDV(InterfaceC55542RkB interfaceC55542RkB, float f, float f2, int i, int i2, long j, boolean z) {
        this.A00 = i2;
        this.A04 = z;
        this.A03 = interfaceC55542RkB;
        Comparator comparator = A05;
        long j2 = j;
        C24750yX.A0G(comparator, 4);
        C52669PrM c52669PrM = new C52669PrM();
        c52669PrM.A01 = i;
        c52669PrM.A03 = comparator;
        c52669PrM.A04 = AnonymousClass001.A0w();
        c52669PrM.A05 = AnonymousClass001.A0w();
        c52669PrM.A00 = (f <= 0.0f || f > 1.0f) ? 0.1f : f;
        c52669PrM.A02 = j <= 0 ? 104857600L : j2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c52669PrM;
        C52772Pt8 c52772Pt8 = new C52772Pt8();
        c52772Pt8.A00 = j;
        c52772Pt8.A02 = AnonymousClass001.A0w();
        c52772Pt8.A01 = AnonymousClass001.A0w();
        c52772Pt8.A03 = AnonymousClass001.A0w();
        for (PeI peI : PeI.values()) {
            c52772Pt8.A02.put(peI, new TreeSet(comparator));
            AnonymousClass001.A1B(peI, 0L, c52772Pt8.A01);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c52772Pt8;
        PeI peI2 = PeI.A03;
        if (interfaceC55542RkB != null) {
            throw AnonymousClass001.A0R("getMaxUtilizationPercentage");
        }
        c52772Pt8.A00(peI2, f2 <= 0.0f ? 0.3f : f2);
        c52772Pt8.A00(PeI.A04, f2 <= 0.0f ? 0.3f : f2);
    }

    private final void A00(InterfaceC165007nB interfaceC165007nB, String str, long j) {
        C116825eJ c116825eJ;
        try {
            AbstractC115865ce.A01("preVideoLruProtectPrefetchEvict");
            String strA00 = AbstractC116855eM.A00(str);
            if (strA00 != null) {
                C52669PrM c52669PrM = this.A02;
                C24750yX.A0G(c52669PrM, 1);
                TreeSet treeSet = (TreeSet) c52669PrM.A05.get(strA00);
                if (treeSet != null) {
                    while (true) {
                        float f = c52669PrM.A00;
                        long j2 = c52669PrM.A02;
                        if (((Long) c52669PrM.A04.get(strA00)) == null || r0.longValue() / j2 < f || treeSet.isEmpty()) {
                            break;
                        }
                        try {
                            Object objFirst = treeSet.first();
                            C24750yX.A0C(objFirst);
                            A02(interfaceC165007nB, (C116825eJ) objFirst, "lru_policy", true);
                        } catch (NoSuchElementException unused) {
                        }
                    }
                }
            }
            C52772Pt8 c52772Pt8 = this.A01;
            C24750yX.A0G(c52772Pt8, 1);
            while (true) {
                Iterator itA0u = C18O.A0u(c52772Pt8.A01);
                long jA07 = 0;
                while (itA0u.hasNext()) {
                    jA07 += ECI.A07(itA0u);
                }
                if (jA07 + j <= c52772Pt8.A00) {
                    break;
                }
                if (!A01(this, c52772Pt8, PeI.A03, interfaceC165007nB, "lru_protect_prefetch") && !A01(this, c52772Pt8, PeI.A04, interfaceC165007nB, "lru_protect_ttl")) {
                    TreeSet treeSet2 = (TreeSet) c52772Pt8.A02.get(PeI.A02);
                    if (treeSet2 == null || (c116825eJ = (C116825eJ) AbstractC12100Xa.A0O(treeSet2)) == null) {
                        break;
                    } else {
                        A02(interfaceC165007nB, c116825eJ, "lru_protect_prefetch_playback", false);
                    }
                }
            }
        } finally {
            AbstractC115865ce.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A01(RDV rdv, C52772Pt8 c52772Pt8, PeI peI, InterfaceC165007nB interfaceC165007nB, String str) {
        C116825eJ c116825eJ;
        Number numberA0m = C18N.A0m(peI, c52772Pt8.A03);
        if (numberA0m != null) {
            if (AbstractC93754aD.A0A(C18N.A0m(peI, c52772Pt8.A01)) <= c52772Pt8.A00 * numberA0m.floatValue()) {
                AbstractCollection abstractCollection = (AbstractCollection) c52772Pt8.A02.get(PeI.A02);
                if (abstractCollection != null && abstractCollection.isEmpty()) {
                    AbstractCollection abstractCollection2 = (AbstractCollection) c52772Pt8.A02.get(peI);
                    if (abstractCollection2 != null && AbstractC50863Ofy.A1T(abstractCollection2)) {
                        TreeSet treeSet = (TreeSet) c52772Pt8.A02.get(peI);
                        if (treeSet != null && (c116825eJ = (C116825eJ) treeSet.first()) != null) {
                            rdv.A02(interfaceC165007nB, c116825eJ, str, false);
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private void A02(InterfaceC165007nB interfaceC165007nB, C116825eJ c116825eJ, String str, boolean z) {
        AbstractC50944OhQ abstractC50944OhQ;
        C24750yX.A0G(c116825eJ, 1);
        if (!this.A04) {
            if (z && (interfaceC165007nB instanceof C116325dU)) {
                ((C116325dU) interfaceC165007nB).A06(c116825eJ, str);
                return;
            } else {
                interfaceC165007nB.Cpa(c116825eJ);
                return;
            }
        }
        if (interfaceC165007nB instanceof C116325dU) {
            abstractC50944OhQ = ((C116325dU) interfaceC165007nB).A01;
        } else if (!(interfaceC165007nB instanceof C116335dV) && !(interfaceC165007nB instanceof C50959Ohf)) {
            return;
        } else {
            abstractC50944OhQ = (AbstractC50944OhQ) interfaceC165007nB;
        }
        abstractC50944OhQ.Cpa(c116825eJ);
        C116325dU.A00(abstractC50944OhQ, c116825eJ, str);
    }

    @Override // p000X.InterfaceC165517o7
    public void C3Q(String str, String str2, int i, int i2) {
    }

    @Override // p000X.InterfaceC164547mM
    public void CVN(InterfaceC165007nB interfaceC165007nB, C116825eJ c116825eJ) {
        C24750yX.A0I(interfaceC165007nB, c116825eJ);
        String str = c116825eJ.A06;
        String strA00 = AbstractC116855eM.A00(str);
        if (strA00 != null) {
            C52669PrM c52669PrM = this.A02;
            Map map = c52669PrM.A04;
            Number numberA0m = C18N.A0m(strA00, map);
            AnonymousClass001.A1B(strA00, numberA0m != null ? numberA0m.longValue() + c116825eJ.A03 : c116825eJ.A03, map);
            if (c116825eJ.A04 > c52669PrM.A01) {
                Comparator comparator = c52669PrM.A03;
                Map map2 = c52669PrM.A05;
                AbstractCollection abstractCollection = (AbstractCollection) map2.get(strA00);
                if (abstractCollection != null) {
                    abstractCollection.add(c116825eJ);
                } else {
                    TreeSet treeSet = new TreeSet(comparator);
                    treeSet.add(c116825eJ);
                    map2.put(strA00, treeSet);
                }
            }
        }
        PeI peI = c116825eJ.A04 <= ((long) this.A00) ? PeI.A03 : PeI.A02;
        C52772Pt8 c52772Pt8 = this.A01;
        AbstractCollection abstractCollection2 = (AbstractCollection) c52772Pt8.A02.get(peI);
        if (abstractCollection2 != null) {
            abstractCollection2.add(c116825eJ);
        }
        Map map3 = c52772Pt8.A01;
        AnonymousClass001.A1B(peI, AbstractC93754aD.A0A(C18N.A0m(peI, map3)) + c116825eJ.A03, map3);
        A00(interfaceC165007nB, str, 0L);
    }

    @Override // p000X.InterfaceC164547mM
    public void CVO(InterfaceC165007nB interfaceC165007nB, C116825eJ c116825eJ) {
        C24750yX.A0G(c116825eJ, 1);
        String strA00 = AbstractC116855eM.A00(c116825eJ.A06);
        if (strA00 != null) {
            C52669PrM c52669PrM = this.A02;
            Map map = c52669PrM.A04;
            Number numberA0m = C18N.A0m(strA00, map);
            if (numberA0m != null) {
                long jLongValue = numberA0m.longValue() - c116825eJ.A03;
                Long lValueOf = Long.valueOf(jLongValue);
                if (jLongValue <= 0) {
                    map.remove(strA00);
                } else {
                    map.put(strA00, lValueOf);
                }
            }
            Map map2 = c52669PrM.A05;
            AbstractCollection abstractCollection = (AbstractCollection) map2.get(strA00);
            if (abstractCollection != null) {
                abstractCollection.remove(c116825eJ);
                if (abstractCollection.isEmpty()) {
                    map2.remove(strA00);
                }
            }
        }
        PeI peI = c116825eJ.A04 <= ((long) this.A00) ? PeI.A03 : PeI.A02;
        C52772Pt8 c52772Pt8 = this.A01;
        AbstractCollection abstractCollection2 = (AbstractCollection) c52772Pt8.A02.get(peI);
        if (abstractCollection2 != null) {
            abstractCollection2.remove(c116825eJ);
        }
        Map map3 = c52772Pt8.A01;
        AnonymousClass001.A1B(peI, Math.max(AbstractC93754aD.A0A(C18N.A0m(peI, map3)) - c116825eJ.A03, 0L), map3);
    }

    @Override // p000X.InterfaceC164547mM
    public void CVP(InterfaceC165007nB interfaceC165007nB, C116825eJ c116825eJ, C116825eJ c116825eJ2) {
        AbstractC93764aE.A13(interfaceC165007nB, c116825eJ, c116825eJ2);
        CVO(interfaceC165007nB, c116825eJ);
        CVN(interfaceC165007nB, c116825eJ2);
    }

    @Override // p000X.InterfaceC164547mM
    public void CVQ(InterfaceC165007nB interfaceC165007nB, C116825eJ c116825eJ, C116825eJ c116825eJ2, Integer num) {
        AbstractC93764aE.A13(interfaceC165007nB, c116825eJ, c116825eJ2);
        CVO(interfaceC165007nB, c116825eJ);
        CVN(interfaceC165007nB, c116825eJ2);
    }

    @Override // p000X.InterfaceC165517o7
    public void CVv(InterfaceC165007nB interfaceC165007nB, String str, long j, long j2) {
        C24750yX.A0I(interfaceC165007nB, str);
        A00(interfaceC165007nB, str, j2);
    }

    public RDV() {
    }
}
