package p000X;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public final class R5G implements E7E {
    public InterfaceC12540aG A00;
    public List A01;
    public Function0 A02;
    public Function0 A03;
    public Function1 A04;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:380:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x01e8  */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0Ma, X.2fO] */
    /* JADX WARN: Type inference failed for: r6v7, types: [X.0Fu] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.util.AbstractMap, java.util.HashMap] */
    @Override // p000X.E7E
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CeL(EnumC135576Xf enumC135576Xf, Op1 op1, C51268Op2 c51268Op2, P11 p11, String str, boolean z) {
        boolean z2;
        ?? A0E;
        P1G p1g;
        String str2;
        String str3;
        String str4;
        C24750yX.A0G(enumC135576Xf, 4);
        if (str == null) {
            C18960nH.A0E("MerlinLoggerV2", "No origin provided to merlin logger");
            return;
        }
        if (z) {
            ?? r2 = (C56332fO) this.A04.invoke(this.A00);
            if (C0JZ.A00(r2)) {
                r2.A0C("origin", str);
                Op1 op12 = c51268Op2.A00;
                Map map = op12.A00.A00;
                List listA0m = AbstractC12100Xa.A0m(map.values());
                Iterator it = this.A01.iterator();
                while (it.hasNext()) {
                    it.next();
                    Iterator it2 = listA0m.iterator();
                    if (it2.hasNext()) {
                        it2.next();
                        throw AnonymousClass001.A0R("attachToEvent");
                    }
                }
                AbstractC09640Lv abstractC09640Lv = (AbstractC09640Lv) this.A03.invoke();
                List list = op12.A07;
                ArrayList arrayListA1S = AnonymousClass177.A1S(list);
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    AbstractC50866Og1.A1V(arrayListA1S, it3);
                }
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator it4 = arrayListA1S.iterator();
                while (it4.hasNext()) {
                    AbstractC11850Vz.A05(((C184658mL) it4.next()).A07, arrayListA0t);
                }
                abstractC09640Lv.A08("t_0", AbstractC53011Pxo.A00(arrayListA0t, C55335Rfl.A00));
                ArrayList arrayListA1S2 = AnonymousClass177.A1S(list);
                Iterator it5 = list.iterator();
                while (it5.hasNext()) {
                    AbstractC50866Og1.A1V(arrayListA1S2, it5);
                }
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                Iterator it6 = arrayListA1S2.iterator();
                while (it6.hasNext()) {
                    AbstractC11850Vz.A05(((C184658mL) it6.next()).A02, arrayListA0t2);
                }
                abstractC09640Lv.A08("t_50", AbstractC53011Pxo.A00(arrayListA0t2, C55337Rfn.A00));
                if (!c51268Op2.A00().isEmpty()) {
                    abstractC09640Lv.A08("t_75", c51268Op2.A00());
                }
                ArrayList arrayListA1S3 = AnonymousClass177.A1S(list);
                Iterator it7 = list.iterator();
                while (it7.hasNext()) {
                    AbstractC50866Og1.A1V(arrayListA1S3, it7);
                }
                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                Iterator it8 = arrayListA1S3.iterator();
                while (it8.hasNext()) {
                    AbstractC11850Vz.A05(((C184658mL) it8.next()).A04, arrayListA0t3);
                }
                abstractC09640Lv.A08("t_100", AbstractC53011Pxo.A00(arrayListA0t3, C55336Rfm.A00));
                AbstractC09640Lv abstractC09640Lv2 = (AbstractC09640Lv) this.A02.invoke();
                ArrayList arrayListA1S4 = AnonymousClass177.A1S(list);
                Iterator it9 = list.iterator();
                while (it9.hasNext()) {
                    AbstractC50866Og1.A1V(arrayListA1S4, it9);
                }
                ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                Iterator it10 = arrayListA1S4.iterator();
                while (it10.hasNext()) {
                    AbstractC11850Vz.A05(((C184658mL) it10.next()).A03, arrayListA0t4);
                }
                abstractC09640Lv2.A08("t_50", AbstractC53011Pxo.A00(arrayListA0t4, C55334Rfk.A00));
                ArrayList arrayListA1S5 = AnonymousClass177.A1S(list);
                Iterator it11 = list.iterator();
                while (it11.hasNext()) {
                    AbstractC50866Og1.A1V(arrayListA1S5, it11);
                }
                ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                Iterator it12 = arrayListA1S5.iterator();
                while (it12.hasNext()) {
                    AbstractC11850Vz.A05(((C184658mL) it12.next()).A05, arrayListA0t5);
                }
                abstractC09640Lv2.A08("t_100", AbstractC53011Pxo.A00(arrayListA0t5, C55333Rfj.A00));
                C51602Ow8 c51602Ow8 = new C51602Ow8();
                String str5 = c51268Op2.A01;
                if (str5 == null) {
                    z2 = false;
                } else {
                    int iHashCode = str5.hashCode();
                    if (iHashCode == 801998612) {
                        str4 = "fb_newsfeed";
                    } else if (iHashCode == 816295092) {
                        str4 = "fb_mostRecentTab";
                    } else if (iHashCode == 1843744367 && str5.equals("fb_friendly_feed")) {
                        z2 = true;
                    }
                    if (!str5.equals(str4)) {
                    }
                }
                C52819Pty c52819Pty = op12.A01;
                String str6 = "";
                if (c52819Pty != null && !c52819Pty.A01()) {
                    HashMap mapA00 = c52819Pty.A00();
                    try {
                        C37991kY c37991kYA00 = C37991kY.A00();
                        C2L6 c2l6A0H = c37991kYA00.A0H();
                        Iterator itA10 = AnonymousClass001.A10(mapA00);
                        while (itA10.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                            String strA0j = AnonymousClass001.A0j(entryA13);
                            String strA0i = AnonymousClass001.A0i(entryA13);
                            if (strA0i == null) {
                                strA0i = "";
                            }
                            if (z2) {
                                c2l6A0H.A0i(c37991kYA00.A0F(strA0i), strA0j);
                            } else {
                                c2l6A0H.A0r(strA0j, strA0i);
                            }
                        }
                        String strA0T = c37991kYA00.A0T(c2l6A0H);
                        C24750yX.A0F(strA0T);
                        str6 = strA0T;
                    } catch (AbstractC79203mA | IOException e) {
                        C18960nH.A0H("MerlinInternal", "Error while creating the json string", e);
                    }
                }
                c51602Ow8.A07("placeholder_payload", str6);
                EnumC39845Ivq enumC39845Ivq = EnumC39845Ivq.A0C;
                if (map.containsKey(enumC39845Ivq) && map.containsKey(enumC39845Ivq)) {
                    map.get(enumC39845Ivq);
                }
                ArrayList arrayListA1S6 = AnonymousClass177.A1S(list);
                Iterator it13 = list.iterator();
                while (it13.hasNext()) {
                    arrayListA1S6.add(((C1518478p) it13.next()).A00);
                }
                ArrayList<C184678mN> arrayListA0t6 = AnonymousClass001.A0t();
                Iterator it14 = arrayListA1S6.iterator();
                while (it14.hasNext()) {
                    AbstractC11850Vz.A05(((C184658mL) it14.next()).A07, arrayListA0t6);
                }
                ArrayList<C184678mN> arrayListA0t7 = AnonymousClass001.A0t();
                Iterator it15 = arrayListA1S6.iterator();
                while (it15.hasNext()) {
                    AbstractC11850Vz.A05(((C184658mL) it15.next()).A02, arrayListA0t7);
                }
                ArrayList<C184678mN> arrayListA0t8 = AnonymousClass001.A0t();
                Iterator it16 = arrayListA1S6.iterator();
                while (it16.hasNext()) {
                    AbstractC11850Vz.A05(((C184658mL) it16.next()).A06, arrayListA0t8);
                }
                ArrayList<C184678mN> arrayListA0t9 = AnonymousClass001.A0t();
                Iterator it17 = arrayListA1S6.iterator();
                while (it17.hasNext()) {
                    AbstractC11850Vz.A05(((C184658mL) it17.next()).A04, arrayListA0t9);
                }
                if (!arrayListA0t6.isEmpty() || !arrayListA0t8.isEmpty() || !arrayListA0t7.isEmpty() || !arrayListA0t9.isEmpty()) {
                    C51597Ow3 c51597Ow3 = new C51597Ow3();
                    ArrayList arrayListA1S7 = AnonymousClass177.A1S(arrayListA0t6);
                    for (C184678mN c184678mN : arrayListA0t6) {
                        C51598Ow4 c51598Ow4 = new C51598Ow4();
                        AbstractC50867Og2.A0w(c51598Ow4, c184678mN);
                        arrayListA1S7.add(c51598Ow4);
                    }
                    c51597Ow3.A08("t_0", arrayListA1S7);
                    ArrayList arrayListA1S8 = AnonymousClass177.A1S(arrayListA0t9);
                    for (C184678mN c184678mN2 : arrayListA0t9) {
                        C51599Ow5 c51599Ow5 = new C51599Ow5();
                        AbstractC50867Og2.A0w(c51599Ow5, c184678mN2);
                        arrayListA1S8.add(c51599Ow5);
                    }
                    c51597Ow3.A08("t_100", arrayListA1S8);
                    ArrayList arrayListA1S9 = AnonymousClass177.A1S(arrayListA0t7);
                    for (C184678mN c184678mN3 : arrayListA0t7) {
                        C51600Ow6 c51600Ow6 = new C51600Ow6();
                        AbstractC50867Og2.A0w(c51600Ow6, c184678mN3);
                        arrayListA1S9.add(c51600Ow6);
                    }
                    c51597Ow3.A08("t_50", arrayListA1S9);
                    if (!arrayListA0t8.isEmpty()) {
                        ArrayList arrayListA1S10 = AnonymousClass177.A1S(arrayListA0t8);
                        for (C184678mN c184678mN4 : arrayListA0t8) {
                            C51601Ow7 c51601Ow7 = new C51601Ow7();
                            AbstractC50867Og2.A0w(c51601Ow7, c184678mN4);
                            arrayListA1S10.add(c51601Ow7);
                        }
                        c51597Ow3.A08("t_75", arrayListA1S10);
                    }
                    r2.A09(c51597Ow3, "nested_item_visibility_percent_ts");
                }
                Long lA00 = AbstractC53010Pxn.A00(c51268Op2);
                if (lA00 != null && lA00.longValue() > 0) {
                    r2.A0B(AbstractC93724aA.A00(1174), lA00);
                }
                Boolean bool = false;
                if (bool.equals(true)) {
                    r2.A0A("is_double_logging", bool);
                }
                InterfaceC55946Rsz interfaceC55946Rsz = op1.A02;
                if (interfaceC55946Rsz != null) {
                    String strBOL = interfaceC55946Rsz.BOL();
                    if (strBOL != null) {
                        r2.A0C("visible_trigger", strBOL);
                    }
                    String strAuP = interfaceC55946Rsz.AuP();
                    if (strAuP != null) {
                        r2.A0C("invisible_trigger", strAuP);
                    }
                } else {
                    if (c52819Pty == null || c52819Pty.A01()) {
                        A0E = C05A.A0E();
                    } else {
                        A0E = AnonymousClass001.A0w();
                        CS7[] cs7Arr = c52819Pty.A00;
                        if (cs7Arr != null && cs7Arr.length != 0) {
                            C09U c09u = new C09U(cs7Arr);
                            while (c09u.hasNext()) {
                                A0E.putAll(((CS7) c09u.next()).A01);
                            }
                        }
                        CS7[] cs7Arr2 = c52819Pty.A02;
                        if (cs7Arr2 != null && cs7Arr2.length != 0) {
                            C09U c09u2 = new C09U(cs7Arr2);
                            while (c09u2.hasNext()) {
                                A0E.putAll(((CS7) c09u2.next()).A01);
                            }
                        }
                        CS7[] cs7Arr3 = c52819Pty.A01;
                        if (cs7Arr3 != null && cs7Arr3.length != 0) {
                            C09U c09u3 = new C09U(cs7Arr3);
                            while (c09u3.hasNext()) {
                                A0E.putAll(((CS7) c09u3.next()).A01);
                            }
                        }
                    }
                    if (!A0E.isEmpty()) {
                        r2.A0G(A0E);
                    }
                }
                C184668mM c184668mM = op1.A03;
                if (c184668mM != null && (c184668mM.A00 != null || c184668mM.A01 != null || c184668mM.A04 != null || c184668mM.A05 != null || c184668mM.A06 != null || c184668mM.A07 != null || c184668mM.A02 != null || c184668mM.A03 != null)) {
                    C51605OwB c51605OwB = new C51605OwB();
                    Integer num = c184668mM.A05;
                    c51605OwB.A06("root_view_width", num != null ? C18O.A0b(num) : null);
                    Integer num2 = c184668mM.A04;
                    c51605OwB.A06("root_view_height", num2 != null ? C18O.A0b(num2) : null);
                    Integer num3 = c184668mM.A07;
                    c51605OwB.A06(C18M.A00(22), num3 != null ? C18O.A0b(num3) : null);
                    Integer num4 = c184668mM.A06;
                    c51605OwB.A06(C18M.A00(34), num4 != null ? C18O.A0b(num4) : null);
                    Integer num5 = c184668mM.A01;
                    c51605OwB.A06(AbstractC22351AkC.A00(503), num5 != null ? C18O.A0b(num5) : null);
                    Integer num6 = c184668mM.A00;
                    c51605OwB.A06(AbstractC22351AkC.A00(502), num6 != null ? C18O.A0b(num6) : null);
                    Integer num7 = c184668mM.A03;
                    c51605OwB.A06("content_max_visible_width", num7 != null ? C18O.A0b(num7) : null);
                    Integer num8 = c184668mM.A02;
                    c51605OwB.A06("content_max_visible_height", num8 != null ? C18O.A0b(num8) : null);
                    r2.A09(c51605OwB, "view_metadata");
                }
                if (p11 != null && (p1g = p11.A01) != null && (str2 = p1g.A03) != null) {
                    C51594Ow0 c51594Ow0 = new C51594Ow0();
                    c51594Ow0.A07("nav_chain", str2);
                    if (p11.A03) {
                        AbstractC09640Lv c51596Ow2 = new C51596Ow2();
                        P1G p1g2 = p11.A01;
                        C23946BRx c23946BRx = p11.A00;
                        List<C55832eW> list2 = p11.A02;
                        c51596Ow2.A06("visible_ts", (Long) c23946BRx.A02);
                        c51596Ow2.A06("invisible_ts", (Long) c23946BRx.A01);
                        c51596Ow2.A07("input_module", c23946BRx.A03);
                        c51596Ow2.A06("retrieval_timestamp", Long.valueOf(c23946BRx.A00));
                        if (p1g2 != null) {
                            Integer num9 = p1g2.A01;
                            c51596Ow2.A06("chain_index", num9 != null ? C18O.A0b(num9) : null);
                            switch (p1g2.A02.intValue()) {
                                case 1:
                                    str3 = "latest_chain_updated_long_b4_invisible";
                                    break;
                                case 2:
                                    str3 = "non_latest_chain_updated_long_b4_invisible";
                                    break;
                                case 3:
                                    str3 = "latest_chain";
                                    break;
                                default:
                                    str3 = "module_match";
                                    break;
                            }
                            c51596Ow2.A07("chainSelectionReason", str3);
                            c51596Ow2.A06("overlapped_duration", Long.valueOf(p1g2.A00));
                        }
                        if (!list2.isEmpty()) {
                            ArrayList arrayListA1S11 = AnonymousClass177.A1S(list2);
                            for (C55832eW c55832eW : list2) {
                                C51595Ow1 c51595Ow1 = new C51595Ow1();
                                c51595Ow1.A07("chain", c55832eW.A04);
                                c51595Ow1.A07("module", c55832eW.A03);
                                c51595Ow1.A06(AbstractC93724aA.A00(1673), Long.valueOf(c55832eW.A01));
                                c51595Ow1.A06("ended_time", Long.valueOf(c55832eW.A00));
                                arrayListA1S11.add(c51595Ow1);
                            }
                            c51596Ow2.A08("cached_chains", arrayListA1S11);
                        }
                        c51594Ow0.A02(c51596Ow2, "nav_chain_debug_data");
                    }
                    r2.A09(c51594Ow0, "managed_fields");
                }
                r2.A0C("entity_id", op12.A04);
                r2.A09(abstractC09640Lv, AbstractC93724aA.A00(1122));
                r2.A09(abstractC09640Lv2, AbstractC93724aA.A00(1564));
                r2.A09(c51602Ow8, "payload");
                r2.A08(enumC135576Xf, "purpose");
                r2.Beo();
            }
        }
    }
}
