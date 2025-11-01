package p000X;

import android.util.JsonReader;
import android.util.Pair;
import com.instagram.common.bloks.payload.BloksComponentQueryResources;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hfk */
/* loaded from: classes8.dex */
public final class C36934Hfk {
    public final /* synthetic */ C36734HcM A00;
    public final /* synthetic */ C39360Inh A01;
    public final /* synthetic */ AbstractC36875Hek A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ Map A04;
    public final /* synthetic */ Map A05;
    public final /* synthetic */ Executor A06;
    public final /* synthetic */ Function1 A07;
    public final /* synthetic */ Function1 A08;
    public final /* synthetic */ boolean A09;

    public C36934Hfk(C36734HcM c36734HcM, C39360Inh c39360Inh, AbstractC36875Hek abstractC36875Hek, String str, Map map, Map map2, Executor executor, Function1 function1, Function1 function12, boolean z) {
        this.A01 = c39360Inh;
        this.A00 = c36734HcM;
        this.A04 = map;
        this.A03 = str;
        this.A09 = z;
        this.A02 = abstractC36875Hek;
        this.A08 = function1;
        this.A05 = map2;
        this.A07 = function12;
        this.A06 = executor;
    }

    public static final C03R A00(L00 l00, C40312J9h c40312J9h) {
        C03R c03rA17;
        Pair pair;
        try {
            AbstractC36436HSr.A1W("ComponentQueryParser", "ComponentQueryParser.parseBatched");
            long jCurrentMonotonicTimestamp = l00.currentMonotonicTimestamp();
            try {
                pair = c40312J9h.A00;
            } catch (Exception e) {
                AbstractC36971HgL.A03("ComponentQueryParser", e);
                c03rA17 = C18N.A17(null, new C39365Inm());
            }
            if (pair == null) {
                throw AnonymousClass001.A0L("Got unexpected null when expecting BloksBatchedComponentQueryParseResult");
            }
            JA6 ja6 = c40312J9h.A01;
            Map map = ja6.A02;
            String str = (String) pair.first;
            C36935Hfl c36935Hfl = (C36935Hfl) pair.second;
            C24750yX.A0F(c36935Hfl);
            C36924Hfa c36924HfaA00 = AbstractC36937Hfn.A00(c36935Hfl, c40312J9h.A02);
            String str2 = ja6.A01;
            Map map2 = ja6.A03;
            C24750yX.A0F(str);
            BloksComponentQueryResources bloksComponentQueryResources = ja6.A00;
            C24750yX.A0J(str2, map);
            C24750yX.A0G(str, 5);
            JZU jzu = new JZU();
            jzu.A00 = c36924HfaA00;
            jzu.A02 = str2;
            jzu.A04 = map;
            jzu.A05 = map2;
            jzu.A03 = str;
            jzu.A01 = bloksComponentQueryResources;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C36930Hfg c36930Hfg = new C36930Hfg(C24750yX.A07(jzu));
            long jCurrentMonotonicTimestamp2 = l00.currentMonotonicTimestamp();
            C39359Ing c39359Ing = new C39359Ing("component_query_parser");
            c39359Ing.A02("parse_start", jCurrentMonotonicTimestamp);
            c03rA17 = AbstractC36874Hej.A01(c39359Ing, c36930Hfg, jCurrentMonotonicTimestamp2);
            return c03rA17;
        } finally {
            AbstractC40851qU.A00();
        }
    }

