package p000X;

import com.facebook.payments.dcp.xapp.controller.coro.PurchaseHistoryControllerCoro;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.4vQ */
/* loaded from: classes4.dex */
public final class C104734vQ extends AbstractC22714AqG {
    public final C104524v2 A00;
    public final PurchaseHistoryControllerCoro A01;
    public final C104684vL A02;
    public final C104704vN A03;
    public final C104744vR A04;
    public final C104494uz A05;
    public final EAO A06;

    public C104734vQ(C104494uz c104494uz, C104524v2 c104524v2, PurchaseHistoryControllerCoro purchaseHistoryControllerCoro, C104684vL c104684vL, C104704vN c104704vN, C104634vF c104634vF, EAO eao) {
        super(c104634vF);
        this.A00 = c104524v2;
        this.A05 = c104494uz;
        this.A06 = eao;
        this.A03 = c104704vN;
        this.A02 = c104684vL;
        this.A01 = purchaseHistoryControllerCoro;
        this.A04 = new C104744vR(this);
    }

    public static final LinkedHashMap A00(C104734vQ c104734vQ, BRR brr, String str) {
        if (str == null) {
            str = "Received empty list of purchases from Google";
        }
        LinkedHashMap linkedHashMapA07 = C05A.A07(AbstractC93754aD.A1b("extra_error_message", str));
        if (brr != null) {
            String str2 = brr.A04;
            String str3 = brr.A07;
            String strA05 = c104734vQ.A05();
            String str4 = brr.A0B;
            Map mapA0E = brr.A0C;
            if (mapA0E == null) {
                mapA0E = C05A.A0E();
            }
            String str5 = brr.A09;
            C18P.A1I(str3, strA05);
            LinkedHashMap linkedHashMap = new LinkedHashMap(mapA0E);
            linkedHashMap.put(MJX.A09.value, str3);
            linkedHashMap.put(MJX.A0U.value, strA05);
            if (str4 != null) {
                linkedHashMap.put(MJX.A0R.value, str4);
            }
            AbstractC93744aC.A1P(MJX.A0K.value, false, linkedHashMap);
            if (str2 != null) {
                linkedHashMap.put(MJX.A0D.value, str2);
            }
            if (str5 != null) {
                linkedHashMap.put(MJX.A0W.value, str5);
            }
            linkedHashMapA07.putAll(linkedHashMap);
        }
        return linkedHashMapA07;
    }

