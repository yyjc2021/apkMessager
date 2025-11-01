package p000X;

import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.rsys.metaaivoicestate.api.gen.SummarizeUnreadToolData;
import com.facebook.rsys.metaaivoicestate.api.gen.UnreadMessage;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: X.Kbi */
/* loaded from: classes8.dex */
public final class C43255Kbi implements InterfaceC17470kT {

    /* renamed from: $t */
    public final int f2484$t;
    public final Object A00;
    public final String A01;
    public final String A02;

    public C43255Kbi(Object obj, String str, String str2, int i) {
        this.f2484$t = i;
        this.A00 = obj;
        this.A02 = str;
        this.A01 = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x021a A[PHI: r16
      0x021a: PHI (r16v1 boolean) = (r16v0 boolean), (r16v3 boolean), (r16v3 boolean), (r16v3 boolean) binds: [B:134:0x0107, B:143:0x0141, B:145:0x0150, B:147:0x0156] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        InterfaceC60214UDw interfaceC60214UDwA01;
        Object obj3;
        Object value;
        EnumC39956Ixd enumC39956Ixd;
        InterfaceC60214UDw interfaceC60214UDwA012;
        Integer num;
        EnumC39985IyA enumC39985IyA;
        InterfaceC44684L1s interfaceC44684L1s;
        Object objA0h;
        InterfaceC44684L1s interfaceC44684L1s2;
        Object objA0h2;
        C25860CHg c25860CHg;
        InterfaceC50532OXf interfaceC50532OXf;
        Object obj4;
        switch (this.f2484$t) {
            case 0:
                List<BQD> list = (List) obj;
                ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                for (BQD bqd : list) {
                    arrayListA1R.add(new UnreadMessage(bqd.A05, bqd.A03, bqd.A04, bqd.A00));
                }
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                AbstractC12100Xa.A14(arrayListA1R, arrayListA0t);
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) this.A00;
                AbstractC42681u7.A02(null, null, new C22416AlG(new SummarizeUnreadToolData(this.A02, this.A01, arrayListA0t), metaAiRsysSdkRealTimeSession, null, 16), metaAiRsysSdkRealTimeSession.A0K, 3);
                break;
            case 1:
                C42021Jtx c42021Jtx = (C42021Jtx) this.A00;
                C42021Jtx.A07(c42021Jtx, this.A02, new HK8(obj, c42021Jtx, this.A01, 29));
                break;
            default:
                JGU jgu = (JGU) obj;
                boolean z = jgu instanceof C39433Iox;
                C27550CxI c27550CxI = (C27550CxI) this.A00;
                ((C40907JXk) c27550CxI.A02.getValue()).A00(921185940, z ? "fetch_search_characters_failed" : "fetch_search_characters_success");
                if (!(jgu instanceof C25860CHg) || (c25860CHg = (C25860CHg) jgu) == null || (interfaceC50532OXf = (InterfaceC50532OXf) c25860CHg.A00) == null || (obj4 = (InterfaceC44687L1v) interfaceC50532OXf.BAr()) == null) {
                    obj2 = null;
                } else {
                    Object obj5 = (InterfaceC44686L1u) ((HT4) obj4).A0L(735865333, C38151I9o.class, 185518930);
                    obj2 = obj5;
                    if (obj5 != null) {
                        Object obj6 = (InterfaceC44685L1t) ((HT4) obj5).A0L(-523389931, C38150I9n.class, 1840134457);
                        obj2 = obj5;
                        if (obj6 != null) {
                            ImmutableList immutableListA0b = ((HT4) obj6).A0b(-1846515888, C38148I9l.class);
                            ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0b);
                            Iterator<E> it = immutableListA0b.iterator();
                            while (it.hasNext()) {
                                Object obj7 = (InterfaceC44682L1q) ((HT4) ((InterfaceC44683L1r) it.next())).A0T(C38147I9k.class, 2050163203);
                                if (obj7 != null) {
                                    arrayListA0y.add(AbstractC165607oQ.A0H((HT4) obj7, IA9.class, -1409495869, 1197996566));
                                }
                            }
                            interfaceC60214UDwA01 = TSj.A01(arrayListA0y);
                            obj3 = obj5;
                            obj2 = obj5;
                            if (interfaceC60214UDwA01 == null) {
                            }
                            boolean zA1V = false;
                            if (obj3 == null) {
                                HT4 ht4 = (HT4) obj3;
                                Object obj8 = (InterfaceC44685L1t) ht4.A0L(-523389931, C38150I9n.class, 1840134457);
                                if (obj8 != null && (interfaceC44684L1s2 = (InterfaceC44684L1s) ((HT4) obj8).A0S(C38149I9m.class, -1380396964)) != null && (objA0h2 = AbstractC36439HSu.A0h(interfaceC44684L1s2)) != null) {
                                    zA1V = AbstractC165627oS.A1V(AbstractC22353AkE.A1Y((TreeJNI) objA0h2) ? 1 : 0);
                                }
                                Object obj9 = (InterfaceC44685L1t) ht4.A0L(-523389931, C38150I9n.class, 1840134457);
                                String strA0t = (obj9 == null || (interfaceC44684L1s = (InterfaceC44684L1s) ((HT4) obj9).A0S(C38149I9m.class, -1380396964)) == null || (objA0h = AbstractC36439HSu.A0h(interfaceC44684L1s)) == null) ? null : ((HT4) objA0h).A0t(-77796550);
                                C0WC c0wc = c27550CxI.A06;
                                String str = this.A01;
                                String str2 = this.A02;
                                do {
                                    value = c0wc.getValue();
                                    enumC39956Ixd = interfaceC60214UDwA01.isEmpty() ? EnumC39956Ixd.A02 : EnumC39956Ixd.A09;
                                    if (strA0t == null) {
                                        interfaceC60214UDwA012 = interfaceC60214UDwA01;
                                    } else {
                                        InterfaceC60216UDy interfaceC60216UDy = ((C41909JrY) c0wc.getValue()).A05;
                                        int iA00 = C03S.A00(AnonymousClass177.A1Q(interfaceC60216UDy, 10));
                                        if (iA00 < 16) {
                                            iA00 = 16;
                                        }
                                        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(iA00);
                                        for (Object obj10 : interfaceC60216UDy) {
                                            linkedHashMapA0s.put(AbstractC36435HSq.A1J((L2E) obj10), obj10);
                                        }
                                        LinkedHashMap linkedHashMapA04 = C05A.A04(linkedHashMapA0s);
                                        int iA002 = C03S.A00(AnonymousClass177.A1Q(interfaceC60214UDwA01, 10));
                                        if (iA002 < 16) {
                                            iA002 = 16;
                                        }
                                        LinkedHashMap linkedHashMapA0s2 = AbstractC22352AkD.A0s(iA002);
                                        for (Object obj11 : interfaceC60214UDwA01) {
                                            linkedHashMapA0s2.put(AbstractC36435HSq.A1J((L2E) obj11), obj11);
                                        }
                                        linkedHashMapA04.putAll(linkedHashMapA0s2);
                                        interfaceC60214UDwA012 = TSj.A01(linkedHashMapA04.values());
                                    }
                                    if (obj3 == null || (enumC39985IyA = (EnumC39985IyA) ((HT4) obj3).A0h(EnumC39985IyA.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -168137647)) == null) {
                                        num = null;
                                    } else {
                                        int iOrdinal = enumC39985IyA.ordinal();
                                        if (iOrdinal == 1) {
                                            num = C0RG.A0C;
                                        } else if (iOrdinal == 2) {
                                            num = C0RG.A0N;
                                        }
                                    }
                                } while (!c0wc.AH4(value, new C41909JrY(enumC39956Ixd, num, str, str2, strA0t, interfaceC60214UDwA012, zA1V)));
                            }
                        }
                    }
                }
                interfaceC60214UDwA01 = U5H.A01;
                obj3 = obj2;
                boolean zA1V2 = false;
                if (obj3 == null) {
                }
                break;
        }
        return C0Es.A00;
    }
}
