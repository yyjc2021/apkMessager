package p000X;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qnb, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54068Qnb {
    public static final C54068Qnb A00 = new C54068Qnb();

    public static final C184658mL A00(InterfaceC55983Rtk interfaceC55983Rtk, C184658mL c184658mL, C54068Qnb c54068Qnb) {
        ArrayList arrayListA0v = AnonymousClass001.A0v(c184658mL.A07);
        List listA0v = AnonymousClass001.A0v(c184658mL.A02);
        ArrayList arrayListA0v2 = AnonymousClass001.A0v(c184658mL.A06);
        List listA0v2 = AnonymousClass001.A0v(c184658mL.A04);
        ArrayList arrayListA0v3 = AnonymousClass001.A0v(c184658mL.A03);
        ArrayList arrayListA0v4 = AnonymousClass001.A0v(c184658mL.A05);
        long j = c184658mL.A00;
        switch (interfaceC55983Rtk.BFV().ordinal()) {
            case 0:
                A04(interfaceC55983Rtk, arrayListA0v);
                float fB5A = interfaceC55983Rtk.B5A();
                if (fB5A < 1.0f && fB5A >= 0.5f) {
                    A04(interfaceC55983Rtk, listA0v);
                    break;
                } else if (fB5A == 1.0f) {
                    A04(interfaceC55983Rtk, listA0v);
                    A04(interfaceC55983Rtk, listA0v2);
                    break;
                }
                break;
            case 1:
                A05(interfaceC55983Rtk, arrayListA0v);
                A05(interfaceC55983Rtk, listA0v);
                A05(interfaceC55983Rtk, listA0v2);
                A05(interfaceC55983Rtk, arrayListA0v3);
                A05(interfaceC55983Rtk, arrayListA0v4);
                break;
            case 2:
                if (!arrayListA0v.isEmpty() || interfaceC55983Rtk.ApO()) {
                    float fB5A2 = interfaceC55983Rtk.B5A();
                    if (fB5A2 < 1.0f && fB5A2 >= 0.5f) {
                        A05(interfaceC55983Rtk, listA0v2);
                    } else if (fB5A2 != 1.0f) {
                        if (fB5A2 < 0.5f && fB5A2 >= 0.0f) {
                            if (interfaceC55983Rtk.ApO()) {
                                c54068Qnb.A03(interfaceC55983Rtk, arrayListA0v);
                            }
                            A05(interfaceC55983Rtk, listA0v);
                            A05(interfaceC55983Rtk, listA0v2);
                            break;
                        } else {
                            C18960nH.A0E("UnifiedTimeEntryMerger", "when percent is zero percent, it should never be FBMerlinVPVStatusUpdate status.");
                            break;
                        }
                    } else {
                        c54068Qnb.A03(interfaceC55983Rtk, listA0v2);
                    }
                    c54068Qnb.A03(interfaceC55983Rtk, listA0v);
                    if (interfaceC55983Rtk.ApO()) {
                        c54068Qnb.A03(interfaceC55983Rtk, arrayListA0v);
                        break;
                    }
                }
                break;
            case 3:
                float fB5B = interfaceC55983Rtk.B5B();
                long jBJb = interfaceC55983Rtk.BJb();
                C184658mL c184658mL2 = new C184658mL(c184658mL);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                A06(arrayListA0t, c184658mL2.A07, 0.0f);
                A06(arrayListA0t, c184658mL2.A02, 50.0f);
                A06(arrayListA0t, c184658mL2.A04, 100.0f);
                Iterator it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    C52445PnV c52445PnV = (C52445PnV) it.next();
                    if (c52445PnV.A00 <= fB5B) {
                        List list = c52445PnV.A01;
                        if (!list.isEmpty()) {
                            long j2 = ((C184678mN) AbstractC50864Ofz.A0y(list)).A00;
                            if (j2 == -1 || jBJb <= j2) {
                            }
                        }
                        list.add(new C184678mN(jBJb, -1L));
                    }
                }
                return c184658mL2;
            case 4:
                float fB5B2 = interfaceC55983Rtk.B5B();
                long jBJb2 = interfaceC55983Rtk.BJb();
                C184658mL c184658mL3 = new C184658mL(c184658mL);
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                A06(arrayListA0t2, c184658mL3.A07, 0.0f);
                A06(arrayListA0t2, c184658mL3.A02, 50.0f);
                A06(arrayListA0t2, c184658mL3.A04, 100.0f);
                Iterator it2 = arrayListA0t2.iterator();
                while (it2.hasNext()) {
                    C52445PnV c52445PnV2 = (C52445PnV) it2.next();
                    if (c52445PnV2.A00 >= fB5B2) {
                        List list2 = c52445PnV2.A01;
                        if (!list2.isEmpty()) {
                            C184678mN c184678mN = (C184678mN) AbstractC50864Ofz.A0y(list2);
                            if (c184678mN.A00 == -1) {
                                c184678mN.A00 = jBJb2;
                            }
                        }
                    }
                }
                return c184658mL3;
            case 5:
                float fB5B3 = interfaceC55983Rtk.B5B();
                long jBJb3 = interfaceC55983Rtk.BJb();
                C184658mL c184658mL4 = new C184658mL(c184658mL);
                Iterator it3 = A02(c184658mL4).iterator();
                while (it3.hasNext()) {
                    C52444PnU c52444PnU = (C52444PnU) it3.next();
                    if (c52444PnU.A00 <= fB5B3) {
                        List list3 = c52444PnU.A01;
                        if (!list3.isEmpty()) {
                            long j3 = ((C184678mN) AbstractC50864Ofz.A0y(list3)).A00;
                            if (j3 == -1 || jBJb3 <= j3) {
                            }
                        }
                        list3.add(new C184678mN(jBJb3, -1L));
                    }
                }
                return c184658mL4;
            case 6:
                float fB5B4 = interfaceC55983Rtk.B5B();
                long jBJb4 = interfaceC55983Rtk.BJb();
                C184658mL c184658mL5 = new C184658mL(c184658mL);
                Iterator it4 = A02(c184658mL5).iterator();
                while (it4.hasNext()) {
                    C52444PnU c52444PnU2 = (C52444PnU) it4.next();
                    if (c52444PnU2.A00 >= fB5B4) {
                        List list4 = c52444PnU2.A01;
                        if (!list4.isEmpty()) {
                            C184678mN c184678mN2 = (C184678mN) AbstractC50864Ofz.A0y(list4);
                            if (c184678mN2.A00 == -1) {
                                c184678mN2.A00 = jBJb4;
                            }
                        }
                    }
                }
                return c184658mL5;
            case 7:
                c184658mL.A00 = interfaceC55983Rtk.BJb();
                return c184658mL;
            default:
                throw C18N.A16();
        }
        return new C184658mL(c184658mL.A01, arrayListA0v, listA0v, arrayListA0v2, listA0v2, arrayListA0v3, arrayListA0v4, j);
    }

    public static final C184658mL A01(String str) {
        return new C184658mL(str, AbstractC44812L6r.A19(str), AnonymousClass001.A0t(), AnonymousClass001.A0t(), AnonymousClass001.A0t(), AnonymousClass001.A0t(), AnonymousClass001.A0t(), -1L);
    }

    public static final ArrayList A02(C184658mL c184658mL) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        List list = c184658mL.A03;
        C24750yX.A0G(list, 1);
        C52444PnU c52444PnU = new C52444PnU();
        c52444PnU.A01 = list;
        c52444PnU.A00 = 50.0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0t.add(c52444PnU);
        List list2 = c184658mL.A05;
        C24750yX.A0G(list2, 1);
        C52444PnU c52444PnU2 = new C52444PnU();
        c52444PnU2.A01 = list2;
        c52444PnU2.A00 = 100.0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0t.add(c52444PnU2);
        return arrayListA0t;
    }

    private final void A03(InterfaceC55983Rtk interfaceC55983Rtk, List list) {
        if (!list.isEmpty()) {
            C184678mN c184678mN = (C184678mN) AbstractC50864Ofz.A0y(list);
            if (c184678mN.A01 == -1 || c184678mN.A00 == -1) {
                return;
            }
        }
        A04(interfaceC55983Rtk, list);
    }

    public static final void A04(InterfaceC55983Rtk interfaceC55983Rtk, List list) {
        C184678mN c184678mN;
        if (list.isEmpty()) {
            c184678mN = new C184678mN(interfaceC55983Rtk.BJb(), -1L);
        } else {
            C184678mN c184678mN2 = (C184678mN) AbstractC50864Ofz.A0y(list);
            if (c184678mN2.A01 != -1 && c184678mN2.A00 == -1) {
                C18960nH.A0E("UnifiedTimeEntryMerger", "Unexpected last time entry with exit timestamp placeholder");
            }
            c184678mN = new C184678mN(interfaceC55983Rtk.BJb(), -1L);
        }
        list.add(c184678mN);
    }

    public static final void A05(InterfaceC55983Rtk interfaceC55983Rtk, List list) {
        if (list.isEmpty()) {
            return;
        }
        C184678mN c184678mN = (C184678mN) AbstractC50864Ofz.A0y(list);
        if (c184678mN.A00 == -1) {
            list.set(AnonymousClass001.A05(list), new C184678mN(c184678mN.A01, interfaceC55983Rtk.BJb()));
        }
    }

    public static void A06(AbstractCollection abstractCollection, List list, float f) {
        C24750yX.A0G(list, 1);
        C52445PnV c52445PnV = new C52445PnV();
        c52445PnV.A01 = list;
        c52445PnV.A00 = f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        abstractCollection.add(c52445PnV);
    }
}
