package com.facebook.messaging.aibot.psi.util;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC061004r;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165637oT;
import p000X.AbstractC18140lj;
import p000X.AbstractC18180ln;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22357AkI;
import p000X.AbstractC29061Hl;
import p000X.AbstractC42681u7;
import p000X.AbstractC43031uk;
import p000X.AbstractC62092re;
import p000X.AbstractC93724aA;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C05A;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0RG;
import p000X.C101754p6;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18P;
import p000X.C22460Am0;
import p000X.C24750yX;
import p000X.C29006Dkw;
import p000X.C2C2;
import p000X.C46863MTn;
import p000X.C49650Nsk;
import p000X.C4GJ;
import p000X.C50305OLa;
import p000X.C50306OLb;
import p000X.C79463md;
import p000X.ECE;
import p000X.ECS;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceExecutorC879147r;
import p000X.L7O;
import p000X.LBQ;
import p000X.MaG;
import p000X.Ns5;
import psi_odin_android.PsiOdinAndroidBridge;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class PsiUtil {
    public static final PsiUtil A00 = new PsiUtil();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0342 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0411 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x044b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x044c  */
    /* JADX WARN: Type inference failed for: r0v102, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v105, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v108, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v111, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v114, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v117, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v121, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v124, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v127, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v130, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v133, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v136, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v139, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v142, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v71, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v74, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v77, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v80, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v83, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v86, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v89, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v92, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v96, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v99, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x021e -> B:29:0x012c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0227 -> B:29:0x012c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0235 -> B:29:0x012c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0340 -> B:29:0x012c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(FbUserSession fbUserSession, PsiUtil psiUtil, Double d, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Long l, Long l2, String str, List list, List list2, InterfaceC09350Kg interfaceC09350Kg) {
        C50306OLb c50306OLb;
        C101754p6 c101754p6;
        Set setA1B;
        Iterator it;
        ArrayList arrayList;
        String str2;
        ArrayList arrayList2;
        String strA0M;
        ArrayList arrayList3;
        Collection collection;
        ArrayList arrayList4;
        C46863MTn c46863MTn;
        Number number;
        List list3 = list2;
        FbUserSession fbUserSession2 = fbUserSession;
        Integer num8 = num2;
        Integer num9 = num;
        PsiUtil psiUtil2 = psiUtil;
        Integer num10 = num3;
        String str3 = str;
        Double d2 = d;
        Number number2 = num7;
        Integer num11 = num6;
        Integer num12 = num5;
        Number number3 = l2;
        Integer num13 = num4;
        Long l3 = l;
        if (interfaceC09350Kg instanceof C50306OLb) {
            c50306OLb = (C50306OLb) interfaceC09350Kg;
            int i = c50306OLb.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c50306OLb.label = i - Integer.MIN_VALUE;
            } else {
                c50306OLb = new C50306OLb(psiUtil2, interfaceC09350Kg);
            }
        }
        Object objA00 = c50306OLb.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c50306OLb.label;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C4GJ c4gjA0a = AbstractC22357AkI.A0a(fbUserSession2);
            float[][] fArrCreateBatchPsiEmbeddings = PsiOdinAndroidBridge.createBatchPsiEmbeddings(list3);
            ArrayList arrayListA0u = AnonymousClass001.A0u(fArrCreateBatchPsiEmbeddings.length);
            for (float[] fArr : fArrCreateBatchPsiEmbeddings) {
                arrayListA0u.add(AbstractC061004r.A09(fArr));
            }
            c101754p6 = new C101754p6(c4gjA0a);
            setA1B = AbstractC165607oQ.A1B();
            arrayList = arrayListA0u;
            if (!C24750yX.areEqual(AbstractC12100Xa.A0V(list), "ALL")) {
                it = list.iterator();
                arrayList4 = arrayListA0u;
            }
            List listA0m = AbstractC12100Xa.A0m(setA1B);
            C17700kr c17700kr = C17700kr.A00;
            Long l4 = new Long(AbstractC93754aD.A0A(l3));
            Long l5 = new Long(number3 != null ? number3.longValue() : 0L);
            Integer num14 = new Integer(C18P.A03(num9));
            Integer num15 = new Integer(C18P.A03(num8));
            Integer num16 = new Integer(C18P.A03(num10));
            Double d3 = new Double(d2 == null ? d2.doubleValue() : 0.0d);
            Integer num17 = new Integer(C18P.A03(num13));
            Integer num18 = new Integer(C18P.A03(num12));
            Integer num19 = new Integer(C18P.A03(num11));
            Integer num20 = new Integer(number2 != null ? number2.intValue() : 0);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c101754p6, 2);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            C18P.A19(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C49650Nsk(c101754p6, mailboxFutureImplA04, l4, l5, num14, num15, num16, d3, num17, num18, num19, num20, listA0m, c17700kr, arrayList));
            c50306OLb.L$0 = psiUtil2;
            c50306OLb.L$1 = fbUserSession2;
            c50306OLb.L$2 = c101754p6;
            c50306OLb.L$3 = null;
            c50306OLb.L$4 = null;
            c50306OLb.L$5 = null;
            c50306OLb.L$6 = null;
            c50306OLb.L$7 = null;
            c50306OLb.L$8 = null;
            c50306OLb.L$9 = null;
            c50306OLb.L$10 = null;
            c50306OLb.L$11 = null;
            c50306OLb.L$12 = null;
            c50306OLb.L$13 = null;
            c50306OLb.L$14 = null;
            c50306OLb.L$15 = null;
            c50306OLb.L$16 = null;
            c50306OLb.L$17 = null;
            c50306OLb.L$18 = null;
            c50306OLb.label = 4;
            objA00 = C2C2.A00(mailboxFutureImplA04, c50306OLb);
            if (objA00 == c0ay) {
                return c0ay;
            }
            c46863MTn = (C46863MTn) objA00;
            long j = Long.parseLong(((FbUserSessionImpl) fbUserSession2).A00);
            number = c46863MTn.A01;
            Map map = c46863MTn.A03;
            c50306OLb.L$0 = c46863MTn;
            c50306OLb.L$1 = number;
            c50306OLb.L$2 = null;
            c50306OLb.label = 5;
            objA00 = A02(psiUtil2, c101754p6, map, c50306OLb, j);
            if (objA00 == c0ay) {
            }
            Number number4 = c46863MTn.A00;
            String str4 = c46863MTn.A02;
            C46863MTn c46863MTn2 = new C46863MTn();
            c46863MTn2.A01 = number;
            c46863MTn2.A03 = (Map) objA00;
            c46863MTn2.A00 = number4;
            c46863MTn2.A02 = str4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c46863MTn2;
        }
        if (i2 == 1) {
            str2 = (String) c50306OLb.L$18;
            it = (Iterator) c50306OLb.L$17;
            setA1B = (Set) c50306OLb.L$16;
            c101754p6 = (C101754p6) c50306OLb.L$15;
            ?? r7 = (List) c50306OLb.L$14;
            str3 = (String) c50306OLb.L$13;
            number2 = (Number) c50306OLb.L$12;
            num11 = (Number) c50306OLb.L$11;
            num12 = (Number) c50306OLb.L$10;
            num13 = (Number) c50306OLb.L$9;
            d2 = (Number) c50306OLb.L$8;
            num10 = (Number) c50306OLb.L$7;
            num8 = (Number) c50306OLb.L$6;
            num9 = (Number) c50306OLb.L$5;
            number3 = (Number) c50306OLb.L$4;
            l3 = (Number) c50306OLb.L$3;
            list3 = (List) c50306OLb.L$2;
            fbUserSession2 = (FbUserSession) c50306OLb.L$1;
            psiUtil2 = (PsiUtil) c50306OLb.L$0;
            C0AX.A01(objA00);
            arrayList3 = r7;
            collection = (Collection) ((MailboxNullable) objA00).value;
            arrayList4 = arrayList3;
            if (collection != null) {
                setA1B.addAll(collection);
                arrayList4 = arrayList3;
                if (!list3.isEmpty()) {
                    arrayList4 = arrayList3;
                    if (AbstractC18140lj.A0c(str3, MaG.A00(C0RG.A0N), true)) {
                        c50306OLb.L$0 = psiUtil2;
                        c50306OLb.L$1 = fbUserSession2;
                        c50306OLb.L$2 = list3;
                        c50306OLb.L$3 = l3;
                        c50306OLb.L$4 = number3;
                        c50306OLb.L$5 = num9;
                        c50306OLb.L$6 = num8;
                        c50306OLb.L$7 = num10;
                        c50306OLb.L$8 = d2;
                        c50306OLb.L$9 = num13;
                        c50306OLb.L$10 = num12;
                        c50306OLb.L$11 = num11;
                        c50306OLb.L$12 = number2;
                        c50306OLb.L$13 = str3;
                        c50306OLb.L$14 = arrayList3;
                        c50306OLb.L$15 = c101754p6;
                        c50306OLb.L$16 = setA1B;
                        c50306OLb.L$17 = it;
                        c50306OLb.L$18 = str2;
                        c50306OLb.label = 2;
                        arrayList2 = arrayList3;
                        if (A01(fbUserSession2, psiUtil2, str2, setA1B, c50306OLb) == c0ay) {
                            return c0ay;
                        }
                        strA0M = AbstractC10760Rg.A0M(str2, 's');
                        c50306OLb.L$0 = psiUtil2;
                        c50306OLb.L$1 = fbUserSession2;
                        c50306OLb.L$2 = list3;
                        c50306OLb.L$3 = l3;
                        c50306OLb.L$4 = number3;
                        c50306OLb.L$5 = num9;
                        c50306OLb.L$6 = num8;
                        c50306OLb.L$7 = num10;
                        c50306OLb.L$8 = d2;
                        c50306OLb.L$9 = num13;
                        c50306OLb.L$10 = num12;
                        c50306OLb.L$11 = num11;
                        c50306OLb.L$12 = number2;
                        c50306OLb.L$13 = str3;
                        c50306OLb.L$14 = arrayList2;
                        c50306OLb.L$15 = c101754p6;
                        c50306OLb.L$16 = setA1B;
                        c50306OLb.L$17 = it;
                        c50306OLb.L$18 = null;
                        c50306OLb.label = 3;
                        arrayList4 = arrayList2;
                        if (A01(fbUserSession2, psiUtil2, strA0M, setA1B, c50306OLb) == c0ay) {
                        }
                    }
                }
            }
        } else if (i2 == 2) {
            str2 = (String) c50306OLb.L$18;
            it = (Iterator) c50306OLb.L$17;
            setA1B = (Set) c50306OLb.L$16;
            c101754p6 = (C101754p6) c50306OLb.L$15;
            ?? r72 = (List) c50306OLb.L$14;
            str3 = (String) c50306OLb.L$13;
            number2 = (Number) c50306OLb.L$12;
            num11 = (Number) c50306OLb.L$11;
            num12 = (Number) c50306OLb.L$10;
            num13 = (Number) c50306OLb.L$9;
            d2 = (Number) c50306OLb.L$8;
            num10 = (Number) c50306OLb.L$7;
            num8 = (Number) c50306OLb.L$6;
            num9 = (Number) c50306OLb.L$5;
            number3 = (Number) c50306OLb.L$4;
            l3 = (Number) c50306OLb.L$3;
            list3 = (List) c50306OLb.L$2;
            fbUserSession2 = (FbUserSession) c50306OLb.L$1;
            psiUtil2 = (PsiUtil) c50306OLb.L$0;
            C0AX.A01(objA00);
            arrayList2 = r72;
            strA0M = AbstractC10760Rg.A0M(str2, 's');
            c50306OLb.L$0 = psiUtil2;
            c50306OLb.L$1 = fbUserSession2;
            c50306OLb.L$2 = list3;
            c50306OLb.L$3 = l3;
            c50306OLb.L$4 = number3;
            c50306OLb.L$5 = num9;
            c50306OLb.L$6 = num8;
            c50306OLb.L$7 = num10;
            c50306OLb.L$8 = d2;
            c50306OLb.L$9 = num13;
            c50306OLb.L$10 = num12;
            c50306OLb.L$11 = num11;
            c50306OLb.L$12 = number2;
            c50306OLb.L$13 = str3;
            c50306OLb.L$14 = arrayList2;
            c50306OLb.L$15 = c101754p6;
            c50306OLb.L$16 = setA1B;
            c50306OLb.L$17 = it;
            c50306OLb.L$18 = null;
            c50306OLb.label = 3;
            arrayList4 = arrayList2;
            if (A01(fbUserSession2, psiUtil2, strA0M, setA1B, c50306OLb) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        throw AnonymousClass001.A0N();
                    }
                    number = (Number) c50306OLb.L$1;
                    c46863MTn = (C46863MTn) c50306OLb.L$0;
                    C0AX.A01(objA00);
                    Number number42 = c46863MTn.A00;
                    String str42 = c46863MTn.A02;
                    C46863MTn c46863MTn22 = new C46863MTn();
                    c46863MTn22.A01 = number;
                    c46863MTn22.A03 = (Map) objA00;
                    c46863MTn22.A00 = number42;
                    c46863MTn22.A02 = str42;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c46863MTn22;
                }
                c101754p6 = (C101754p6) c50306OLb.L$2;
                fbUserSession2 = (FbUserSession) c50306OLb.L$1;
                psiUtil2 = (PsiUtil) c50306OLb.L$0;
                C0AX.A01(objA00);
                c46863MTn = (C46863MTn) objA00;
                long j2 = Long.parseLong(((FbUserSessionImpl) fbUserSession2).A00);
                number = c46863MTn.A01;
                Map map2 = c46863MTn.A03;
                c50306OLb.L$0 = c46863MTn;
                c50306OLb.L$1 = number;
                c50306OLb.L$2 = null;
                c50306OLb.label = 5;
                objA00 = A02(psiUtil2, c101754p6, map2, c50306OLb, j2);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                Number number422 = c46863MTn.A00;
                String str422 = c46863MTn.A02;
                C46863MTn c46863MTn222 = new C46863MTn();
                c46863MTn222.A01 = number;
                c46863MTn222.A03 = (Map) objA00;
                c46863MTn222.A00 = number422;
                c46863MTn222.A02 = str422;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c46863MTn222;
            }
            it = (Iterator) c50306OLb.L$17;
            setA1B = (Set) c50306OLb.L$16;
            c101754p6 = (C101754p6) c50306OLb.L$15;
            ?? r73 = (List) c50306OLb.L$14;
            str3 = (String) c50306OLb.L$13;
            number2 = (Number) c50306OLb.L$12;
            num11 = (Number) c50306OLb.L$11;
            num12 = (Number) c50306OLb.L$10;
            num13 = (Number) c50306OLb.L$9;
            d2 = (Number) c50306OLb.L$8;
            num10 = (Number) c50306OLb.L$7;
            num8 = (Number) c50306OLb.L$6;
            num9 = (Number) c50306OLb.L$5;
            number3 = (Number) c50306OLb.L$4;
            l3 = (Number) c50306OLb.L$3;
            list3 = (List) c50306OLb.L$2;
            fbUserSession2 = (FbUserSession) c50306OLb.L$1;
            psiUtil2 = (PsiUtil) c50306OLb.L$0;
            C0AX.A01(objA00);
            arrayList4 = r73;
        }
        arrayList = arrayList4;
        if (it.hasNext()) {
            str2 = (String) it.next();
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c101754p6.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rARm, new L7O(c101754p6, mailboxFutureImplA042, str2, 3), false);
            c50306OLb.L$0 = psiUtil2;
            c50306OLb.L$1 = fbUserSession2;
            c50306OLb.L$2 = list3;
            c50306OLb.L$3 = l3;
            c50306OLb.L$4 = number3;
            c50306OLb.L$5 = num9;
            c50306OLb.L$6 = num8;
            c50306OLb.L$7 = num10;
            c50306OLb.L$8 = d2;
            c50306OLb.L$9 = num13;
            c50306OLb.L$10 = num12;
            c50306OLb.L$11 = num11;
            c50306OLb.L$12 = number2;
            c50306OLb.L$13 = str3;
            c50306OLb.L$14 = arrayList4;
            c50306OLb.L$15 = c101754p6;
            c50306OLb.L$16 = setA1B;
            c50306OLb.L$17 = it;
            c50306OLb.L$18 = str2;
            c50306OLb.label = 1;
            objA00 = C2C2.A00(mailboxFutureImplA042, c50306OLb);
            arrayList3 = arrayList4;
            if (objA00 == c0ay) {
                return c0ay;
            }
            collection = (Collection) ((MailboxNullable) objA00).value;
            arrayList4 = arrayList3;
            if (collection != null) {
            }
            arrayList = arrayList4;
            if (it.hasNext()) {
            }
        }
        List listA0m2 = AbstractC12100Xa.A0m(setA1B);
        C17700kr c17700kr2 = C17700kr.A00;
        Long l42 = new Long(AbstractC93754aD.A0A(l3));
        Long l52 = new Long(number3 != null ? number3.longValue() : 0L);
        Integer num142 = new Integer(C18P.A03(num9));
        Integer num152 = new Integer(C18P.A03(num8));
        Integer num162 = new Integer(C18P.A03(num10));
        Double d32 = new Double(d2 == null ? d2.doubleValue() : 0.0d);
        Integer num172 = new Integer(C18P.A03(num13));
        Integer num182 = new Integer(C18P.A03(num12));
        Integer num192 = new Integer(C18P.A03(num11));
        Integer num202 = new Integer(number2 != null ? number2.intValue() : 0);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(c101754p6, 2);
        MailboxFutureImpl mailboxFutureImplA043 = AbstractC62092re.A04(interfaceExecutorC879147rA0P2);
        C18P.A19(mailboxFutureImplA043, interfaceExecutorC879147rA0P2, new C49650Nsk(c101754p6, mailboxFutureImplA043, l42, l52, num142, num152, num162, d32, num172, num182, num192, num202, listA0m2, c17700kr2, arrayList));
        c50306OLb.L$0 = psiUtil2;
        c50306OLb.L$1 = fbUserSession2;
        c50306OLb.L$2 = c101754p6;
        c50306OLb.L$3 = null;
        c50306OLb.L$4 = null;
        c50306OLb.L$5 = null;
        c50306OLb.L$6 = null;
        c50306OLb.L$7 = null;
        c50306OLb.L$8 = null;
        c50306OLb.L$9 = null;
        c50306OLb.L$10 = null;
        c50306OLb.L$11 = null;
        c50306OLb.L$12 = null;
        c50306OLb.L$13 = null;
        c50306OLb.L$14 = null;
        c50306OLb.L$15 = null;
        c50306OLb.L$16 = null;
        c50306OLb.L$17 = null;
        c50306OLb.L$18 = null;
        c50306OLb.label = 4;
        objA00 = C2C2.A00(mailboxFutureImplA043, c50306OLb);
        if (objA00 == c0ay) {
        }
        c46863MTn = (C46863MTn) objA00;
        long j22 = Long.parseLong(((FbUserSessionImpl) fbUserSession2).A00);
        number = c46863MTn.A01;
        Map map22 = c46863MTn.A03;
        c50306OLb.L$0 = c46863MTn;
        c50306OLb.L$1 = number;
        c50306OLb.L$2 = null;
        c50306OLb.label = 5;
        objA00 = A02(psiUtil2, c101754p6, map22, c50306OLb, j22);
        if (objA00 == c0ay) {
        }
        Number number4222 = c46863MTn.A00;
        String str4222 = c46863MTn.A02;
        C46863MTn c46863MTn2222 = new C46863MTn();
        c46863MTn2222.A01 = number;
        c46863MTn2222.A03 = (Map) objA00;
        c46863MTn2222.A00 = number4222;
        c46863MTn2222.A02 = str4222;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46863MTn2222;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(FbUserSession fbUserSession, PsiUtil psiUtil, String str, Set set, InterfaceC09350Kg interfaceC09350Kg) {
        C22460Am0 c22460Am0;
        if (C22460Am0.A02(47, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(psiUtil, interfaceC09350Kg, 47);
            }
        }
        Object objA00 = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            MailboxFutureImpl mailboxFutureImplA01 = ((C79463md) AbstractC29061Hl.A06(fbUserSession, 98328)).A01(null, str, Integer.MAX_VALUE, Long.MAX_VALUE);
            c22460Am0.A01 = set;
            c22460Am0.A00 = 1;
            objA00 = C2C2.A00(mailboxFutureImplA01, c22460Am0);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            set = (Set) c22460Am0.A01;
            C0AX.A01(objA00);
        }
        ECS ecsA0e = AbstractC22352AkD.A0e(objA00);
        if (ecsA0e != null && C18N.A04(ecsA0e) > 0) {
            int iA04 = C18N.A04(ecsA0e);
            for (int i3 = 0; i3 < iA04; i3++) {
                String string = ecsA0e.mResultSet.getString(i3, 0);
                C24750yX.A0C(string);
                set.add(string);
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00bc, code lost:
    
        r23 = com.facebook.messaging.aibot.psi.util.PsiUtil.A00;
        r26 = r0.longValue();
        r6.L$0 = r8;
        r6.L$1 = r17;
        r6.L$2 = r2;
        r6.L$3 = r9;
        r6.L$4 = r3;
        r6.L$5 = r5;
        r6.L$6 = r7;
        r6.L$7 = r4;
        r6.L$8 = r0;
        r6.L$9 = null;
        r6.L$10 = null;
        r6.J$0 = r12;
        r6.label = 1;
        r11 = A05(r23, r8, r6, r26, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ed, code lost:
    
        if (r11 == r22) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ef, code lost:
    
        r10 = r17;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x014d, code lost:
    
        if (r11 != r22) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0249, code lost:
    
        if (r11 == r22) goto L63;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x024c  */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x01e3 -> B:19:0x0098). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x0249 -> B:18:0x0067). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(PsiUtil psiUtil, C101754p6 c101754p6, Map map, InterfaceC09350Kg interfaceC09350Kg, long j) {
        C50305OLa c50305OLa;
        Iterator itA12;
        String str;
        Number numberA0g;
        String str2;
        Collection collectionA0t;
        Iterator it;
        Object obj;
        Object obj2;
        Object obj3;
        String str3;
        Map map2;
        Object obj4;
        String str4;
        Number numberA0g2;
        String str5;
        String str6;
        C101754p6 c101754p62 = c101754p6;
        long j2 = j;
        if (interfaceC09350Kg instanceof C50305OLa) {
            c50305OLa = (C50305OLa) interfaceC09350Kg;
            int i = c50305OLa.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c50305OLa.label = i - Integer.MIN_VALUE;
            } else {
                c50305OLa = new C50305OLa(psiUtil, interfaceC09350Kg);
            }
        }
        Object objA04 = c50305OLa.result;
        C0AY c0ay = C0AY.A02;
        Object objA10 = c0ay;
        int i2 = c50305OLa.label;
        if (i2 == 0) {
            C0AX.A01(objA04);
            if (map == null) {
                return C05A.A0E();
            }
            objA10 = C18N.A10();
            itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
            }
            return objA10;
        }
        if (i2 == 1) {
            j2 = c50305OLa.J$0;
            numberA0g2 = (Number) c50305OLa.L$8;
            map2 = (Map) c50305OLa.L$7;
            it = (Iterator) c50305OLa.L$6;
            collectionA0t = (Collection) c50305OLa.L$5;
            numberA0g = (Number) c50305OLa.L$4;
            ?? r9 = c50305OLa.L$3;
            itA12 = (Iterator) c50305OLa.L$2;
            obj3 = (Map) c50305OLa.L$1;
            c101754p62 = (C101754p6) c50305OLa.L$0;
            C0AX.A01(objA04);
            String str7 = r9;
            PsiUtil psiUtil2 = A00;
            long jLongValue = numberA0g.longValue();
            c50305OLa.L$0 = c101754p62;
            c50305OLa.L$1 = obj3;
            c50305OLa.L$2 = itA12;
            c50305OLa.L$3 = str7;
            c50305OLa.L$4 = numberA0g;
            c50305OLa.L$5 = collectionA0t;
            c50305OLa.L$6 = it;
            c50305OLa.L$7 = map2;
            c50305OLa.L$8 = objA04;
            c50305OLa.L$9 = numberA0g2;
            c50305OLa.J$0 = j2;
            c50305OLa.label = 2;
            Object objA06 = A06(psiUtil2, c101754p62, c50305OLa, jLongValue, j2);
            if (objA06 != c0ay) {
                obj2 = objA04;
                objA04 = objA06;
                objA10 = c0ay;
                str4 = str7;
                PsiUtil psiUtil3 = A00;
                long jLongValue2 = numberA0g2.longValue();
                c50305OLa.L$0 = c101754p62;
                c50305OLa.L$1 = obj3;
                c50305OLa.L$2 = itA12;
                c50305OLa.L$3 = str4;
                c50305OLa.L$4 = numberA0g;
                c50305OLa.L$5 = collectionA0t;
                c50305OLa.L$6 = it;
                c50305OLa.L$7 = map2;
                c50305OLa.L$8 = objA04;
                c50305OLa.L$9 = obj2;
                c50305OLa.J$0 = j2;
                obj = objA04;
                c50305OLa.label = 3;
                objA04 = A03(psiUtil3, c101754p62, c50305OLa, jLongValue2);
                str3 = str4;
            }
            return c0ay;
        }
        if (i2 == 2) {
            j2 = c50305OLa.J$0;
            numberA0g2 = (Number) c50305OLa.L$9;
            obj2 = c50305OLa.L$8;
            map2 = (Map) c50305OLa.L$7;
            it = (Iterator) c50305OLa.L$6;
            collectionA0t = (Collection) c50305OLa.L$5;
            numberA0g = (Number) c50305OLa.L$4;
            ?? r92 = c50305OLa.L$3;
            itA12 = (Iterator) c50305OLa.L$2;
            obj3 = (Map) c50305OLa.L$1;
            c101754p62 = (C101754p6) c50305OLa.L$0;
            C0AX.A01(objA04);
            str4 = r92;
            PsiUtil psiUtil32 = A00;
            long jLongValue22 = numberA0g2.longValue();
            c50305OLa.L$0 = c101754p62;
            c50305OLa.L$1 = obj3;
            c50305OLa.L$2 = itA12;
            c50305OLa.L$3 = str4;
            c50305OLa.L$4 = numberA0g;
            c50305OLa.L$5 = collectionA0t;
            c50305OLa.L$6 = it;
            c50305OLa.L$7 = map2;
            c50305OLa.L$8 = objA04;
            c50305OLa.L$9 = obj2;
            c50305OLa.J$0 = j2;
            obj = objA04;
            c50305OLa.label = 3;
            objA04 = A03(psiUtil32, c101754p62, c50305OLa, jLongValue22);
            str3 = str4;
        } else {
            if (i2 != 3) {
                if (i2 != 4) {
                    throw AnonymousClass001.A0N();
                }
                j2 = c50305OLa.J$0;
                obj4 = c50305OLa.L$10;
                obj2 = c50305OLa.L$9;
                obj = c50305OLa.L$8;
                map2 = (Map) c50305OLa.L$7;
                it = (Iterator) c50305OLa.L$6;
                collectionA0t = (Collection) c50305OLa.L$5;
                numberA0g = (Number) c50305OLa.L$4;
                ?? r93 = c50305OLa.L$3;
                itA12 = (Iterator) c50305OLa.L$2;
                obj3 = (Map) c50305OLa.L$1;
                c101754p62 = (C101754p6) c50305OLa.L$0;
                C0AX.A01(objA04);
                str6 = r93;
                objA10 = obj3;
                collectionA0t.add(C05A.A05(map2, AbstractC165637oT.A10(ECE.A00(174), objA04, C18N.A17("kFTSResultSenderNameKey", obj2), C18N.A17(AbstractC93724aA.A00(159), obj), C18N.A17(ECE.A00(173), obj4))));
                String str8 = str6;
                while (it.hasNext()) {
                    map2 = (Map) it.next();
                    Object obj5 = map2.get(ECE.A00(563));
                    if ((obj5 instanceof String) && (str5 = (String) obj5) != null && (numberA0g2 = AbstractC18180ln.A0g(str5)) != null) {
                        break;
                    }
                }
                objA10.put(str8, collectionA0t);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    Object key = entryA13.getKey();
                    Object value = entryA13.getValue();
                    if (key instanceof String) {
                        String str9 = (String) key;
                        str = str9;
                        if (str9 != null) {
                            numberA0g = AbstractC18180ln.A0g(str9);
                            str2 = str9;
                        }
                        List list = !(value instanceof List) ? (List) value : null;
                        if (numberA0g == null && list != null) {
                            collectionA0t = AnonymousClass001.A0t();
                            it = list.iterator();
                            str8 = str2;
                            while (it.hasNext()) {
                            }
                            objA10.put(str8, collectionA0t);
                            while (itA12.hasNext()) {
                            }
                        }
                    } else {
                        str = null;
                    }
                    numberA0g = null;
                    str2 = str;
                    if (!(value instanceof List)) {
                    }
                    if (numberA0g == null) {
                    }
                }
                return objA10;
            }
            j2 = c50305OLa.J$0;
            obj2 = c50305OLa.L$9;
            obj = c50305OLa.L$8;
            map2 = (Map) c50305OLa.L$7;
            it = (Iterator) c50305OLa.L$6;
            collectionA0t = (Collection) c50305OLa.L$5;
            numberA0g = (Number) c50305OLa.L$4;
            ?? r94 = c50305OLa.L$3;
            itA12 = (Iterator) c50305OLa.L$2;
            obj3 = (Map) c50305OLa.L$1;
            c101754p62 = (C101754p6) c50305OLa.L$0;
            C0AX.A01(objA04);
            str3 = r94;
            obj4 = objA04;
            PsiUtil psiUtil4 = A00;
            long jLongValue3 = numberA0g.longValue();
            c50305OLa.L$0 = c101754p62;
            c50305OLa.L$1 = obj3;
            c50305OLa.L$2 = itA12;
            c50305OLa.L$3 = str3;
            c50305OLa.L$4 = numberA0g;
            c50305OLa.L$5 = collectionA0t;
            c50305OLa.L$6 = it;
            c50305OLa.L$7 = map2;
            c50305OLa.L$8 = obj;
            c50305OLa.L$9 = obj2;
            c50305OLa.L$10 = objA04;
            c50305OLa.J$0 = j2;
            c50305OLa.label = 4;
            objA04 = A04(psiUtil4, c101754p62, c50305OLa, jLongValue3);
            str6 = str3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A03(PsiUtil psiUtil, C101754p6 c101754p6, InterfaceC09350Kg interfaceC09350Kg, long j) {
        C29006Dkw c29006Dkw;
        if (C29006Dkw.A02(2, interfaceC09350Kg)) {
            c29006Dkw = (C29006Dkw) interfaceC09350Kg;
            int i = c29006Dkw.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006Dkw.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006Dkw = new C29006Dkw(psiUtil, interfaceC09350Kg, 2);
            }
        }
        Object objA00 = c29006Dkw.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006Dkw.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c101754p6.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new LBQ(9, j, c101754p6, mailboxFutureImplA04), false);
            c29006Dkw.A00 = 1;
            objA00 = C2C2.A00(mailboxFutureImplA04, c29006Dkw);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        Object obj = ((MailboxNullable) objA00).value;
        return obj == null ? "" : obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A04(PsiUtil psiUtil, C101754p6 c101754p6, InterfaceC09350Kg interfaceC09350Kg, long j) {
        C29006Dkw c29006Dkw;
        if (C29006Dkw.A02(4, interfaceC09350Kg)) {
            c29006Dkw = (C29006Dkw) interfaceC09350Kg;
            int i = c29006Dkw.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006Dkw.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006Dkw = new C29006Dkw(psiUtil, interfaceC09350Kg, 4);
            }
        }
        Object objA00 = c29006Dkw.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006Dkw.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c101754p6.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new LBQ(10, j, c101754p6, mailboxFutureImplA04), false);
            c29006Dkw.A00 = 1;
            objA00 = C2C2.A00(mailboxFutureImplA04, c29006Dkw);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        Object obj = ((MailboxNullable) objA00).value;
        return obj == null ? "" : obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A05(PsiUtil psiUtil, C101754p6 c101754p6, InterfaceC09350Kg interfaceC09350Kg, long j, long j2) {
        C29006Dkw c29006Dkw;
        if (C29006Dkw.A02(1, interfaceC09350Kg)) {
            c29006Dkw = (C29006Dkw) interfaceC09350Kg;
            int i = c29006Dkw.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006Dkw.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006Dkw = new C29006Dkw(psiUtil, interfaceC09350Kg, 1);
            }
        }
        Object objA00 = c29006Dkw.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006Dkw.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c101754p6.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new Ns5(1, j2, j, c101754p6, mailboxFutureImplA04), false);
            c29006Dkw.A00 = 1;
            objA00 = C2C2.A00(mailboxFutureImplA04, c29006Dkw);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        Object obj = ((MailboxNullable) objA00).value;
        return obj == null ? "" : obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A06(PsiUtil psiUtil, C101754p6 c101754p6, InterfaceC09350Kg interfaceC09350Kg, long j, long j2) {
        C29006Dkw c29006Dkw;
        if (C29006Dkw.A02(3, interfaceC09350Kg)) {
            c29006Dkw = (C29006Dkw) interfaceC09350Kg;
            int i = c29006Dkw.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006Dkw.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006Dkw = new C29006Dkw(psiUtil, interfaceC09350Kg, 3);
            }
        }
        Object objA00 = c29006Dkw.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006Dkw.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c101754p6.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new Ns5(2, j2, j, c101754p6, mailboxFutureImplA04), false);
            c29006Dkw.A00 = 1;
            objA00 = C2C2.A00(mailboxFutureImplA04, c29006Dkw);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        Object obj = ((MailboxNullable) objA00).value;
        return obj == null ? "" : obj;
    }

    public static final void A07(FbUserSession fbUserSession, Double d, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Long l, Long l2, String str, List list, List list2, Function1 function1) {
        C24750yX.A0I(fbUserSession, list);
        C24750yX.A0G(list2, 2);
        Integer num8 = C0RG.A00;
        AbstractC42681u7.A02(null, AbstractC43031uk.A02(num8), new PsiUtil$queryRelevantMessages$1(fbUserSession, d, num, num2, num3, num4, num5, num6, num7, l, l2, str, list, list2, null, function1), AbstractC43031uk.A06(num8), 2);
    }
}
