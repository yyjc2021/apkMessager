package p000X;

import com.facebook.hyperthrift.HyperThriftBase;
import com.facebook.logginginfra.falco.Checksum;
import com.facebook.logginginfra.falco.Identity;
import com.facebook.logginginfra.falco.SetQPLConfigDirective;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.4VP */
/* loaded from: classes3.dex */
public final class C4VP {
    public C1FT A00;

    public static int A00(HyperThriftBase hyperThriftBase) {
        Number number = (Number) hyperThriftBase.A00(0);
        AnonymousClass066.A00(number);
        return number.intValue();
    }

    public static Integer A01(Long l) {
        long jLongValue = l.longValue();
        if (jLongValue == 0) {
            return C0RG.A00;
        }
        if (jLongValue == 1) {
            return C0RG.A01;
        }
        if (jLongValue == 2) {
            return C0RG.A0C;
        }
        if (jLongValue == 4) {
            return C0RG.A0N;
        }
        if (jLongValue == 8) {
            return C0RG.A0Y;
        }
        if (jLongValue == 16) {
            return C0RG.A0j;
        }
        if (jLongValue == 32) {
            return C0RG.A0u;
        }
        if (jLongValue == 64) {
            return C0RG.A15;
        }
        if (jLongValue == 128) {
            return C0RG.A1G;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:227:0x01d0 A[Catch: NullPointerException -> 0x02d1, TryCatch #0 {NullPointerException -> 0x02d1, blocks: (B:162:0x001d, B:163:0x002b, B:165:0x0031, B:166:0x0055, B:167:0x006a, B:169:0x0072, B:171:0x0085, B:172:0x0089, B:174:0x008f, B:175:0x0099, B:176:0x009d, B:177:0x00b9, B:179:0x00bf, B:181:0x00dc, B:182:0x00e0, B:184:0x00e6, B:185:0x00f6, B:186:0x00ff, B:188:0x0105, B:190:0x0116, B:192:0x0120, B:193:0x0128, B:195:0x0131, B:196:0x0139, B:203:0x0152, B:210:0x0168, B:206:0x0158, B:207:0x015d, B:209:0x0160, B:199:0x0142, B:200:0x0147, B:202:0x014a, B:212:0x0170, B:214:0x0189, B:215:0x0191, B:217:0x0197, B:219:0x01a8, B:221:0x01b0, B:224:0x01c5, B:231:0x01ef, B:227:0x01d0, B:228:0x01d6, B:230:0x01de, B:232:0x01f6, B:235:0x01ff, B:237:0x020f, B:239:0x0217, B:241:0x021f, B:242:0x0223, B:244:0x0229, B:246:0x0235, B:248:0x023e, B:249:0x0243, B:250:0x024d, B:251:0x0256, B:252:0x0259, B:253:0x0261, B:255:0x0267, B:257:0x027a, B:259:0x0282, B:261:0x028b, B:262:0x0294, B:266:0x02ae, B:267:0x02b6), top: B:271:0x001d }] */
    /* JADX WARN: Type inference failed for: r1v10, types: [X.4Vs, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v13, types: [X.4Vr, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C4VL A02(SetQPLConfigDirective setQPLConfigDirective) {
        List list;
        Object c4Vq;
        Number number;
        ?? c4Vs;
        LinkedHashMap linkedHashMapA10;
        LinkedHashMap linkedHashMapA102;
        HyperThriftBase hyperThriftBaseA09 = AbstractC76803hP.A09(setQPLConfigDirective, 0);
        List<HyperThriftBase> listEmptyList = (List) setQPLConfigDirective.A00(1);
        if (listEmptyList == null) {
            listEmptyList = Collections.emptyList();
        }
        List<HyperThriftBase> list2 = (List) setQPLConfigDirective.A00(2);
        try {
            C1JI c1ji = new C1JI();
            C1LP c1lp = new C1LP();
            for (HyperThriftBase hyperThriftBase : listEmptyList) {
                int iA00 = A00(hyperThriftBase);
                Number number2 = (Number) hyperThriftBase.A00(1);
                AnonymousClass066.A00(number2);
                int iIntValue = number2.intValue();
                Object objA00 = hyperThriftBase.A00(2);
                c1ji.put(iA00, iIntValue);
                c1lp.put(iA00, objA00);
            }
            C92094Sh c92094Sh = new C92094Sh();
            c92094Sh.A00 = c1ji;
            c92094Sh.A01 = c1lp;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C1HX c1hx = new C1HX();
            Iterator it = listEmptyList.iterator();
            while (true) {
                long jA07 = 0;
                if (!it.hasNext()) {
                    break;
                }
                HyperThriftBase hyperThriftBase2 = (HyperThriftBase) it.next();
                int iA002 = A00(hyperThriftBase2);
                List list3 = (List) hyperThriftBase2.A00(3);
                if (list3 != null) {
                    Iterator it2 = list3.iterator();
                    while (it2.hasNext()) {
                        jA07 |= AnonymousClass001.A07(it2.next());
                    }
                    c1hx.put(iA002, jA07);
                }
            }
            C92404Tt c92404Tt = new C92404Tt();
            c92404Tt.A00 = c1hx;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C92054Sd c92054Sd = new C92054Sd();
            c92054Sd.A00 = new C1LP();
            for (HyperThriftBase hyperThriftBase3 : listEmptyList) {
                int iA003 = A00(hyperThriftBase3);
                C50301OKw c50301OKw = new C50301OKw();
                c92054Sd.A00.put(iA003, c50301OKw);
                Map map = (Map) hyperThriftBase3.A00(6);
                if (map != null) {
                    Iterator itA12 = AnonymousClass001.A12(map);
                    while (itA12.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                        c50301OKw.put(entryA13.getKey(), entryA13.getValue());
                    }
                }
            }
            C1LP c1lp2 = new C1LP();
            for (HyperThriftBase hyperThriftBase4 : listEmptyList) {
                int iA004 = A00(hyperThriftBase4);
                HyperThriftBase hyperThriftBaseA092 = AbstractC76803hP.A09(hyperThriftBase4, 4);
                if (hyperThriftBaseA092 != null) {
                    List list4 = (List) hyperThriftBaseA092.A00(0);
                    String[] strArr = list4 != null ? (String[]) list4.toArray(new String[0]) : null;
                    List list5 = (List) hyperThriftBaseA092.A00(1);
                    String[] strArr2 = list5 != null ? (String[]) list5.toArray(new String[0]) : null;
                    C4U1 c4u1 = new C4U1();
                    if (strArr == null) {
                        linkedHashMapA10 = null;
                    } else {
                        linkedHashMapA10 = C18N.A10();
                        for (int i = 0; i < strArr.length; i++) {
                            AnonymousClass001.A1E(strArr[i], linkedHashMapA10, i);
                        }
                    }
                    c4u1.A00 = linkedHashMapA10;
                    if (strArr2 == null) {
                        linkedHashMapA102 = null;
                    } else {
                        linkedHashMapA102 = C18N.A10();
                        for (int i2 = 0; i2 < strArr2.length; i2++) {
                            AnonymousClass001.A1E(strArr2[i2], linkedHashMapA102, i2);
                        }
                    }
                    c4u1.A01 = linkedHashMapA102;
                    c1lp2.put(iA004, c4u1);
                }
            }
            c1lp2.A00 = true;
            c1lp2.size();
            C92864Wx c92864Wx = new C92864Wx();
            c92864Wx.A00 = c1lp2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C1LP c1lp3 = new C1LP();
            if (list2 != null) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (HyperThriftBase hyperThriftBase5 : list2) {
                    HyperThriftBase hyperThriftBaseA093 = AbstractC76803hP.A09(hyperThriftBase5, 1);
                    HyperThriftBase hyperThriftBaseA094 = AbstractC76803hP.A09(hyperThriftBase5, 0);
                    if (hyperThriftBaseA094 != null) {
                        Long l = (Long) hyperThriftBaseA094.A00(0);
                        if (l != null) {
                            Integer numA01 = A01(l);
                            Integer numA012 = A01(Long.valueOf(l.longValue() << 1));
                            if (numA01 == null || numA012 == null) {
                                c4Vs = new C4Vq();
                            } else {
                                c4Vs = new C4Vr();
                                c4Vs.A00 = numA012;
                            }
                        }
                    } else if (hyperThriftBaseA093 != null && (number = (Number) hyperThriftBaseA093.A00(0)) != null) {
                        int iIntValue2 = number.intValue();
                        c4Vs = new C4Vs();
                        c4Vs.A00 = iIntValue2;
                        c4Vs.A01 = AnonymousClass001.A0t();
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0t.add(c4Vs);
                }
                int size = list2.size();
                for (int i3 = 0; i3 < size; i3++) {
                    HyperThriftBase hyperThriftBase6 = (HyperThriftBase) list2.get(i3);
                    InterfaceC93244Yk interfaceC93244Yk = (InterfaceC93244Yk) arrayListA0t.get(i3);
                    if (interfaceC93244Yk instanceof C4Vs) {
                        C4Vs c4Vs2 = (C4Vs) interfaceC93244Yk;
                        HyperThriftBase hyperThriftBaseA095 = AbstractC76803hP.A09(hyperThriftBase6, 1);
                        if (hyperThriftBaseA095 != null && (list = (List) hyperThriftBaseA095.A00(1)) != null) {
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                long jA072 = AnonymousClass001.A07(it3.next());
                                if (jA072 < 0 || jA072 >= arrayListA0t.size()) {
                                    c4Vq = new C4Vq();
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                } else {
                                    c4Vq = arrayListA0t.get((int) jA072);
                                }
                                C24750yX.A0G(c4Vq, 0);
                                c4Vs2.A01.add(c4Vq);
                            }
                        }
                    }
                }
                List listA0m = AbstractC12100Xa.A0m(arrayListA0t);
                for (HyperThriftBase hyperThriftBase7 : listEmptyList) {
                    int iA005 = A00(hyperThriftBase7);
                    Number number3 = (Number) hyperThriftBase7.A00(5);
                    if (number3 != null) {
                        long jLongValue = number3.longValue();
                        if (jLongValue >= 0 && jLongValue < listA0m.size()) {
                            c1lp3.put(iA005, listA0m.get((int) jLongValue));
                        }
                    }
                }
            }
            C92044Sc c92044Sc = new C92044Sc();
            c92044Sc.A00 = c1lp3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Checksum checksum = (Checksum) setQPLConfigDirective.A00(3);
            AnonymousClass066.A00(checksum);
            Identity identity = hyperThriftBaseA09 != null ? (Identity) hyperThriftBaseA09.A00(3) : null;
            C4VL c4vl = new C4VL();
            c4vl.A01 = identity;
            c4vl.A04 = c92094Sh;
            c4vl.A03 = c92404Tt;
            c4vl.A05 = c92054Sd;
            c4vl.A06 = c92864Wx;
            c4vl.A02 = c92044Sc;
            c4vl.A00 = checksum;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c4vl;
        } catch (NullPointerException unused) {
            return null;
        }
    }
}
