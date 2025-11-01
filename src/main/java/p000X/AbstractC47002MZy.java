package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.MZy */
/* loaded from: classes9.dex */
public abstract class AbstractC47002MZy {
    public static final N39 A00(InterfaceC50857OfT interfaceC50857OfT, String str) {
        Map mapA06;
        InterfaceC44831L7o interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ(AbstractC10760Rg.A0k("PRAGMA table_info(`", str, "`)"));
        try {
            if (interfaceC44831L7oCiQ.DD4()) {
                int iA00 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "name");
                int iA002 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "type");
                int iA003 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "notnull");
                int iA004 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "pk");
                int iA005 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "dflt_value");
                C0GK c0gk = new C0GK();
                do {
                    String strBIV = interfaceC44831L7oCiQ.BIV(iA00);
                    String strBIV2 = interfaceC44831L7oCiQ.BIV(iA002);
                    boolean zA1N = AnonymousClass001.A1N((interfaceC44831L7oCiQ.getLong(iA003) > 0L ? 1 : (interfaceC44831L7oCiQ.getLong(iA003) == 0L ? 0 : -1)));
                    c0gk.put(strBIV, new NGV(strBIV, strBIV2, interfaceC44831L7oCiQ.isNull(iA005) ? null : interfaceC44831L7oCiQ.BIV(iA005), InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA004), 2, zA1N));
                } while (interfaceC44831L7oCiQ.DD4());
                mapA06 = c0gk.A06();
            } else {
                mapA06 = C05A.A0E();
            }
            interfaceC44831L7oCiQ.close();
            interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ(AbstractC10760Rg.A0k("PRAGMA foreign_key_list(`", str, "`)"));
            try {
                int iA006 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "id");
                int iA007 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "seq");
                int iA008 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "table");
                int iA009 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "on_delete");
                int iA0010 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "on_update");
                int iA0011 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "id");
                int iA0012 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "seq");
                int iA0013 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "from");
                int iA0014 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "to");
                C09H c09hA1O = AbstractC16950jO.A1O();
                while (interfaceC44831L7oCiQ.DD4()) {
                    int iA0015 = InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0011);
                    int iA0016 = InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0012);
                    String strBIV3 = interfaceC44831L7oCiQ.BIV(iA0013);
                    String strBIV4 = interfaceC44831L7oCiQ.BIV(iA0014);
                    AbstractC22360AkL.A1O(strBIV3, strBIV4);
                    O6J o6j = new O6J();
                    o6j.A00 = iA0015;
                    o6j.A01 = iA0016;
                    o6j.A02 = strBIV3;
                    o6j.A03 = strBIV4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c09hA1O.add(o6j);
                }
                List listA0l = AbstractC12100Xa.A0l(AbstractC16950jO.A1P(c09hA1O));
                interfaceC44831L7oCiQ.reset();
                C0GJ c0gj = new C0GJ();
                while (interfaceC44831L7oCiQ.DD4()) {
                    if (interfaceC44831L7oCiQ.getLong(iA007) == 0) {
                        int iA0017 = InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA006);
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        ArrayList<O6J> arrayListA0t3 = AnonymousClass001.A0t();
                        for (Object obj : listA0l) {
                            if (((O6J) obj).A00 == iA0017) {
                                arrayListA0t3.add(obj);
                            }
                        }
                        for (O6J o6j2 : arrayListA0t3) {
                            arrayListA0t.add(o6j2.A02);
                            arrayListA0t2.add(o6j2.A03);
                        }
                        c0gj.add(new N3C(interfaceC44831L7oCiQ.BIV(iA008), interfaceC44831L7oCiQ.BIV(iA009), interfaceC44831L7oCiQ.BIV(iA0010), arrayListA0t, arrayListA0t2));
                    }
                }
                C0GJ c0gjA04 = C0MC.A04(c0gj);
                interfaceC44831L7oCiQ.close();
                interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ(AbstractC10760Rg.A0k("PRAGMA index_list(`", str, "`)"));
                try {
                    int iA0018 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "name");
                    int iA0019 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "origin");
                    int iA0020 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "unique");
                    C0GJ c0gjA042 = null;
                    if (iA0018 == -1 || iA0019 == -1 || iA0020 == -1) {
                        if (interfaceC44831L7oCiQ != null) {
                        }
                        return new N39(str, mapA06, c0gjA04, c0gjA042);
                    }
                    C0GJ c0gj2 = new C0GJ();
                    while (interfaceC44831L7oCiQ.DD4()) {
                        if ("c".equals(interfaceC44831L7oCiQ.BIV(iA0019))) {
                            String strBIV5 = interfaceC44831L7oCiQ.BIV(iA0018);
                            boolean zA1O = AnonymousClass001.A1O((interfaceC44831L7oCiQ.getLong(iA0020) > 1L ? 1 : (interfaceC44831L7oCiQ.getLong(iA0020) == 1L ? 0 : -1)));
                            interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ(AbstractC10760Rg.A0k("PRAGMA index_xinfo(`", strBIV5, "`)"));
                            try {
                                int iA0021 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "seqno");
                                int iA0022 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "cid");
                                int iA0023 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "name");
                                int iA0024 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "desc");
                                if (iA0021 != -1 && iA0022 != -1 && iA0023 != -1 && iA0024 != -1) {
                                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                                    LinkedHashMap linkedHashMapA102 = C18N.A10();
                                    while (interfaceC44831L7oCiQ.DD4()) {
                                        if (InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0022) >= 0) {
                                            int iA0025 = InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0021);
                                            String strBIV6 = interfaceC44831L7oCiQ.BIV(iA0023);
                                            String str2 = interfaceC44831L7oCiQ.getLong(iA0024) > 0 ? "DESC" : "ASC";
                                            Integer numValueOf = Integer.valueOf(iA0025);
                                            linkedHashMapA10.put(numValueOf, strBIV6);
                                            linkedHashMapA102.put(numValueOf, str2);
                                        }
                                    }
                                    List listA00 = C50194OGc.A00(linkedHashMapA10.entrySet(), 0);
                                    ArrayList arrayListA1S = AnonymousClass177.A1S(listA00);
                                    Iterator it = listA00.iterator();
                                    while (it.hasNext()) {
                                        arrayListA1S.add((String) C18P.A0g(it));
                                    }
                                    List listA0m = AbstractC12100Xa.A0m(arrayListA1S);
                                    List listA002 = C50194OGc.A00(linkedHashMapA102.entrySet(), 1);
                                    ArrayList arrayListA1S2 = AnonymousClass177.A1S(listA002);
                                    Iterator it2 = listA002.iterator();
                                    while (it2.hasNext()) {
                                        arrayListA1S2.add((String) C18P.A0g(it2));
                                    }
                                    N38 n38 = new N38(strBIV5, listA0m, AbstractC12100Xa.A0m(arrayListA1S2), zA1O);
                                    interfaceC44831L7oCiQ.close();
                                    c0gj2.add(n38);
                                } else if (interfaceC44831L7oCiQ != null) {
                                    interfaceC44831L7oCiQ.close();
                                }
                            } finally {
                            }
                        }
                    }
                    c0gjA042 = C0MC.A04(c0gj2);
                    interfaceC44831L7oCiQ.close();
                    return new N39(str, mapA06, c0gjA04, c0gjA042);
                } finally {
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }
}
