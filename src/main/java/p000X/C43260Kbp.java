package p000X;

import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.collect.ImmutableList;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kbp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43260Kbp implements InterfaceC17470kT {

    /* renamed from: $t */
    public final int f2489$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C43260Kbp(int i, Object obj, Object obj2, Object obj3) {
        this.f2489$t = i;
        this.A01 = obj3;
        this.A02 = obj2;
        this.A00 = obj;
    }

    public static void A00(String str, String str2, AbstractCollection abstractCollection, int i) {
        JZ7 jz7 = new JZ7(str, str2, false);
        C40305J9a c40305J9a = new C40305J9a();
        c40305J9a.A00 = i;
        c40305J9a.A01 = jz7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        abstractCollection.add(c40305J9a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:462:0x0b11, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02b6 A[PHI: r14
      0x02b6: PHI (r14v11 java.util.Map) = (r14v10 java.util.Map), (r14v14 java.util.Map), (r14v14 java.util.Map) binds: [B:77:0x01da, B:79:0x01ed, B:81:0x01ff] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x030f A[LOOP:5: B:126:0x0308->B:128:0x030f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03d2 A[PHI: r10
      0x03d2: PHI (r10v49 java.lang.String) = (r10v48 java.lang.String), (r10v54 java.lang.String) binds: [B:165:0x03ce, B:142:0x035e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0562  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x056c A[PHI: r10
      0x056c: PHI (r10v32 java.lang.String) = (r10v31 java.lang.String), (r10v37 java.lang.String) binds: [B:243:0x0569, B:221:0x050f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x06d5  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x06dd  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x06f7  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x06f9  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0703 A[PHI: r10
      0x0703: PHI (r10v17 java.lang.String) = (r10v16 java.lang.String), (r10v22 java.lang.String) binds: [B:320:0x0700, B:298:0x06a6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x078f  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x0ace A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:457:0x0af6 A[PHI: r6
      0x0af6: PHI (r6v25 int) = (r6v24 int), (r6v26 int) binds: [B:442:0x0aa6, B:444:0x0aa9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:487:0x0ba1  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x0c0b  */
    /* JADX WARN: Removed duplicated region for block: B:575:0x0324 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r14v4, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r14v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v6, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r14v7, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r14v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v9, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v34, types: [X.Kco] */
    /* JADX WARN: Type inference failed for: r1v63 */
    /* JADX WARN: Type inference failed for: r1v64 */
    /* JADX WARN: Type inference failed for: r2v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        C43260Kbp c43260Kbp;
        C43307Kcp c43307Kcp;
        Object obj2;
        C0AY c0ay;
        JGU jguA18;
        Object c41771JnH;
        C41771JnH c41771JnH2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        C41748Jmt c41748Jmt;
        Object obj7;
        EnumC40005IyU enumC40005IyU;
        Object obj8;
        Object obj9;
        String str;
        String strA00;
        String strA0t;
        Object obj10;
        Object obj11;
        Object obj12;
        Object obj13;
        Object obj14;
        Object c39564IrE;
        C43306Kco c43306KcoA01;
        int i;
        JGU jguA182;
        ?? A0y;
        String strA0p;
        boolean booleanValue;
        String strA0t2;
        String strA0t3;
        String strA0t4;
        Object obj15;
        Object obj16;
        Object obj17;
        L5W l5w;
        JGU jgu;
        InterfaceC17470kT interfaceC17470kT;
        C43306Kco c43306Kco;
        InterfaceC17470kT interfaceC17470kT2;
        C43307Kcp c43307Kcp2;
        Object objEmit;
        InterfaceC17470kT interfaceC17470kT3;
        int i2;
        ?? r1;
        InterfaceC17470kT interfaceC17470kT4;
        ?? r2;
        C43306Kco c43306Kco2;
        C43306Kco c43306KcoA012;
        JGU jguA183;
        ?? A0y2;
        String strA0p2;
        boolean booleanValue2;
        String strA0t5;
        String strA0t6;
        String strA0t7;
        Object obj18;
        Object obj19;
        Object obj20;
        InterfaceC44778L5i interfaceC44778L5i;
        JGU jguA184;
        Object c40948JZd;
        Map mapA0E;
        Set setA0x;
        String str2;
        int i3;
        List listA07;
        Iterator itA12;
        ArrayList arrayListA1S;
        Iterator it;
        String strA0p3;
        boolean booleanValue3;
        String strA0t8;
        String strA0t9;
        String strA0t10;
        Object obj21;
        Object obj22;
        Object obj23;
        Object obj24;
        String strA0t11;
        Object obj25;
        Object obj26;
        Object obj27;
        Object obj28;
        Object obj29;
        Object obj30;
        Object obj31;
        InterfaceC44788L5s interfaceC44788L5s;
        BTI bti;
        C39705ItX c39705ItX;
        String str3;
        C39705ItX c39705ItX2;
        String str4;
        Object obj32;
        Object obj33 = obj;
        switch (this.f2489$t) {
            case 0:
                if (C22712AqD.A02(34, interfaceC09350Kg)) {
                    c22712AqD = (C22712AqD) interfaceC09350Kg;
                    int i4 = c22712AqD.A00;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        c22712AqD.A00 = i4 - Integer.MIN_VALUE;
                    } else {
                        c22712AqD = new C22712AqD(this, interfaceC09350Kg, 34);
                    }
                }
                Object obj34 = c22712AqD.A04;
                C0AY c0ay2 = C0AY.A02;
                int i5 = c22712AqD.A00;
                if (i5 == 0) {
                    C0AX.A01(obj34);
                    InterfaceC880948m interfaceC880948m = (InterfaceC880948m) ((C03G) this.A02).element;
                    if (interfaceC880948m != null) {
                        interfaceC880948m.ADv(new C43296KcQ());
                        C22712AqD.A00(this, obj33, interfaceC880948m, c22712AqD, 1);
                        if (interfaceC880948m.Bcs(c22712AqD) == c0ay2) {
                            return c0ay2;
                        }
                    }
                    c43260Kbp = this;
                } else {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    obj33 = c22712AqD.A02;
                    c43260Kbp = (C43260Kbp) c22712AqD.A01;
                    C0AX.A01(obj34);
                }
                C03G c03g = (C03G) c43260Kbp.A02;
                C4D0 c4d0 = (C4D0) c43260Kbp.A00;
                c03g.element = AbstractC42681u7.A02(C0RG.A0N, null, new C43336Kdd(c4d0, obj33, c43260Kbp.A01, (InterfaceC09350Kg) null, 4), c4d0, 1);
                return C0Es.A00;
            case 1:
                if (C43307Kcp.A01(26, interfaceC09350Kg)) {
                    C43307Kcp c43307Kcp3 = (C43307Kcp) interfaceC09350Kg;
                    int i6 = c43307Kcp3.A00;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        c43307Kcp3.A00 = i6 - Integer.MIN_VALUE;
                        c43307Kcp = c43307Kcp3;
                    } else {
                        c43307Kcp = new C43307Kcp(this, interfaceC09350Kg, 26);
                    }
                    obj2 = c43307Kcp.A02;
                    c0ay = C0AY.A02;
                    int i7 = c43307Kcp.A00;
                    if (i7 != 0) {
                        if (i7 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    } else {
                        C0AX.A01(obj2);
                        InterfaceC17470kT interfaceC17470kT5 = (InterfaceC17470kT) this.A01;
                        JGU jgu2 = (JGU) obj33;
                        if (jgu2 instanceof C25860CHg) {
                            Object obj35 = (InterfaceC44662L0w) ((C25860CHg) jgu2).A00;
                            C40953JZi c40953JZi = (C40953JZi) this.A00;
                            Object obj36 = (InterfaceC44661L0v) ((HT4) obj35).A0L(709887109, C38126I8p.class, -1731660812);
                            Integer numValueOf = null;
                            if (obj36 == null || (obj3 = (InterfaceC44660L0u) ((HT4) obj36).A0L(-340323263, C38125I8o.class, -1896454009)) == null || (obj4 = (InterfaceC44659L0t) AbstractC12100Xa.A0X(AbstractC22354AkF.A0q((HT4) obj3, C38124I8n.class, 1096605427))) == null || (obj5 = (InterfaceC44658L0s) ((HT4) obj4).A0T(C38123I8m.class, -938253547)) == null || (obj6 = (InterfaceC44657L0r) ((HT4) obj5).A0L(201148275, C38122I8l.class, 1022361343)) == null) {
                                c41771JnH2 = new C41771JnH(null, null, null, null, null, null, null, null, false);
                            } else {
                                HT4 ht4 = (HT4) obj6;
                                C4GG c4ggA0m = ECI.A0m(ht4.A0c(2026178505, C38117I8g.class, -1899303013));
                                JZN jzn = null;
                                String strA0t12 = null;
                                while (c4ggA0m.hasNext()) {
                                    HT4 ht42 = (HT4) ((InterfaceC44652L0m) c4ggA0m.next());
                                    Object obj37 = (InterfaceC44649L0j) ht42.A0W(C38114I8d.class, 1975735, -1440957698, 555914222);
                                    if (obj37 != null && (obj14 = (InterfaceC44648L0i) ((HT4) obj37).A0L(951530617, C38113I8c.class, 410204556)) != null) {
                                        strA0t12 = ((HT4) obj14).A0t(246938863);
                                    }
                                    Object obj38 = (InterfaceC44651L0l) ht42.A0W(C38116I8f.class, -2124661867, -1225522258, 634946721);
                                    if (obj38 != null && (obj11 = (InterfaceC44650L0k) ((HT4) obj38).A0L(951530617, C38115I8e.class, 2048080517)) != null && (obj12 = (InterfaceC44665L0z) ((HT4) obj11).A0W(C38130I8t.class, -1578232127, -796264315, -829205413)) != null && (obj13 = (InterfaceC44664L0y) ((HT4) obj12).A0L(951530617, C38129I8s.class, 1701944123)) != null) {
                                        HT4 ht43 = (HT4) obj13;
                                        String strA0q = ht43.A0q();
                                        String strA0q2 = (strA0q == null || strA0q.length() == 0) ? c40953JZi.A06 : ht43.A0q();
                                        String strA0i = ht43.A0i();
                                        String strA0t13 = ht43.A0t(-1006211453);
                                        Object obj39 = (InterfaceC44663L0x) ht43.A0R(C38128I8r.class, 395634375);
                                        jzn = new JZN(strA0q2, strA0i, strA0t13, obj39 != null ? ((HT4) obj39).A0o() : null, ht43.A0t(-900774058));
                                    }
                                }
                                if (jzn == null) {
                                    ImmutableList immutableListA0c = ht4.A0c(-34547388, C38121I8k.class, -1189374447);
                                    ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
                                    Iterator it2 = immutableListA0c.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            Object next = it2.next();
                                            Object obj40 = (InterfaceC44655L0p) ((HT4) ((InterfaceC44656L0q) next)).A0W(C38120I8j.class, -1999674763, -1144599282, 804084167);
                                            if (obj40 == null || (obj10 = (InterfaceC44654L0o) ((HT4) obj40).A0L(-1780605657, C38119I8i.class, 1845168982)) == null) {
                                                arrayListA0y.add(next);
                                            } else {
                                                HT4 ht44 = (HT4) obj10;
                                                String strA0q3 = ht44.A0q();
                                                String strA0i2 = ht44.A0i();
                                                String strA0t14 = ht44.A0t(-1006211453);
                                                Object obj41 = (InterfaceC44653L0n) ht44.A0R(C38118I8h.class, -1258241977);
                                                jzn = new JZN(strA0q3, strA0i2, strA0t14, obj41 != null ? ((HT4) obj41).A0o() : null, null);
                                            }
                                        }
                                    }
                                }
                                Object obj42 = (InterfaceC44646L0g) ht4.A0L(-1369227315, C38111I8a.class, -339846000);
                                if (obj42 == null || (obj9 = (InterfaceC44645L0f) ((HT4) obj42).A0L(-906336856, I8Z.class, 889798597)) == null) {
                                    c41748Jmt = null;
                                } else {
                                    HT4 ht45 = (HT4) obj9;
                                    ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht45, I8Y.class, -538629663, 2002948139);
                                    LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(immutableListA0x));
                                    Iterator it3 = immutableListA0x.iterator();
                                    while (it3.hasNext()) {
                                        Object next2 = it3.next();
                                        linkedHashMapA0s.put(((HT4) ((InterfaceC44644L0e) next2)).A0t(114586), next2);
                                    }
                                    ImmutableList immutableListA0c2 = ht45.A0c(1384950408, I8X.class, 2106541651);
                                    ArrayList arrayListA0y2 = AbstractC22356AkH.A0y(immutableListA0c2);
                                    Iterator it4 = immutableListA0c2.iterator();
                                    while (true) {
                                        if (it4.hasNext()) {
                                            HT4 ht46 = (HT4) ((InterfaceC44643L0d) it4.next());
                                            Object obj43 = (InterfaceC44644L0e) linkedHashMapA0s.get(ht46.A0t(114586));
                                            if (obj43 == null || (strA0t = ((HT4) obj43).A0t(3076010)) == null) {
                                                break;
                                            } else {
                                                String strA0t15 = ht46.A0t(3076010);
                                                if (strA0t15 == null) {
                                                    c41748Jmt = null;
                                                } else {
                                                    arrayListA0y2.add(new JZK(strA0t, strA0t15, strA0t15, null));
                                                }
                                            }
                                        } else {
                                            String strA0t16 = ht45.A0t(461177713);
                                            String strA0t17 = ht45.A0t(114773946);
                                            String strA0t18 = ht45.A0t(114773946);
                                            String strA002 = AbstractC165597oP.A00(149);
                                            String strA003 = AbstractC165597oP.A00(186);
                                            if (strA0t18 == null || !AbstractC18130li.A0V(strA0t18, strA003, false)) {
                                                String strA0t19 = ht45.A0t(114773946);
                                                if (strA0t19 != null) {
                                                    str = strA002;
                                                    if (!AbstractC18130li.A0V(strA0t19, strA002, false)) {
                                                        str = null;
                                                    }
                                                }
                                            } else {
                                                str = strA003;
                                            }
                                            String strA0t20 = ht45.A0t(114773946);
                                            if (strA0t20 == null || !AbstractC18130li.A0V(strA0t20, strA003, false)) {
                                                String strA0t21 = ht45.A0t(114773946);
                                                strA00 = (strA0t21 == null || !AbstractC18130li.A0V(strA0t21, strA002, false)) ? null : AbstractC165597oP.A00(190);
                                            } else {
                                                strA00 = AbstractC165597oP.A00(191);
                                            }
                                            JAL jal = new JAL();
                                            jal.A03 = strA0t16;
                                            jal.A01 = strA0t17;
                                            jal.A00 = str;
                                            jal.A02 = strA00;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            EnumC56816SWy enumC56816SWy = (EnumC56816SWy) ht45.A0h(EnumC56816SWy.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1061643449);
                                            c41748Jmt = new C41748Jmt(jal, enumC56816SWy != null ? enumC56816SWy.name() : null, arrayListA0y2);
                                        }
                                    }
                                }
                                Object obj44 = (InterfaceC44647L0h) ht4.A0L(3658093, C38112I8b.class, -1699728786);
                                String strA0t22 = obj44 != null ? ((HT4) obj44).A0t(37109963) : null;
                                Object obj45 = (InterfaceC44647L0h) ht4.A0L(3658093, C38112I8b.class, -1699728786);
                                String strA0t23 = obj45 != null ? ((HT4) obj45).A0t(1847552473) : null;
                                Object obj46 = (InterfaceC44646L0g) ht4.A0L(-1369227315, C38111I8a.class, -339846000);
                                String strA0t24 = (obj46 == null || (obj8 = (InterfaceC44642L0c) ((HT4) obj46).A0L(-1170002602, I8W.class, -1460625053)) == null) ? null : ((HT4) obj8).A0t(265360233);
                                Object obj47 = (InterfaceC44646L0g) ht4.A0L(-1369227315, C38111I8a.class, -339846000);
                                if (obj47 != null && (obj7 = (InterfaceC44642L0c) ((HT4) obj47).A0L(-1170002602, I8W.class, -1460625053)) != null && (enumC40005IyU = (EnumC40005IyU) ((HT4) obj7).A0h(EnumC40005IyU.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1333849680)) != null) {
                                    int iOrdinal = enumC40005IyU.ordinal();
                                    int i8 = 1;
                                    if (iOrdinal != 3) {
                                        i8 = 2;
                                        if (iOrdinal == 1) {
                                            numValueOf = Integer.valueOf(i8);
                                        }
                                    }
                                }
                                c41771JnH2 = new C41771JnH(jzn, c41748Jmt, null, numValueOf, strA0t12, strA0t22, strA0t23, strA0t24, false);
                            }
                            jguA18 = AbstractC36435HSq.A18(c41771JnH2);
                        } else {
                            boolean z = jgu2 instanceof C39433Iox;
                            jguA18 = jgu2;
                            if (!z) {
                                throw C18N.A16();
                            }
                        }
                        if (jguA18 instanceof C25860CHg) {
                            c41771JnH = ((C25860CHg) jguA18).A00;
                        } else {
                            if (!(jguA18 instanceof C39433Iox)) {
                                throw C18N.A16();
                            }
                            String strValueOf = String.valueOf(((C39433Iox) jguA18).A00);
                            C24750yX.A0G(strValueOf, 1);
                            C39439Ip3 c39439Ip3 = new C39439Ip3();
                            c39439Ip3.A00 = strValueOf;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c41771JnH = new C41771JnH(null, null, c39439Ip3, null, null, null, null, null, true);
                        }
                        c43307Kcp.A00 = 1;
                        c43307Kcp2 = c43307Kcp;
                        interfaceC17470kT2 = interfaceC17470kT5;
                        objEmit = interfaceC17470kT2.emit(c41771JnH, c43307Kcp2);
                        if (objEmit == c0ay) {
                            return c0ay;
                        }
                    }
                }
                return C0Es.A00;
            case 2:
                JGU jgu3 = (JGU) obj33;
                if (jgu3 instanceof C25860CHg) {
                    ImagineGeneratedMedia imagineGeneratedMedia = (ImagineGeneratedMedia) AbstractC12100Xa.A0U((List) ((C25860CHg) jgu3).A00);
                    ((ImagineGenerationImageRepository) this.A02).A03.A0B(imagineGeneratedMedia.A01.A00(), imagineGeneratedMedia.A0C);
                    c39564IrE = new C39565IrF(imagineGeneratedMedia);
                } else {
                    if (!(jgu3 instanceof C39433Iox)) {
                        throw C18N.A16();
                    }
                    c39564IrE = new C39564IrE((ImagineError) ((C39433Iox) jgu3).A00);
                }
                Object objCuo = ((InterfaceC89424Fb) this.A00).Cuo(C18N.A17(this.A01, c39564IrE), interfaceC09350Kg);
                if (objCuo == C0AY.A02) {
                    return objCuo;
                }
                return C0Es.A00;
            case 3:
                if (C43306Kco.A02(44, interfaceC09350Kg)) {
                    C43306Kco c43306Kco3 = (C43306Kco) interfaceC09350Kg;
                    int i9 = c43306Kco3.A00;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        c43306Kco3.A00 = i9 - Integer.MIN_VALUE;
                        c43306KcoA01 = c43306Kco3;
                    } else {
                        c43306KcoA01 = C43306Kco.A01(this, interfaceC09350Kg, 44);
                    }
                    obj2 = c43306KcoA01.A02;
                    c0ay = C0AY.A02;
                    int i10 = c43306KcoA01.A00;
                    i = 1;
                    r2 = 1;
                    if (i10 != 0) {
                        if (i10 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    } else {
                        C0AX.A01(obj2);
                        InterfaceC17470kT interfaceC17470kT6 = (InterfaceC17470kT) this.A02;
                        JGU jgu4 = (JGU) obj33;
                        if (jgu4 instanceof C25860CHg) {
                            HT4 ht47 = (HT4) ((L5Y) ((C25860CHg) jgu4).A00);
                            Object obj48 = (L5X) ht47.A0L(995405764, C38246IDf.class, -884970388);
                            Object obj49 = (L5X) ht47.A0L(995405764, C38246IDf.class, -884970388);
                            String strA1J = (obj49 == null || (l5w = (L5W) AbstractC36439HSu.A0P((HT4) obj49, C38245IDe.class, -321066793)) == null) ? null : AbstractC36435HSq.A1J(l5w);
                            if (obj48 == null || (obj16 = (L5V) ((HT4) obj48).A0L(-340323263, C38244IDd.class, 280529419)) == null || (obj17 = (L5U) ((HT4) obj16).A0L(-1525319953, C38243IDc.class, 554494049)) == null) {
                                A0y = C17700kr.A00;
                            } else {
                                ImmutableList immutableListA0b = ((HT4) obj17).A0b(-2043028339, C38242IDb.class);
                                A0y = AbstractC22356AkH.A0y(immutableListA0b);
                                Iterator it5 = immutableListA0b.iterator();
                                while (it5.hasNext()) {
                                    HT4 ht48 = (HT4) ((L5T) it5.next());
                                    Object obj50 = (L5S) ht48.A0T(C38241IDa.class, -2087845448);
                                    Integer numA0k = obj50 != null ? AbstractC22352AkD.A0k(((TreeJNI) obj50).getIntValue(100346066)) : null;
                                    Object obj51 = (L5S) ht48.A0T(C38241IDa.class, -2087845448);
                                    String strA0t25 = obj51 != null ? ((HT4) obj51).A0t(1197722116) : null;
                                    if (numA0k != null && strA0t25 != null && !AbstractC18130li.A0Q(strA0t25)) {
                                        A00(strA0t25, strA1J, A0y, numA0k.intValue());
                                    }
                                }
                            }
                            if (A0y.size() > ((C40971Ja0) this.A01).A00) {
                                throw new CancellationException();
                            }
                            if (obj48 == null || (obj15 = (L5R) ((HT4) obj48).A0L(1635864709, IDZ.class, -1693208233)) == null) {
                                strA0p = null;
                                if (obj48 == null) {
                                    booleanValue = true;
                                    C41746Jmr c41746Jmr = new C41746Jmr(strA0p, booleanValue);
                                    if (obj48 == null) {
                                        HT4 ht49 = (HT4) obj48;
                                        strA0t2 = ht49.A0t(37109963);
                                        strA0t3 = ht49.A0t(1847552473);
                                        strA0t4 = ht49.A0t(1270488759);
                                    } else {
                                        strA0t2 = null;
                                        strA0t3 = null;
                                        strA0t4 = null;
                                    }
                                    C40971Ja0 c40971Ja0 = (C40971Ja0) this.A00;
                                    InterfaceC44198Ksg interfaceC44198Ksg = c40971Ja0 == null ? c40971Ja0.A02.A01 : null;
                                    jguA182 = AbstractC36435HSq.A18(new C40948JZd(c41746Jmr, strA0t2, strA0t3, strA0t4, !(interfaceC44198Ksg instanceof C42881KPd) ? ((C42881KPd) interfaceC44198Ksg).A02 : null, A0y));
                                }
                            } else {
                                strA0p = ((HT4) obj15).A0p();
                            }
                            Object obj52 = (L5R) ((HT4) obj48).A0L(1635864709, IDZ.class, -1693208233);
                            if (obj52 != null) {
                                booleanValue = ((TreeJNI) obj52).getBooleanValue(373877113);
                            }
                            C41746Jmr c41746Jmr2 = new C41746Jmr(strA0p, booleanValue);
                            if (obj48 == null) {
                            }
                            C40971Ja0 c40971Ja02 = (C40971Ja0) this.A00;
                            if (c40971Ja02 == null) {
                            }
                            jguA182 = AbstractC36435HSq.A18(new C40948JZd(c41746Jmr2, strA0t2, strA0t3, strA0t4, !(interfaceC44198Ksg instanceof C42881KPd) ? ((C42881KPd) interfaceC44198Ksg).A02 : null, A0y));
                        } else {
                            boolean z2 = jgu4 instanceof C39433Iox;
                            jguA182 = jgu4;
                            if (!z2) {
                                throw C18N.A16();
                            }
                        }
                        boolean z3 = jguA182 instanceof C25860CHg;
                        c43306Kco = c43306KcoA01;
                        interfaceC17470kT = interfaceC17470kT6;
                        jgu = jguA182;
                        if (!z3) {
                            c43306Kco2 = c43306KcoA01;
                            interfaceC17470kT4 = interfaceC17470kT6;
                            if (!(jguA182 instanceof C39433Iox)) {
                                throw C18N.A16();
                            }
                            c41771JnH = new C40948JZd(new C41746Jmr(null, r2), null, null, null, null, C17700kr.A00);
                            r1 = c43306Kco2;
                            i2 = r2;
                            interfaceC17470kT3 = interfaceC17470kT4;
                            r1.A00 = i2;
                            c43307Kcp2 = r1;
                            interfaceC17470kT2 = interfaceC17470kT3;
                            objEmit = interfaceC17470kT2.emit(c41771JnH, c43307Kcp2);
                            if (objEmit == c0ay) {
                            }
                        }
                        c41771JnH = ((C25860CHg) jgu).A00;
                        r1 = c43306Kco;
                        i2 = i;
                        interfaceC17470kT3 = interfaceC17470kT;
                        r1.A00 = i2;
                        c43307Kcp2 = r1;
                        interfaceC17470kT2 = interfaceC17470kT3;
                        objEmit = interfaceC17470kT2.emit(c41771JnH, c43307Kcp2);
                        if (objEmit == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case 4:
                if (C43306Kco.A02(45, interfaceC09350Kg)) {
                    C43306Kco c43306Kco4 = (C43306Kco) interfaceC09350Kg;
                    int i11 = c43306Kco4.A00;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c43306Kco4.A00 = i11 - Integer.MIN_VALUE;
                        c43306KcoA012 = c43306Kco4;
                    } else {
                        c43306KcoA012 = C43306Kco.A01(this, interfaceC09350Kg, 45);
                    }
                    obj2 = c43306KcoA012.A02;
                    c0ay = C0AY.A02;
                    int i12 = c43306KcoA012.A00;
                    i = 1;
                    r2 = 1;
                    if (i12 != 0) {
                        if (i12 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    } else {
                        C0AX.A01(obj2);
                        InterfaceC17470kT interfaceC17470kT7 = (InterfaceC17470kT) this.A02;
                        JGU jgu5 = (JGU) obj33;
                        if (jgu5 instanceof C25860CHg) {
                            HT4 ht410 = (HT4) ((InterfaceC44780L5k) ((C25860CHg) jgu5).A00);
                            Object obj53 = (InterfaceC44779L5j) ht410.A0L(1902243410, C38258IDr.class, 921669131);
                            Object obj54 = (InterfaceC44779L5j) ht410.A0L(1902243410, C38258IDr.class, 921669131);
                            String strA1J2 = (obj54 == null || (interfaceC44778L5i = (InterfaceC44778L5i) AbstractC36439HSu.A0P((HT4) obj54, C38257IDq.class, 1557081347)) == null) ? null : AbstractC36435HSq.A1J(interfaceC44778L5i);
                            if (obj53 == null || (obj19 = (InterfaceC44777L5h) ((HT4) obj53).A0L(-340323263, C38256IDp.class, -1572924942)) == null || (obj20 = (InterfaceC44776L5g) ((HT4) obj19).A0L(-1525319953, C38255IDo.class, 1203434954)) == null) {
                                A0y2 = C17700kr.A00;
                            } else {
                                ImmutableList immutableListA0b2 = ((HT4) obj20).A0b(-1393847701, C38254IDn.class);
                                A0y2 = AbstractC22356AkH.A0y(immutableListA0b2);
                                Iterator it6 = immutableListA0b2.iterator();
                                while (it6.hasNext()) {
                                    HT4 ht411 = (HT4) ((InterfaceC44775L5f) it6.next());
                                    Object obj55 = (InterfaceC44774L5e) ht411.A0T(C38253IDm.class, -507845519);
                                    Integer numA0k2 = obj55 != null ? AbstractC22352AkD.A0k(((TreeJNI) obj55).getIntValue(100346066)) : null;
                                    Object obj56 = (InterfaceC44774L5e) ht411.A0T(C38253IDm.class, -507845519);
                                    String strA0t26 = obj56 != null ? ((HT4) obj56).A0t(1197722116) : null;
                                    if (numA0k2 != null && strA0t26 != null && !AbstractC18130li.A0Q(strA0t26)) {
                                        A00(strA0t26, strA1J2, A0y2, numA0k2.intValue());
                                    }
                                }
                            }
                            if (A0y2.size() > ((C40971Ja0) this.A01).A00) {
                                throw new CancellationException();
                            }
                            if (obj53 == null || (obj18 = (InterfaceC44773L5d) ((HT4) obj53).A0L(1635864709, C38252IDl.class, 2132576273)) == null) {
                                strA0p2 = null;
                                if (obj53 == null) {
                                    booleanValue2 = true;
                                    C41746Jmr c41746Jmr3 = new C41746Jmr(strA0p2, booleanValue2);
                                    if (obj53 == null) {
                                        HT4 ht412 = (HT4) obj53;
                                        strA0t5 = ht412.A0t(37109963);
                                        strA0t6 = ht412.A0t(1847552473);
                                        strA0t7 = ht412.A0t(1270488759);
                                    } else {
                                        strA0t5 = null;
                                        strA0t6 = null;
                                        strA0t7 = null;
                                    }
                                    C40971Ja0 c40971Ja03 = (C40971Ja0) this.A00;
                                    InterfaceC44198Ksg interfaceC44198Ksg2 = c40971Ja03 == null ? c40971Ja03.A02.A01 : null;
                                    jguA183 = AbstractC36435HSq.A18(new C40948JZd(c41746Jmr3, strA0t5, strA0t6, strA0t7, !(interfaceC44198Ksg2 instanceof C42881KPd) ? ((C42881KPd) interfaceC44198Ksg2).A02 : null, A0y2));
                                }
                            } else {
                                strA0p2 = ((HT4) obj18).A0p();
                            }
                            Object obj57 = (InterfaceC44773L5d) ((HT4) obj53).A0L(1635864709, C38252IDl.class, 2132576273);
                            if (obj57 != null) {
                                booleanValue2 = ((TreeJNI) obj57).getBooleanValue(373877113);
                            }
                            C41746Jmr c41746Jmr32 = new C41746Jmr(strA0p2, booleanValue2);
                            if (obj53 == null) {
                            }
                            C40971Ja0 c40971Ja032 = (C40971Ja0) this.A00;
                            if (c40971Ja032 == null) {
                            }
                            jguA183 = AbstractC36435HSq.A18(new C40948JZd(c41746Jmr32, strA0t5, strA0t6, strA0t7, !(interfaceC44198Ksg2 instanceof C42881KPd) ? ((C42881KPd) interfaceC44198Ksg2).A02 : null, A0y2));
                        } else {
                            boolean z4 = jgu5 instanceof C39433Iox;
                            jguA183 = jgu5;
                            if (!z4) {
                                throw C18N.A16();
                            }
                        }
                        boolean z5 = jguA183 instanceof C25860CHg;
                        c43306Kco = c43306KcoA012;
                        interfaceC17470kT = interfaceC17470kT7;
                        jgu = jguA183;
                        if (!z5) {
                            c43306Kco2 = c43306KcoA012;
                            interfaceC17470kT4 = interfaceC17470kT7;
                            if (!(jguA183 instanceof C39433Iox)) {
                                throw C18N.A16();
                            }
                            c41771JnH = new C40948JZd(new C41746Jmr(null, r2), null, null, null, null, C17700kr.A00);
                            r1 = c43306Kco2;
                            i2 = r2;
                            interfaceC17470kT3 = interfaceC17470kT4;
                            r1.A00 = i2;
                            c43307Kcp2 = r1;
                            interfaceC17470kT2 = interfaceC17470kT3;
                            objEmit = interfaceC17470kT2.emit(c41771JnH, c43307Kcp2);
                            if (objEmit == c0ay) {
                            }
                        }
                        c41771JnH = ((C25860CHg) jgu).A00;
                        r1 = c43306Kco;
                        i2 = i;
                        interfaceC17470kT3 = interfaceC17470kT;
                        r1.A00 = i2;
                        c43307Kcp2 = r1;
                        interfaceC17470kT2 = interfaceC17470kT3;
                        objEmit = interfaceC17470kT2.emit(c41771JnH, c43307Kcp2);
                        if (objEmit == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case 5:
                if (C43306Kco.A02(46, interfaceC09350Kg)) {
                    C43306Kco c43306KcoA013 = (C43306Kco) interfaceC09350Kg;
                    int i13 = c43306KcoA013.A00;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        c43306KcoA013.A00 = i13 - Integer.MIN_VALUE;
                    } else {
                        c43306KcoA013 = C43306Kco.A01(this, interfaceC09350Kg, 46);
                    }
                    obj2 = c43306KcoA013.A02;
                    c0ay = C0AY.A02;
                    int i14 = c43306KcoA013.A00;
                    if (i14 != 0) {
                        if (i14 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    } else {
                        C0AX.A01(obj2);
                        InterfaceC17470kT interfaceC17470kT8 = (InterfaceC17470kT) this.A02;
                        JGU jgu6 = (JGU) obj33;
                        if (jgu6 instanceof C25860CHg) {
                            HT4 ht413 = (HT4) ((InterfaceC44790L5u) ((C25860CHg) jgu6).A00);
                            Object obj58 = (InterfaceC44789L5t) ht413.A0L(1902243410, IE1.class, 1547883922);
                            Object obj59 = (InterfaceC44789L5t) ht413.A0L(1902243410, IE1.class, 1547883922);
                            String strA1J3 = (obj59 == null || (interfaceC44788L5s = (InterfaceC44788L5s) AbstractC36439HSu.A0P((HT4) obj59, IE0.class, 1583042255)) == null) ? null : AbstractC36435HSq.A1J(interfaceC44788L5s);
                            if (obj58 == null || (obj27 = (InterfaceC44787L5r) ((HT4) obj58).A0L(-340323263, C38266IDz.class, 2061497782)) == null || (obj28 = (InterfaceC44786L5q) ((HT4) obj27).A0L(-522462626, C38265IDy.class, -195679977)) == null) {
                                mapA0E = C05A.A0E();
                                if (obj58 == null) {
                                    setA0x = null;
                                    C40971Ja0 c40971Ja04 = (C40971Ja0) this.A01;
                                    str2 = c40971Ja04.A02.A04;
                                    i3 = 0;
                                    if (str2 == null) {
                                        JZ7 jz7 = new JZ7(str2, strA1J3, true);
                                        C40305J9a c40305J9a = new C40305J9a();
                                        c40305J9a.A00 = 0;
                                        c40305J9a.A01 = jz7;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        listA07 = C24750yX.A07(c40305J9a);
                                        i3 = 1;
                                    } else {
                                        listA07 = null;
                                    }
                                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                                    itA12 = AnonymousClass001.A12(mapA0E);
                                    while (itA12.hasNext()) {
                                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                        if (setA0x == null || !setA0x.contains(entryA13.getKey())) {
                                            AbstractC93754aD.A1Q(entryA13, linkedHashMapA10);
                                        }
                                    }
                                    Collection collectionValues = linkedHashMapA10.values();
                                    arrayListA1S = AnonymousClass177.A1S(collectionValues);
                                    it = collectionValues.iterator();
                                    while (true) {
                                        int i15 = i3;
                                        if (it.hasNext()) {
                                            ArrayList arrayListA0e = listA07 != null ? AbstractC12100Xa.A0e(arrayListA1S, listA07) : arrayListA1S;
                                            if (arrayListA1S.size() > c40971Ja04.A00) {
                                                throw new CancellationException();
                                            }
                                            if (obj58 == null || (obj21 = (InterfaceC44781L5l) ((HT4) obj58).A0L(1635864709, C38260IDt.class, -463485638)) == null) {
                                                strA0p3 = null;
                                                if (obj58 == null) {
                                                    booleanValue3 = true;
                                                    C41746Jmr c41746Jmr4 = new C41746Jmr(strA0p3, booleanValue3);
                                                    if (obj58 == null) {
                                                        HT4 ht414 = (HT4) obj58;
                                                        strA0t8 = ht414.A0t(37109963);
                                                        strA0t9 = ht414.A0t(1847552473);
                                                        strA0t10 = ht414.A0t(1270488759);
                                                    } else {
                                                        strA0t8 = null;
                                                        strA0t9 = null;
                                                        strA0t10 = null;
                                                    }
                                                    C40971Ja0 c40971Ja05 = (C40971Ja0) this.A00;
                                                    InterfaceC44198Ksg interfaceC44198Ksg3 = c40971Ja05 == null ? c40971Ja05.A02.A01 : null;
                                                    jguA184 = AbstractC36435HSq.A18(new C40948JZd(c41746Jmr4, strA0t8, strA0t9, strA0t10, !(interfaceC44198Ksg3 instanceof C42881KPd) ? ((C42881KPd) interfaceC44198Ksg3).A02 : null, arrayListA0e));
                                                }
                                            } else {
                                                strA0p3 = ((HT4) obj21).A0p();
                                            }
                                            Object obj60 = (InterfaceC44781L5l) ((HT4) obj58).A0L(1635864709, C38260IDt.class, -463485638);
                                            if (obj60 != null) {
                                                booleanValue3 = ((TreeJNI) obj60).getBooleanValue(373877113);
                                            }
                                            C41746Jmr c41746Jmr42 = new C41746Jmr(strA0p3, booleanValue3);
                                            if (obj58 == null) {
                                            }
                                            C40971Ja0 c40971Ja052 = (C40971Ja0) this.A00;
                                            if (c40971Ja052 == null) {
                                            }
                                            jguA184 = AbstractC36435HSq.A18(new C40948JZd(c41746Jmr42, strA0t8, strA0t9, strA0t10, !(interfaceC44198Ksg3 instanceof C42881KPd) ? ((C42881KPd) interfaceC44198Ksg3).A02 : null, arrayListA0e));
                                        } else {
                                            i3++;
                                            A00((String) it.next(), strA1J3, arrayListA1S, i15);
                                        }
                                    }
                                }
                            } else {
                                ImmutableList immutableListA0b3 = ((HT4) obj28).A0b(1209111181, C38264IDx.class);
                                ArrayList<Object> arrayListA0y3 = AbstractC22356AkH.A0y(immutableListA0b3);
                                Iterator it7 = immutableListA0b3.iterator();
                                while (it7.hasNext()) {
                                    Object next3 = it7.next();
                                    Object obj61 = (InterfaceC44785L5p) next3;
                                    if (obj61 != null && (obj30 = (InterfaceC44784L5o) ((HT4) obj61).A0T(C38263IDw.class, -756791471)) != null && (obj31 = (InterfaceC44782L5m) ((HT4) obj30).A0W(C38261IDu.class, 1578599936, -202663527, 1202317791)) != null) {
                                        HT4 ht415 = (HT4) obj31;
                                        if (ht415.A0t(-1248642762) != null && ht415.A0t(1197722116) != null) {
                                            arrayListA0y3.add(next3);
                                        }
                                    }
                                }
                                mapA0E = AbstractC22352AkD.A0s(AbstractC93764aE.A03(arrayListA0y3));
                                for (Object obj62 : arrayListA0y3) {
                                    Object obj63 = (obj62 == null || (obj29 = (InterfaceC44784L5o) ((HT4) obj62).A0T(C38263IDw.class, -756791471)) == null) ? null : (InterfaceC44782L5m) ((HT4) obj29).A0W(C38261IDu.class, 1578599936, -202663527, 1202317791);
                                    if (obj63 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    HT4 ht416 = (HT4) obj63;
                                    String strA0t27 = ht416.A0t(-1248642762);
                                    if (strA0t27 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    String strA0t28 = ht416.A0t(1197722116);
                                    if (strA0t28 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    mapA0E.put(strA0t27, strA0t28);
                                }
                            }
                            Object obj64 = (InterfaceC44787L5r) ((HT4) obj58).A0L(-340323263, C38266IDz.class, 2061497782);
                            if (obj64 != null && (obj22 = (InterfaceC44786L5q) ((HT4) obj64).A0L(-522462626, C38265IDy.class, -195679977)) != null) {
                                ImmutableList immutableListA0b4 = ((HT4) obj22).A0b(1209111181, C38264IDx.class);
                                ArrayList<Object> arrayListA0y4 = AbstractC22356AkH.A0y(immutableListA0b4);
                                Iterator it8 = immutableListA0b4.iterator();
                                while (it8.hasNext()) {
                                    Object next4 = it8.next();
                                    Object obj65 = (InterfaceC44785L5p) next4;
                                    if (obj65 != null && (obj25 = (InterfaceC44784L5o) ((HT4) obj65).A0T(C38263IDw.class, -756791471)) != null && (obj26 = (InterfaceC44783L5n) ((HT4) obj25).A0W(C38262IDv.class, 1166916157, -530516202, -1490444258)) != null) {
                                        HT4 ht417 = (HT4) obj26;
                                        if (ht417.A0t(-1248642762) != null && ht417.hasFieldValue(-934426595)) {
                                            arrayListA0y4.add(next4);
                                        }
                                    }
                                }
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                for (Object obj66 : arrayListA0y4) {
                                    if (obj66 != null && (obj23 = (InterfaceC44784L5o) ((HT4) obj66).A0T(C38263IDw.class, -756791471)) != null && (obj24 = (InterfaceC44783L5n) ((HT4) obj23).A0W(C38262IDv.class, 1166916157, -530516202, -1490444258)) != null) {
                                        HT4 ht418 = (HT4) obj24;
                                        if (!ht418.getBooleanValue(-934426595) && (strA0t11 = ht418.A0t(-1248642762)) != null) {
                                            arrayListA0t.add(strA0t11);
                                        }
                                    }
                                }
                                setA0x = AbstractC12100Xa.A0x(arrayListA0t);
                            }
                            C40971Ja0 c40971Ja042 = (C40971Ja0) this.A01;
                            str2 = c40971Ja042.A02.A04;
                            i3 = 0;
                            if (str2 == null) {
                            }
                            LinkedHashMap linkedHashMapA102 = C18N.A10();
                            itA12 = AnonymousClass001.A12(mapA0E);
                            while (itA12.hasNext()) {
                            }
                            Collection collectionValues2 = linkedHashMapA102.values();
                            arrayListA1S = AnonymousClass177.A1S(collectionValues2);
                            it = collectionValues2.iterator();
                            while (true) {
                                int i152 = i3;
                                if (it.hasNext()) {
                                }
                                i3++;
                                A00((String) it.next(), strA1J3, arrayListA1S, i152);
                            }
                        } else {
                            boolean z6 = jgu6 instanceof C39433Iox;
                            jguA184 = jgu6;
                            if (!z6) {
                                throw C18N.A16();
                            }
                        }
                        if (jguA184 instanceof C25860CHg) {
                            c40948JZd = ((C25860CHg) jguA184).A00;
                        } else {
                            if (!(jguA184 instanceof C39433Iox)) {
                                throw C18N.A16();
                            }
                            c40948JZd = new C40948JZd(new C41746Jmr(null, true), null, null, null, null, C17700kr.A00);
                        }
                        objEmit = C43306Kco.A00(c40948JZd, c43306KcoA013, interfaceC17470kT8, 1);
                        if (objEmit == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case 6:
                bti = (BTI) obj33;
                C42895KPv c42895KPv = (C42895KPv) this.A02;
                if (c42895KPv.A0V.get() && bti.A01 != EnumC39827IvY.A07) {
                    c39705ItX2 = C39705ItX.A00;
                    str4 = c42895KPv.A06;
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Skipping ");
                    sbA0k.append(bti);
                    AbstractC42362K4q.A06(c39705ItX2, ", because device is disposed", str4, sbA0k);
                    return C0Es.A00;
                }
                c39705ItX = C39705ItX.A00;
                str3 = c42895KPv.A06;
                AbstractC42362K4q.A03(c39705ItX, bti, "Link state monitor received: ", str3, AnonymousClass001.A0k());
                Function2 function2 = (Function2) this.A01;
                obj32 = bti.A01;
                function2.invoke(obj32, bti.A00);
                if (obj32 == EnumC39827IvY.A07) {
                    c39705ItX.mo0d(str3, "Device has been removed, terminating state monitor");
                    AbstractC42831uN.A04(null, (C4D0) this.A00);
                }
                return C0Es.A00;
            default:
                bti = (BTI) obj33;
                C42894KPu c42894KPu = (C42894KPu) this.A02;
                if (c42894KPu.A0M.get() && bti.A01 != EnumC39827IvY.A07) {
                    c39705ItX2 = C39705ItX.A00;
                    str4 = c42894KPu.A03;
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append("Skipping ");
                    sbA0k2.append(bti);
                    AbstractC42362K4q.A06(c39705ItX2, ", because device is disposed", str4, sbA0k2);
                    return C0Es.A00;
                }
                c39705ItX = C39705ItX.A00;
                str3 = c42894KPu.A03;
                AbstractC42362K4q.A03(c39705ItX, bti, "Link state monitor received: ", str3, AnonymousClass001.A0k());
                Function2 function22 = (Function2) this.A01;
                obj32 = bti.A01;
                function22.invoke(obj32, bti.A00);
                if (obj32 == EnumC39827IvY.A07) {
                }
                return C0Es.A00;
        }
    }
}