    public void A01(C36884Het c36884Het, String str, List list, List list2) {
        C03R c03rA17;
        String str2;
        C36935Hfl c36935Hfl;
        String strA0f;
        C36876Hel c36876Hel;
        JA6 ja6;
        boolean z;
        C03R c03r;
        C40312J9h c40312J9h;
        C39360Inh c39360Inh = this.A01;
        C36734HcM c36734HcM = this.A00;
        L00 l00 = c36734HcM.A01;
        c39360Inh.A02("request_end", l00.currentMonotonicTimestamp());
        C36884Het c36884HetA00 = AbstractC36920HfU.A00(c36884Het, new C39364Inl(C05A.A0A(c39360Inh.A02), C05A.A0A(c39360Inh.A01)));
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (list2 != null) {
            Function1 function1 = this.A08;
            AbstractC36875Hek abstractC36875Hek = this.A02;
            Map map = this.A05;
            Map map2 = this.A04;
            String str3 = this.A03;
            boolean z2 = this.A09;
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                JAY jay = (JAY) it.next();
                if (function1 != null) {
                    List list3 = jay.A04;
                    if (!list3.isEmpty()) {
                        function1.invoke(list3);
                    }
                }
                J9A j9a = jay.A01;
                C24750yX.A0G(j9a, 0);
                boolean z3 = j9a.A01;
                boolean z4 = j9a.A00;
                Integer num = z3 ? z4 ? C0RG.A0C : C0RG.A01 : z4 ? C0RG.A00 : null;
                JA6 ja62 = jay.A00;
                Map map3 = ja62.A03;
                String str4 = ja62.A01;
                if (map3 != null) {
                    C24750yX.A0G(str4, 1);
                    c36876Hel = new C36876Hel(LEF.A03, new C36878Hen(600L), str4, map3);
                } else {
                    c36876Hel = new C36876Hel(abstractC36875Hek.A00, abstractC36875Hek.A01, str4, C36734HcM.A00(abstractC36875Hek instanceof C36880Hep ? ((C36880Hep) abstractC36875Hek).A04 : ((C36876Hel) abstractC36875Hek).A01, ja62.A02));
                }
                C36724HcC c36724HcC = c36734HcM.A00;
                String strA00 = AbstractC36877Hem.A00(c36724HcC, c36876Hel);
                if (num != null && AbstractC36918HfS.A01(num) && (c40312J9h = jay.A02) != null) {
                    boolean z5 = j9a.A01;
                    if (!z5) {
                        map.put(str4, new LEE(c36724HcC, str4, c36876Hel.A00));
                    }
                    C03R c03rA00 = A00(l00, c40312J9h);
                    arrayListA0t.addAll(C36734HcM.A01(c36734HcM, c36884HetA00, abstractC36875Hek, C0RG.A00, jay.A03, c03rA00, z5));
                    C03R c03r2 = (C03R) map2.get(strA00);
                    if (c03r2 == null || ((Boolean) c03r2.first).booleanValue() != z5) {
                        map2.put(strA00, new C03R(Boolean.valueOf(z5), c03rA00));
                    }
                }
                C03R c03r3 = jay.A05;
                String str5 = (String) c03r3.first;
                List list4 = (List) c03r3.second;
                C40312J9h c40312J9h2 = jay.A02;
                if (c40312J9h2 == null && (z = j9a.A01) && ((c03r = (C03R) map2.get(strA00)) == null || ((Boolean) c03r.first).booleanValue() != z)) {
                    C03R c03r4 = (C03R) map2.get(strA00);
                    if (c03r4 != null) {
                        map2.put(strA00, new C03R(Boolean.valueOf(z), c03r4.second));
                        C36734HcM.A01(c36734HcM, c36884HetA00, abstractC36875Hek, C0RG.A00, jay.A03, (C03R) c03r4.second, true);
                    }
                    arrayListA0t.add(new C39367Ino(new C39365Inm(), str3));
                    map.remove(str4);
                }
                if (num != null && AbstractC36918HfS.A00(num) && z2) {
                    C36734HcM.A02(null, c36734HcM, c36876Hel, new C36926Hfc(str5, list4), (c40312J9h2 == null || (ja6 = c40312J9h2.A01) == null) ? null : ja6.A00, C0RG.A01, jay.A03, j9a.A01);
                }
            }
            C03R c03r5 = (C03R) map2.get(str3);
            if (c03r5 != null && AnonymousClass001.A1U(c03r5.first)) {
                c36734HcM.A03.remove(str3);
            }
        } else {
            Integer num2 = this.A09 ? C0RG.A0C : C0RG.A00;
            AbstractC36875Hek abstractC36875Hek2 = this.A02;
            if (str == null || str.length() == 0) {
                AbstractC36971HgL.A02("Expected a valid component query response but found empty", "ComponentQueryParser");
                c03rA17 = C18N.A17(null, new C39365Inm());
            } else {
                try {
                    AbstractC36436HSr.A1W("ComponentQueryParser", "ComponentQueryParser.parseBatched");
                    long jCurrentMonotonicTimestamp = l00.currentMonotonicTimestamp();
                    try {
                        JsonReader jsonReader = new JsonReader(new StringReader(str));
                        try {
                            C36524HXb c36524HXb = new C36524HXb(jsonReader);
                            c36524HXb.BlV();
                            ArrayList arrayList = null;
                            Integer num3 = c36524HXb.A01;
                            Integer num4 = C0RG.A0C;
                            if (num3 != num4) {
                                c36524HXb.DB9();
                            } else {
                                while (true) {
                                    Integer numBlV = c36524HXb.BlV();
                                    Integer num5 = C0RG.A0N;
                                    if (numBlV == num5) {
                                        break;
                                    }
                                    String str6 = c36524HXb.A02;
                                    boolean z6 = AbstractC36527HXe.A00(str6) >= 32;
                                    c36524HXb.BlV();
                                    if (!z6 && "component_query_responses".equals(str6)) {
                                        if (c36524HXb.A01 == C0RG.A00) {
                                            arrayList = new ArrayList();
                                            while (c36524HXb.BlV() != C0RG.A01) {
                                                JT3 jt3 = new JT3();
                                                if (c36524HXb.A01 != num4) {
                                                    c36524HXb.DB9();
                                                } else {
                                                    while (c36524HXb.BlV() != num5) {
                                                        String str7 = c36524HXb.A02;
                                                        boolean z7 = AbstractC36527HXe.A00(str7) >= 32;
                                                        c36524HXb.BlV();
                                                        if (!z7) {
                                                            if ("app_id".equals(str7)) {
                                                                S1C s1c = c36524HXb.A00;
                                                                jt3.A02 = s1c.BZc() ? null : s1c.DDh();
                                                            } else if ("consumed_params".equals(str7)) {
                                                                jt3.A03 = HXj.A01(c36524HXb);
                                                            } else if ("payload".equals(str7)) {
                                                                jt3.A00 = C36935Hfl.A00(c36524HXb);
                                                            } else if ("resources".equals(str7)) {
                                                                jt3.A01 = JGE.A00(c36524HXb);
                                                            }
                                                        }
                                                        c36524HXb.DB9();
                                                    }
                                                    arrayList.add(jt3);
                                                }
                                            }
                                        } else {
                                            arrayList = null;
                                        }
                                    }
                                    c36524HXb.DB9();
                                }
                                if (arrayList != null) {
                                    long jCurrentMonotonicTimestamp2 = l00.currentMonotonicTimestamp();
                                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                    Iterator it2 = arrayList.iterator();
                                    while (it2.hasNext()) {
                                        JT3 jt32 = (JT3) it2.next();
                                        Pair pair = jt32.A00;
                                        if (pair != null) {
                                            str2 = (String) pair.first;
                                            c36935Hfl = (C36935Hfl) pair.second;
                                        } else {
                                            str2 = null;
                                            c36935Hfl = null;
                                        }
                                        String str8 = jt32.A02;
                                        Map map4 = jt32.A03;
                                        if (str2 == null || c36935Hfl == null) {
                                            strA0f = "Got null payload in multi component response";
                                            AbstractC36971HgL.A02(strA0f, "ComponentQueryParser");
                                        } else if (str8 == null || map4 == null) {
                                            StringBuilder sbA0k = AnonymousClass001.A0k();
                                            sbA0k.append("Unexpected null in metadata: {appId: ");
                                            sbA0k.append(str8);
                                            sbA0k.append("}, {consumed_params: ");
                                            sbA0k.append(map4);
                                            strA0f = AnonymousClass001.A0f(sbA0k);
                                            AbstractC36971HgL.A02(strA0f, "ComponentQueryParser");
                                        } else {
                                            arrayListA0t2.add(new JZU(AbstractC36937Hfn.A00(c36935Hfl, list), jt32.A01, str8, str2, map4));
                                        }
                                    }
                                    C36930Hfg c36930Hfg = new C36930Hfg(arrayListA0t2);
                                    long jCurrentMonotonicTimestamp3 = l00.currentMonotonicTimestamp();
                                    C39359Ing c39359Ing = new C39359Ing("component_query_parser");
                                    c39359Ing.A02("parse_start", jCurrentMonotonicTimestamp);
                                    c39359Ing.A02("json_parse_start", jCurrentMonotonicTimestamp);
                                    c39359Ing.A02("json_parse_end", jCurrentMonotonicTimestamp2);
                                    c03rA17 = AbstractC36874Hej.A01(c39359Ing, c36930Hfg, jCurrentMonotonicTimestamp3);
                                    jsonReader.close();
                                }
                            }
                            AbstractC36971HgL.A02("Expected a valid set of batched component responses but found none", "ComponentQueryParser");
                            c03rA17 = C18N.A17(null, new C39365Inm());
                            jsonReader.close();
                        } finally {
                        }
                    } catch (Exception e) {
                        AbstractC36971HgL.A03("ComponentQueryParser", e);
                        c03rA17 = C18N.A17(null, new C39365Inm());
                    }
                    AbstractC40851qU.A00();
                } finally {
                    AbstractC40851qU.A00();
                }
            }
            arrayListA0t.addAll(C36734HcM.A01(c36734HcM, c36884HetA00, abstractC36875Hek2, num2, null, c03rA17, true));
            c36734HcM.A03.remove(this.A03);
        }
        Function1 function12 = this.A07;
        Iterator it3 = arrayListA0t.iterator();
        while (it3.hasNext()) {
            function12.invoke(it3.next());
        }
    }

    public void A02(C36884Het c36884Het, Throwable th) {
        C24750yX.A0G(th, 0);
        Iterator itA0u = C18O.A0u(this.A05);
        while (itA0u.hasNext()) {
            this.A00.A02.A00(this.A02).A03((LEE) itA0u.next(), C0RG.A0C);
        }
        C36734HcM c36734HcM = this.A00;
        Map map = c36734HcM.A03;
        String str = this.A03;
        Set set = (Set) map.get(str);
        if (set == null) {
            AbstractC36971HgL.A02("BloksComponentQueryFetcher", "Invalid state: Active queries have been cleaned up, but requests still in flight");
            return;
        }
        map.remove(str);
        AbstractC36875Hek abstractC36875Hek = this.A02;
        LEF lef = abstractC36875Hek.A00;
        LEF lef2 = LEF.A02;
        if (lef != lef2 && set.contains(lef2)) {
            String str2 = abstractC36875Hek.A02;
            Map map2 = abstractC36875Hek instanceof C36880Hep ? ((C36880Hep) abstractC36875Hek).A04 : ((C36876Hel) abstractC36875Hek).A01;
            c36734HcM.A03(new C36880Hep(lef2, abstractC36875Hek.A01, str2, map2, map2.keySet()), str, this.A06, this.A07, this.A08, this.A09);
            return;
        }
        Function1 function1 = this.A07;
        C39368Inp c39368Inp = new C39368Inp(c36884Het, str, true);
        c39368Inp.A01 = str;
        c39368Inp.A02 = th;
        c39368Inp.A00 = c36884Het;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(c39368Inp);
    }
}