    public static final void A01(C104734vQ c104734vQ, List list, Map map) {
        C104704vN c104704vN;
        MI9 mi9;
        ArrayList arrayListA0t;
        List<C7TU> list2 = list;
        C104634vF c104634vF = ((AbstractC22714AqG) c104734vQ).A00;
        C157947at c157947at = c104634vF.A01;
        if (c157947at != null) {
            synchronized (c157947at) {
                arrayListA0t = AnonymousClass001.A0t();
                for (C7TU c7tu : list2) {
                    String strA06 = c7tu.A06();
                    if (strA06 != null) {
                        Set set = c157947at.A00;
                        if (!set.contains(strA06)) {
                            set.add(strA06);
                            arrayListA0t.add(c7tu);
                        }
                    }
                }
            }
            list2 = arrayListA0t;
        }
        BRR brrA04 = c104734vQ.A04();
        if (C18N.A1X(C104494uz.A00(), 36314262024364255L) || brrA04 != null) {
            for (C7TU c7tu2 : list2) {
                Map mapA12 = C18N.A12(c7tu2.A08(), map);
                int iIntValue = c7tu2.A04().intValue();
                if (iIntValue != 1) {
                    if (iIntValue != 0) {
                        c104704vN = c104734vQ.A03;
                        mi9 = MI9.A0S;
                    } else {
                        if (mapA12 != null) {
                            C104524v2 c104524v2 = c104734vQ.A00;
                            LinkedHashMap linkedHashMap = new LinkedHashMap(mapA12);
                            String strA0Y = AbstractC93764aE.A0Y(MJX.A09, linkedHashMap);
                            EnumC56835SXy enumC56835SXyA01 = TIA.A01(AbstractC93764aE.A0d(linkedHashMap), strA0Y);
                            C152997Dk c152997DkA00 = C104524v2.A00(Pj4.A02, c104524v2, null, AbstractC93764aE.A0Y(MJX.A0A, linkedHashMap), strA0Y, AbstractC93764aE.A0Y(MJX.A0N, linkedHashMap), AbstractC93764aE.A0Y(MJX.A0R, linkedHashMap), AbstractC93764aE.A0Y(MJX.A0W, linkedHashMap), null, null, null);
                            C62112rg c62112rgA0A = C18O.A0A(c104524v2.A03, "client_create_dcppayment_pending");
                            if (c62112rgA0A.isSampled()) {
                                AbstractC93734aB.A1L(c62112rgA0A, C104524v2.A01(c104524v2));
                                C104524v2.A06(enumC56835SXyA01, c152997DkA00, c62112rgA0A, c104524v2, linkedHashMap);
                            }
                        }
                        c104704vN = c104734vQ.A03;
                        mi9 = MI9.A0K;
                    }
                    c104704vN.A06(mi9, null);
                } else {
                    C104614vC c104614vC = c104634vF.A07;
                    String strA0A = c7tu2.A0A();
                    C24750yX.A0G(strA0A, 0);
                    c7tu2.A0B((OYk) c104614vC.A00.get(strA0A));
                    if (brrA04 != null) {
                        C104524v2 c104524v22 = c104734vQ.A00;
                        LinkedHashMap linkedHashMapA07 = C05A.A07(C18N.A17("controller_sku", brrA04.A07), C18N.A17(AnonymousClass000.A00(323), null), C18N.A17("external_purchase_time", String.valueOf(c7tu2.A01())), C18N.A17("external_purchase_signature", c7tu2.A09()), C18N.A17("developer_payload", c7tu2.A05()), C18N.A17("external_purchase_token", c7tu2.A08()));
                        c104524v22.A0V(linkedHashMapA07);
                        linkedHashMapA07.put(MJX.A0D.value, brrA04.A04);
                        String strA0A2 = c7tu2.A0A();
                        OYk oYkA03 = c7tu2.A03();
                        C23941BRs c23941BRsB8B = oYkA03 != null ? oYkA03.B8B() : null;
                        Pj4 pj4 = Pj4.A02;
                        String strA062 = c7tu2.A06();
                        C23962BSz c23962BSz = brrA04.A00;
                        C152997Dk c152997DkA002 = C104524v2.A00(pj4, c104524v22, null, strA062, strA0A2, c23962BSz != null ? c23962BSz.A00 : null, brrA04.A0B, brrA04.A09, String.valueOf(c23941BRsB8B != null ? Integer.valueOf(c23941BRsB8B.A00) : null), c23941BRsB8B != null ? c23941BRsB8B.A01 : null, null);
                        EnumC56835SXy enumC56835SXyA012 = TIA.A01("", strA0A2);
                        C62112rg c62112rgA0A2 = C18O.A0A(c104524v22.A03, "client_create_dcppayment_success");
                        if (c62112rgA0A2.isSampled()) {
                            AbstractC93734aB.A1L(c62112rgA0A2, C104524v2.A01(c104524v22));
                            C104524v2.A06(enumC56835SXyA012, c152997DkA002, c62112rgA0A2, c104524v22, linkedHashMapA07);
                        }
                        if (brrA04.A0A == EnumC46557MFk.A03) {
                            c104634vF.A08.AW6().A00(true);
                        }
                    }
                }
            }
            if (AbstractC156307Uq.A00(brrA04 != null ? brrA04.A07 : null)) {
                c104734vQ.A02.A06(null, list2, null, null);
                if (brrA04 != null) {
                    C24750yX.A0C(Collections.singletonList(brrA04.A07));
                }
                c104734vQ.A03.A06(MI9.A0N, null);
                return;
            }
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            for (Object obj : list2) {
                if (((C7TU) obj).A04() == C0RG.A01) {
                    arrayListA0t2.add(obj);
                }
            }
            if (arrayListA0t2.isEmpty()) {
                return;
            }
            c104734vQ.A03.A07(arrayListA0t2, false);
        }
    }
}
