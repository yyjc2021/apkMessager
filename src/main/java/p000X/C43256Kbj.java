package p000X;

import com.google.common.collect.ImmutableList;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.ArrayList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kbj */
/* loaded from: classes8.dex */
public final class C43256Kbj implements InterfaceC17470kT {

    /* renamed from: $t */
    public final int f2485$t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final String A03;

    public C43256Kbj(Object obj, Object obj2, String str, String str2, int i) {
        this.f2485$t = i;
        this.A00 = obj2;
        this.A01 = obj;
        this.A02 = str;
        this.A03 = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x00eb A[PHI: r7 r9
      0x00eb: PHI (r7v63 X.L65) = (r7v62 X.L65), (r7v82 X.L65) binds: [B:410:0x00e8, B:385:0x006f] A[DONT_GENERATE, DONT_INLINE]
      0x00eb: PHI (r9v20 com.google.common.collect.ImmutableList) = (r9v19 com.google.common.collect.ImmutableList), (r9v25 com.google.common.collect.ImmutableList) binds: [B:410:0x00e8, B:385:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:415:0x00f0 A[PHI: r7 r9 r16
      0x00f0: PHI (r7v64 X.L65) = (r7v79 X.L65), (r7v80 X.L65), (r7v81 X.L65) binds: [B:413:0x00ed, B:388:0x007e, B:390:0x008d] A[DONT_GENERATE, DONT_INLINE]
      0x00f0: PHI (r9v21 com.google.common.collect.ImmutableList) = 
      (r9v20 com.google.common.collect.ImmutableList)
      (r9v24 com.google.common.collect.ImmutableList)
      (r9v24 com.google.common.collect.ImmutableList)
     binds: [B:413:0x00ed, B:388:0x007e, B:390:0x008d] A[DONT_GENERATE, DONT_INLINE]
      0x00f0: PHI (r16v5 java.lang.String) = (r16v4 java.lang.String), (r16v7 java.lang.String), (r16v7 java.lang.String) binds: [B:413:0x00ed, B:388:0x007e, B:390:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:416:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:567:0x03b6 A[PHI: r7 r10
      0x03b6: PHI (r7v29 X.L65) = (r7v94 X.L65), (r7v95 X.L65) binds: [B:565:0x03b3, B:547:0x035f] A[DONT_GENERATE, DONT_INLINE]
      0x03b6: PHI (r10v10 com.google.common.collect.ImmutableList) = (r10v9 com.google.common.collect.ImmutableList), (r10v15 com.google.common.collect.ImmutableList) binds: [B:565:0x03b3, B:547:0x035f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:570:0x03ba A[PHI: r7 r10 r12
      0x03ba: PHI (r7v30 X.L65) = (r7v91 X.L65), (r7v92 X.L65), (r7v93 X.L65) binds: [B:568:0x03b7, B:550:0x036e, B:552:0x037d] A[DONT_GENERATE, DONT_INLINE]
      0x03ba: PHI (r10v11 com.google.common.collect.ImmutableList) = 
      (r10v10 com.google.common.collect.ImmutableList)
      (r10v14 com.google.common.collect.ImmutableList)
      (r10v14 com.google.common.collect.ImmutableList)
     binds: [B:568:0x03b7, B:550:0x036e, B:552:0x037d] A[DONT_GENERATE, DONT_INLINE]
      0x03ba: PHI (r12v8 java.lang.String) = (r12v7 java.lang.String), (r12v10 java.lang.String), (r12v10 java.lang.String) binds: [B:568:0x03b7, B:550:0x036e, B:552:0x037d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:577:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:600:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:640:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:650:0x0599 A[PHI: r6 r18
      0x0599: PHI (r6v11 java.lang.Object) = (r6v81 java.lang.Object), (r6v82 java.lang.Object) binds: [B:649:0x0597, B:647:0x0593] A[DONT_GENERATE, DONT_INLINE]
      0x0599: PHI (r18v3 X.UDy) = (r18v0 X.UDy), (r18v4 X.UDy) binds: [B:649:0x0597, B:647:0x0593] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:669:0x0601 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:672:0x0608 A[PHI: r6 r18
      0x0608: PHI (r6v7 java.lang.Object) = 
      (r6v85 java.lang.Object)
      (r6v86 java.lang.Object)
      (r6v87 java.lang.Object)
      (r6v88 java.lang.Object)
      (r6v89 java.lang.Object)
     binds: [B:649:0x0597, B:651:0x05a9, B:653:0x05bb, B:655:0x05ca, B:657:0x05d0] A[DONT_GENERATE, DONT_INLINE]
      0x0608: PHI (r18v1 X.UDy) = (r18v0 X.UDy), (r18v3 X.UDy), (r18v3 X.UDy), (r18v3 X.UDy), (r18v3 X.UDy) binds: [B:649:0x0597, B:651:0x05a9, B:653:0x05bb, B:655:0x05ca, B:657:0x05d0] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C43307Kcp c43307Kcp;
        Object obj2;
        C0AY c0ay;
        Object c41974Jss;
        Object obj3;
        InterfaceC60216UDy interfaceC60216UDyA01;
        C41908JrX c41908JrXA00;
        Object obj4;
        EnumC56818SXa enumC56818SXa;
        Object obj5;
        Object obj6;
        Object obj7;
        Object next;
        Object obj8;
        Object obj9;
        C43306Kco c43306KcoA01;
        int i;
        InterfaceC17470kT interfaceC17470kT;
        JGU jgu;
        String strA0p;
        ImmutableList immutableListA0x;
        L65 l65;
        String strA0t;
        L65 l652;
        String strA1J;
        L65 l653;
        boolean booleanValue;
        HT4 ht4;
        Object objA00;
        ArrayList arrayListA0t;
        L65 l654;
        Object objBPJ;
        L65 l65A0V;
        Object objBPJ2;
        Object objBPJ3;
        C43306Kco c43306KcoA012;
        Object objBPM;
        String strA0t2;
        C40966JZv c40966JZvA02;
        Object objAsc;
        ImmutableList immutableListA0x2;
        L65 l65A0V2;
        Object obj10;
        EnumC40036Iz2 enumC40036Iz2Amn;
        Iterator<E> it;
        Object obj11;
        Object obj12;
        Object obj13;
        InterfaceC17470kT interfaceC17470kT2;
        C43306Kco c43306Kco;
        InterfaceC17470kT interfaceC17470kT3;
        C43306Kco c43306Kco2;
        InterfaceC17470kT interfaceC17470kT4;
        C43306Kco c43306Kco3;
        InterfaceC17470kT interfaceC17470kT5;
        C43306Kco c43306Kco4;
        InterfaceC17470kT interfaceC17470kT6;
        C43307Kcp c43307Kcp2;
        InterfaceC17470kT interfaceC17470kT7;
        C43306Kco c43306Kco5;
        ImmutableList immutableListA0x3;
        L65 l655;
        String strA0t3;
        L65 l656;
        String strA1J2;
        L65 l657;
        String strA0t4;
        ImagineGeneratedMedia imagineGeneratedMediaA07;
        Object objAsc2;
        L65 l658;
        Object objBPM2;
        Object objBPM3;
        Object objBPM4;
        switch (this.f2485$t) {
            case 0:
                if (C43307Kcp.A01(35, interfaceC09350Kg)) {
                    C43307Kcp c43307Kcp3 = (C43307Kcp) interfaceC09350Kg;
                    int i2 = c43307Kcp3.A00;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        c43307Kcp3.A00 = i2 - Integer.MIN_VALUE;
                        c43307Kcp = c43307Kcp3;
                    } else {
                        c43307Kcp = new C43307Kcp(this, interfaceC09350Kg, 35);
                    }
                    obj2 = c43307Kcp.A02;
                    c0ay = C0AY.A02;
                    int i3 = c43307Kcp.A00;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    } else {
                        C0AX.A01(obj2);
                        InterfaceC17470kT interfaceC17470kT8 = (InterfaceC17470kT) this.A00;
                        JGU jgu2 = (JGU) obj;
                        if (jgu2 instanceof C25860CHg) {
                            Object obj14 = (L1Y) JGU.A01(jgu2);
                            String strA0l = null;
                            if (obj14 == null || (obj6 = (L1X) ((HT4) obj14).A0L(1844657781, I9R.class, 1779337268)) == null || (obj7 = (L1W) ((HT4) obj6).A0L(-1494237465, I9Q.class, 2132714236)) == null) {
                                obj3 = null;
                                interfaceC60216UDyA01 = U5H.A01;
                                obj5 = obj3;
                                Object obj15 = obj3;
                                if (obj14 == null) {
                                    Object obj16 = (L1X) ((HT4) obj14).A0L(1844657781, I9R.class, 1779337268);
                                    obj15 = obj5;
                                    if (obj16 != null) {
                                        Object obj17 = (L1W) ((HT4) obj16).A0L(-1494237465, I9Q.class, 2132714236);
                                        obj15 = obj5;
                                        if (obj17 != null) {
                                            L1V l1v = (L1V) ((HT4) obj17).A0S(I9P.class, 2111437305);
                                            obj15 = obj5;
                                            if (l1v != null) {
                                                L28 l28A0h = AbstractC36439HSu.A0h(l1v);
                                                obj15 = obj5;
                                                if (l28A0h != null) {
                                                    c41908JrXA00 = C41610JkQ.A01(l28A0h);
                                                    obj4 = obj5;
                                                } else {
                                                    c41908JrXA00 = C41908JrX.A00();
                                                    obj4 = obj15;
                                                }
                                                EnumC39956Ixd enumC39956Ixd = this.A02 != null ? EnumC39956Ixd.A07 : EnumC39956Ixd.A09;
                                                String str = this.A03;
                                                if (obj4 != null) {
                                                    HT4 ht42 = (HT4) obj4;
                                                    enumC56818SXa = (EnumC56818SXa) ht42.A0h(EnumC56818SXa.A0i, 110371416);
                                                    strA0l = ht42.A0l();
                                                } else {
                                                    enumC56818SXa = null;
                                                }
                                                c41974Jss = new C41974Jss(enumC39956Ixd, c41908JrXA00, enumC56818SXa, str, strA0l, U5H.A01, interfaceC60216UDyA01);
                                            }
                                        }
                                    }
                                }
                            } else {
                                Iterator<E> it2 = AbstractC22354AkF.A0q((HT4) obj7, I9O.class, -1377260065).iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        next = it2.next();
                                        Object obj18 = (L1T) ((HT4) ((L1U) next)).A0T(I9N.class, 570404689);
                                        if (C24750yX.areEqual((obj18 == null || (obj9 = (L1S) ((HT4) obj18).A0W(I9M.class, -581460035, 317679574, -681301266)) == null) ? null : ((HT4) obj9).A0t(434195637), this.A03)) {
                                        }
                                    } else {
                                        next = null;
                                    }
                                }
                                Object obj19 = (L1U) next;
                                if (obj19 != null && (obj8 = (L1T) ((HT4) obj19).A0T(I9N.class, 570404689)) != null) {
                                    Object obj20 = (L1S) ((HT4) obj8).A0W(I9M.class, -581460035, 317679574, -681301266);
                                    obj3 = obj20;
                                    if (obj20 != null) {
                                        Object obj21 = (L1R) ((HT4) obj20).A0L(107944136, I9L.class, -473270850);
                                        obj3 = obj20;
                                        if (obj21 != null) {
                                            ImmutableList immutableListA0b = ((HT4) obj21).A0b(488232402, I9K.class);
                                            ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0b);
                                            Iterator<E> it3 = immutableListA0b.iterator();
                                            while (it3.hasNext()) {
                                                Object obj22 = (L1P) ((HT4) ((L1Q) it3.next())).A0T(I9J.class, 1120614796);
                                                if (obj22 != null) {
                                                    HT4 ht43 = (HT4) obj22;
                                                    String strA0m = ht43.A0m();
                                                    if (strA0m != null) {
                                                        String strA0q = ht43.A0q();
                                                        Object obj23 = (L1O) ht43.A0L(-2065811413, I9I.class, 176712657);
                                                        String strA0n = obj23 != null ? ((HT4) obj23).A0n() : null;
                                                        C40315J9k c40315J9k = new C40315J9k();
                                                        c40315J9k.A00 = strA0m;
                                                        c40315J9k.A02 = strA0q;
                                                        c40315J9k.A01 = strA0n;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        arrayListA0y.add(c40315J9k);
                                                    }
                                                }
                                            }
                                            interfaceC60216UDyA01 = TSj.A01(arrayListA0y);
                                            obj5 = obj20;
                                            obj3 = obj20;
                                            if (interfaceC60216UDyA01 == null) {
                                            }
                                        }
                                    }
                                }
                                interfaceC60216UDyA01 = U5H.A01;
                                obj5 = obj3;
                                Object obj152 = obj3;
                                if (obj14 == null) {
                                }
                            }
                        } else {
                            C24750yX.A0K(jgu2, "null cannot be cast to non-null type com.meta.kotlin.Try.Failure<com.meta.metaai.shared.graphql.GraphQLError>");
                            String string = ((C39433Iox) jgu2).A00.toString();
                            EnumC39956Ixd enumC39956Ixd2 = this.A02 != null ? EnumC39956Ixd.A05 : EnumC39956Ixd.A02;
                            String str2 = this.A03;
                            C41908JrX c41908JrX = new C41908JrX(null, null, false, false, null, string);
                            U5H u5h = U5H.A01;
                            c41974Jss = new C41974Jss(enumC39956Ixd2, c41908JrX, null, str2, null, u5h, u5h);
                        }
                        c43307Kcp.A00 = 1;
                        c43307Kcp2 = c43307Kcp;
                        interfaceC17470kT6 = interfaceC17470kT8;
                        if (interfaceC17470kT6.emit(c41974Jss, c43307Kcp2) == c0ay) {
                            return c0ay;
                        }
                    }
                }
                return C0Es.A00;
            case 1:
                if (C43306Kco.A02(5, interfaceC09350Kg)) {
                    C43306Kco c43306Kco6 = (C43306Kco) interfaceC09350Kg;
                    int i4 = c43306Kco6.A00;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        c43306Kco6.A00 = i4 - Integer.MIN_VALUE;
                        c43306KcoA01 = c43306Kco6;
                    } else {
                        c43306KcoA01 = C43306Kco.A01(this, interfaceC09350Kg, 5);
                    }
                    obj2 = c43306KcoA01.A02;
                    c0ay = C0AY.A02;
                    int i5 = c43306KcoA01.A00;
                    i = 1;
                    if (i5 != 0) {
                        if (i5 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    } else {
                        C0AX.A01(obj2);
                        interfaceC17470kT = (InterfaceC17470kT) this.A01;
                        jgu = (JGU) obj;
                        if (jgu instanceof C25860CHg) {
                            L63 l63 = (L63) JGU.A01(jgu);
                            strA0p = null;
                            if (l63 == null || (objBPJ3 = l63.BPJ()) == null) {
                                immutableListA0x = null;
                            } else {
                                immutableListA0x = AbstractC165607oQ.A0x((HT4) objBPJ3, IB3.class, -340323263, 1958220878);
                                L33 l33 = (L33) AbstractC12100Xa.A0X(immutableListA0x);
                                if (l33 != null) {
                                    l65A0V = AbstractC36440HSv.A0V(l33);
                                }
                                objBPJ2 = l63.BPJ();
                                l65 = l65A0V;
                                if (objBPJ2 == null) {
                                    strA0t = ((HT4) objBPJ2).A0t(1270488759);
                                    l654 = l65A0V;
                                } else {
                                    strA0t = null;
                                    l654 = l65;
                                    l652 = l65;
                                    if (l63 == null) {
                                        strA1J = null;
                                        l653 = l652;
                                        if (immutableListA0x == null) {
                                            arrayListA0t = AnonymousClass001.A0t();
                                            Iterator<E> it4 = immutableListA0x.iterator();
                                            while (it4.hasNext()) {
                                                L66 l66A0W = AbstractC36440HSv.A0W((L33) it4.next());
                                                if (l66A0W != null) {
                                                    C40966JZv c40966JZvA022 = AbstractC42037JuK.A02(l66A0W, (ImageAspectRatio) this.A00, this.A02, this.A03, strA0t, strA1J);
                                                    if (c40966JZvA022 != null) {
                                                        arrayListA0t.add(c40966JZvA022);
                                                    }
                                                }
                                            }
                                            c41974Jss = AbstractC36435HSq.A18(arrayListA0t);
                                            c43306Kco5 = c43306KcoA01;
                                            interfaceC17470kT7 = interfaceC17470kT;
                                            c43306Kco5.A00 = i;
                                            c43307Kcp2 = c43306Kco5;
                                            interfaceC17470kT6 = interfaceC17470kT7;
                                            if (interfaceC17470kT6.emit(c41974Jss, c43307Kcp2) == c0ay) {
                                            }
                                        } else {
                                            if ((l653 != 0 ? l653.Amn() : null) == EnumC40036Iz2.A0S) {
                                                objA00 = ImagineError.A00(l653);
                                                c43306Kco4 = c43306KcoA01;
                                                interfaceC17470kT5 = interfaceC17470kT;
                                                c41974Jss = C39433Iox.A00(objA00);
                                                c43306Kco5 = c43306Kco4;
                                                interfaceC17470kT7 = interfaceC17470kT5;
                                                c43306Kco5.A00 = i;
                                                c43307Kcp2 = c43306Kco5;
                                                interfaceC17470kT6 = interfaceC17470kT7;
                                                if (interfaceC17470kT6.emit(c41974Jss, c43307Kcp2) == c0ay) {
                                                }
                                            } else if (l653 != 0) {
                                                ht4 = (HT4) l653;
                                                strA0p = ht4.A0p();
                                                c43306Kco3 = c43306KcoA01;
                                                interfaceC17470kT4 = interfaceC17470kT;
                                                booleanValue = ht4.getBooleanValue(1354550834);
                                                c43306Kco2 = c43306Kco3;
                                                interfaceC17470kT3 = interfaceC17470kT4;
                                                objA00 = new ImagineError.Unknown(strA0p, booleanValue);
                                                c43306Kco4 = c43306Kco2;
                                                interfaceC17470kT5 = interfaceC17470kT3;
                                                c41974Jss = C39433Iox.A00(objA00);
                                                c43306Kco5 = c43306Kco4;
                                                interfaceC17470kT7 = interfaceC17470kT5;
                                                c43306Kco5.A00 = i;
                                                c43307Kcp2 = c43306Kco5;
                                                interfaceC17470kT6 = interfaceC17470kT7;
                                                if (interfaceC17470kT6.emit(c41974Jss, c43307Kcp2) == c0ay) {
                                                }
                                            } else {
                                                booleanValue = true;
                                                c43306Kco2 = c43306KcoA01;
                                                interfaceC17470kT3 = interfaceC17470kT;
                                                objA00 = new ImagineError.Unknown(strA0p, booleanValue);
                                                c43306Kco4 = c43306Kco2;
                                                interfaceC17470kT5 = interfaceC17470kT3;
                                                c41974Jss = C39433Iox.A00(objA00);
                                                c43306Kco5 = c43306Kco4;
                                                interfaceC17470kT7 = interfaceC17470kT5;
                                                c43306Kco5.A00 = i;
                                                c43307Kcp2 = c43306Kco5;
                                                interfaceC17470kT6 = interfaceC17470kT7;
                                                if (interfaceC17470kT6.emit(c41974Jss, c43307Kcp2) == c0ay) {
                                                }
                                            }
                                        }
                                    }
                                }
                                objBPJ = l63.BPJ();
                                l652 = l654;
                                if (objBPJ == null) {
                                    L34 l34 = (L34) AbstractC36439HSu.A0P((HT4) objBPJ, IB4.class, -1253371219);
                                    l652 = l654;
                                    if (l34 != null) {
                                        strA1J = AbstractC36435HSq.A1J(l34);
                                        l653 = l654;
                                    }
                                    if (immutableListA0x == null) {
                                    }
                                }
                            }
                            L65 l659 = null;
                            l65A0V = l659;
                            l65 = l659;
                            if (l63 != null) {
                                objBPJ2 = l63.BPJ();
                                l65 = l65A0V;
                                if (objBPJ2 == null) {
                                }
                                objBPJ = l63.BPJ();
                                l652 = l654;
                                if (objBPJ == null) {
                                }
                            }
                        } else {
                            c43306Kco = c43306KcoA01;
                            interfaceC17470kT2 = interfaceC17470kT;
                            if (!(jgu instanceof C39433Iox)) {
                                throw C18N.A16();
                            }
                            c41974Jss = AbstractC42037JuK.A01(jgu);
                            c43306Kco5 = c43306Kco;
                            interfaceC17470kT7 = interfaceC17470kT2;
                            c43306Kco5.A00 = i;
                            c43307Kcp2 = c43306Kco5;
                            interfaceC17470kT6 = interfaceC17470kT7;
                            if (interfaceC17470kT6.emit(c41974Jss, c43307Kcp2) == c0ay) {
                            }
                        }
                    }
                }
                return C0Es.A00;
            case 2:
                if (C43306Kco.A02(6, interfaceC09350Kg)) {
                    C43306Kco c43306Kco7 = (C43306Kco) interfaceC09350Kg;
                    int i6 = c43306Kco7.A00;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        c43306Kco7.A00 = i6 - Integer.MIN_VALUE;
                        c43306KcoA012 = c43306Kco7;
                    } else {
                        c43306KcoA012 = C43306Kco.A01(this, interfaceC09350Kg, 6);
                    }
                    obj2 = c43306KcoA012.A02;
                    c0ay = C0AY.A02;
                    int i7 = c43306KcoA012.A00;
                    if (i7 != 0) {
                        if (i7 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    } else {
                        C0AX.A01(obj2);
                        InterfaceC17470kT interfaceC17470kT9 = (InterfaceC17470kT) this.A01;
                        JGU jgu3 = (JGU) obj;
                        if (jgu3 instanceof C25860CHg) {
                            L62 l62 = (L62) JGU.A01(jgu3);
                            if (l62 == null || (objBPM = l62.BPM()) == null) {
                                c41974Jss = C39433Iox.A00(new ImagineError.Unknown(null, true));
                            } else {
                                ImmutableList immutableListA0x4 = AbstractC165607oQ.A0x((HT4) objBPM, C38188IAz.class, -340323263, -78411722);
                                Object obj24 = (L30) AbstractC12100Xa.A0X(immutableListA0x4);
                                if (obj24 != null) {
                                    ((HT4) obj24).A0W(C38190IBb.class, -1585369940, -2065767232, -133715013);
                                }
                                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                Iterator<E> it5 = immutableListA0x4.iterator();
                                while (it5.hasNext()) {
                                    HT4 ht44 = (HT4) ((L30) it5.next());
                                    L66 l66 = (L66) ht44.A0F();
                                    if (l66 == null || (objAsc = l66.Asc()) == null || (strA0t2 = ((HT4) objAsc).A0t(158575112)) == null) {
                                        strA0t2 = this.A02;
                                    }
                                    L66 l662 = (L66) ht44.A0F();
                                    if (l662 != null && (c40966JZvA02 = AbstractC42037JuK.A02(l662, (ImageAspectRatio) this.A00, strA0t2, this.A03, null, null)) != null) {
                                        arrayListA0t2.add(c40966JZvA02);
                                    }
                                }
                                c41974Jss = AbstractC36435HSq.A18(arrayListA0t2);
                            }
                        } else {
                            if (!(jgu3 instanceof C39433Iox)) {
                                throw C18N.A16();
                            }
                            c41974Jss = AbstractC42037JuK.A01(jgu3);
                        }
                        c43306KcoA012.A00 = 1;
                        c43307Kcp2 = c43306KcoA012;
                        interfaceC17470kT6 = interfaceC17470kT9;
                        if (interfaceC17470kT6.emit(c41974Jss, c43307Kcp2) == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case 3:
                if (C43306Kco.A02(7, interfaceC09350Kg)) {
                    C43306Kco c43306Kco8 = (C43306Kco) interfaceC09350Kg;
                    int i8 = c43306Kco8.A00;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        c43306Kco8.A00 = i8 - Integer.MIN_VALUE;
                        c43306KcoA01 = c43306Kco8;
                    } else {
                        c43306KcoA01 = C43306Kco.A01(this, interfaceC09350Kg, 7);
                    }
                    obj2 = c43306KcoA01.A02;
                    c0ay = C0AY.A02;
                    int i9 = c43306KcoA01.A00;
                    i = 1;
                    if (i9 != 0) {
                        if (i9 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    } else {
                        C0AX.A01(obj2);
                        interfaceC17470kT = (InterfaceC17470kT) this.A01;
                        jgu = (JGU) obj;
                        if (jgu instanceof C25860CHg) {
                            Object obj25 = (L3A) JGU.A01(jgu);
                            if (obj25 == null || (obj11 = (L39) ((HT4) obj25).A0L(-1923988663, IBA.class, 1916510409)) == null || (obj12 = (L38) AbstractC12100Xa.A0X(AbstractC22354AkF.A0q((HT4) obj11, IB9.class, 1883920364))) == null || (obj13 = (L37) ((HT4) obj12).A0T(IB8.class, -1804623055)) == null) {
                                immutableListA0x2 = null;
                            } else {
                                immutableListA0x2 = AbstractC165607oQ.A0x((HT4) obj13, IB7.class, -340323263, 1422985727);
                                Iterator<E> it6 = immutableListA0x2.iterator();
                                while (it6.hasNext()) {
                                    L36 l36 = (L36) it6.next();
                                    if (l36 != null && (l65A0V2 = AbstractC36440HSv.A0V(l36)) != null) {
                                        arrayListA0t = AnonymousClass001.A0t();
                                        it = immutableListA0x2.iterator();
                                        while (it.hasNext()) {
                                            L66 l66A0W2 = AbstractC36440HSv.A0W((L36) it.next());
                                            if (l66A0W2 != null) {
                                                C40966JZv c40966JZvA023 = AbstractC42037JuK.A02(l66A0W2, (ImageAspectRatio) this.A00, this.A02, this.A03, null, null);
                                                if (c40966JZvA023 != null) {
                                                    arrayListA0t.add(c40966JZvA023);
                                                }
                                            }
                                        }
                                        if (l65A0V2 == null) {
                                            enumC40036Iz2Amn = l65A0V2.Amn();
                                            obj10 = l65A0V2;
                                        } else {
                                            enumC40036Iz2Amn = null;
                                            obj10 = l65A0V2;
                                        }
                                        if (enumC40036Iz2Amn == EnumC40036Iz2.A0S) {
                                            objA00 = ImagineError.A00(obj10);
                                            c43306Kco4 = c43306KcoA01;
                                            interfaceC17470kT5 = interfaceC17470kT;
                                        } else if (obj10 != null) {
                                            HT4 ht45 = (HT4) obj10;
                                            objA00 = new ImagineError.Unknown(ht45.A0p(), ht45.getBooleanValue(1354550834));
                                            c43306Kco4 = c43306KcoA01;
                                            interfaceC17470kT5 = interfaceC17470kT;
                                        } else {
                                            if (arrayListA0t == null) {
                                                objA00 = new ImagineError.Unknown(null, true);
                                                c43306Kco4 = c43306KcoA01;
                                                interfaceC17470kT5 = interfaceC17470kT;
                                            }
                                            c41974Jss = AbstractC36435HSq.A18(arrayListA0t);
                                            c43306Kco5 = c43306KcoA01;
                                            interfaceC17470kT7 = interfaceC17470kT;
                                            c43306Kco5.A00 = i;
                                            c43307Kcp2 = c43306Kco5;
                                            interfaceC17470kT6 = interfaceC17470kT7;
                                            if (interfaceC17470kT6.emit(c41974Jss, c43307Kcp2) == c0ay) {
                                            }
                                        }
                                        c41974Jss = C39433Iox.A00(objA00);
                                        c43306Kco5 = c43306Kco4;
                                        interfaceC17470kT7 = interfaceC17470kT5;
                                        c43306Kco5.A00 = i;
                                        c43307Kcp2 = c43306Kco5;
                                        interfaceC17470kT6 = interfaceC17470kT7;
                                        if (interfaceC17470kT6.emit(c41974Jss, c43307Kcp2) == c0ay) {
                                        }
                                    }
                                }
                            }
                            l65A0V2 = null;
                            if (immutableListA0x2 == null) {
                                arrayListA0t = null;
                            } else {
                                arrayListA0t = AnonymousClass001.A0t();
                                it = immutableListA0x2.iterator();
                                while (it.hasNext()) {
                                }
                                if (l65A0V2 == null) {
                                }
                                if (enumC40036Iz2Amn == EnumC40036Iz2.A0S) {
                                }
                                c41974Jss = C39433Iox.A00(objA00);
                                c43306Kco5 = c43306Kco4;
                                interfaceC17470kT7 = interfaceC17470kT5;
                                c43306Kco5.A00 = i;
                                c43307Kcp2 = c43306Kco5;
                                interfaceC17470kT6 = interfaceC17470kT7;
                                if (interfaceC17470kT6.emit(c41974Jss, c43307Kcp2) == c0ay) {
                                }
                            }
                            enumC40036Iz2Amn = null;
                            obj10 = l65A0V2;
                            if (enumC40036Iz2Amn == EnumC40036Iz2.A0S) {
                            }
                            c41974Jss = C39433Iox.A00(objA00);
                            c43306Kco5 = c43306Kco4;
                            interfaceC17470kT7 = interfaceC17470kT5;
                            c43306Kco5.A00 = i;
                            c43307Kcp2 = c43306Kco5;
                            interfaceC17470kT6 = interfaceC17470kT7;
                            if (interfaceC17470kT6.emit(c41974Jss, c43307Kcp2) == c0ay) {
                            }
                        } else {
                            c43306Kco = c43306KcoA01;
                            interfaceC17470kT2 = interfaceC17470kT;
                            if (!(jgu instanceof C39433Iox)) {
                                throw C18N.A16();
                            }
                            c41974Jss = AbstractC42037JuK.A01(jgu);
                            c43306Kco5 = c43306Kco;
                            interfaceC17470kT7 = interfaceC17470kT2;
                            c43306Kco5.A00 = i;
                            c43307Kcp2 = c43306Kco5;
                            interfaceC17470kT6 = interfaceC17470kT7;
                            if (interfaceC17470kT6.emit(c41974Jss, c43307Kcp2) == c0ay) {
                            }
                        }
                    }
                }
                return C0Es.A00;
            default:
                if (C43306Kco.A02(15, interfaceC09350Kg)) {
                    C43306Kco c43306Kco9 = (C43306Kco) interfaceC09350Kg;
                    int i10 = c43306Kco9.A00;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c43306Kco9.A00 = i10 - Integer.MIN_VALUE;
                        c43306KcoA01 = c43306Kco9;
                    } else {
                        c43306KcoA01 = C43306Kco.A01(this, interfaceC09350Kg, 15);
                    }
                    obj2 = c43306KcoA01.A02;
                    c0ay = C0AY.A02;
                    int i11 = c43306KcoA01.A00;
                    i = 1;
                    if (i11 != 0) {
                        if (i11 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    } else {
                        C0AX.A01(obj2);
                        interfaceC17470kT = (InterfaceC17470kT) this.A01;
                        jgu = (JGU) obj;
                        if (jgu instanceof C25860CHg) {
                            L62 l622 = (L62) JGU.A01(jgu);
                            if (l622 == null || (objBPM4 = l622.BPM()) == null) {
                                immutableListA0x3 = null;
                            } else {
                                immutableListA0x3 = AbstractC165607oQ.A0x((HT4) objBPM4, C38188IAz.class, -340323263, -78411722);
                                L30 l30 = (L30) AbstractC12100Xa.A0X(immutableListA0x3);
                                L65 l65A0V3 = l30 != null ? AbstractC36440HSv.A0V(l30) : null;
                                objBPM3 = l622.BPM();
                                l655 = l65A0V3;
                                if (objBPM3 == null) {
                                    strA0t3 = ((HT4) objBPM3).A0t(1270488759);
                                    l658 = l65A0V3;
                                } else {
                                    strA0t3 = null;
                                    l658 = l655;
                                    l656 = l655;
                                    if (l622 == null) {
                                        strA1J2 = null;
                                        l657 = l656;
                                        if (immutableListA0x3 == null) {
                                            arrayListA0t = AnonymousClass001.A0t();
                                            Iterator<E> it7 = immutableListA0x3.iterator();
                                            while (it7.hasNext()) {
                                                HT4 ht46 = (HT4) ((L30) it7.next());
                                                L66 l663 = (L66) ht46.A0F();
                                                if (l663 == null || (objAsc2 = l663.Asc()) == null || (strA0t4 = ((HT4) objAsc2).A0t(158575112)) == null) {
                                                    strA0t4 = this.A02;
                                                }
                                                L66 l664 = (L66) ht46.A0F();
                                                if (l664 != null && (imagineGeneratedMediaA07 = AbstractC42037JuK.A07(null, l664, (ImageAspectRatio) this.A00, null, strA0t4, this.A02, strA0t3, strA1J2, this.A03, null)) != null) {
                                                    arrayListA0t.add(imagineGeneratedMediaA07);
                                                }
                                            }
                                            c41974Jss = AbstractC36435HSq.A18(arrayListA0t);
                                            c43306Kco5 = c43306KcoA01;
                                            interfaceC17470kT7 = interfaceC17470kT;
                                            c43306Kco5.A00 = i;
                                            c43307Kcp2 = c43306Kco5;
                                            interfaceC17470kT6 = interfaceC17470kT7;
                                            if (interfaceC17470kT6.emit(c41974Jss, c43307Kcp2) == c0ay) {
                                            }
                                        } else {
                                            if ((l657 != 0 ? l657.Amn() : null) == EnumC40036Iz2.A0S) {
                                                objA00 = ImagineError.A00(l657);
                                                c43306Kco4 = c43306KcoA01;
                                                interfaceC17470kT5 = interfaceC17470kT;
                                                c41974Jss = C39433Iox.A00(objA00);
                                                c43306Kco5 = c43306Kco4;
                                                interfaceC17470kT7 = interfaceC17470kT5;
                                                c43306Kco5.A00 = i;
                                                c43307Kcp2 = c43306Kco5;
                                                interfaceC17470kT6 = interfaceC17470kT7;
                                                if (interfaceC17470kT6.emit(c41974Jss, c43307Kcp2) == c0ay) {
                                                }
                                            } else if (l657 != 0) {
                                                ht4 = (HT4) l657;
                                                strA0p = ht4.A0t(497766598);
                                                c43306Kco3 = c43306KcoA01;
                                                interfaceC17470kT4 = interfaceC17470kT;
                                                booleanValue = ht4.getBooleanValue(1354550834);
                                                c43306Kco2 = c43306Kco3;
                                                interfaceC17470kT3 = interfaceC17470kT4;
                                                objA00 = new ImagineError.Unknown(strA0p, booleanValue);
                                                c43306Kco4 = c43306Kco2;
                                                interfaceC17470kT5 = interfaceC17470kT3;
                                                c41974Jss = C39433Iox.A00(objA00);
                                                c43306Kco5 = c43306Kco4;
                                                interfaceC17470kT7 = interfaceC17470kT5;
                                                c43306Kco5.A00 = i;
                                                c43307Kcp2 = c43306Kco5;
                                                interfaceC17470kT6 = interfaceC17470kT7;
                                                if (interfaceC17470kT6.emit(c41974Jss, c43307Kcp2) == c0ay) {
                                                }
                                            } else {
                                                strA0p = null;
                                                booleanValue = true;
                                                c43306Kco2 = c43306KcoA01;
                                                interfaceC17470kT3 = interfaceC17470kT;
                                                objA00 = new ImagineError.Unknown(strA0p, booleanValue);
                                                c43306Kco4 = c43306Kco2;
                                                interfaceC17470kT5 = interfaceC17470kT3;
                                                c41974Jss = C39433Iox.A00(objA00);
                                                c43306Kco5 = c43306Kco4;
                                                interfaceC17470kT7 = interfaceC17470kT5;
                                                c43306Kco5.A00 = i;
                                                c43307Kcp2 = c43306Kco5;
                                                interfaceC17470kT6 = interfaceC17470kT7;
                                                if (interfaceC17470kT6.emit(c41974Jss, c43307Kcp2) == c0ay) {
                                                }
                                            }
                                        }
                                    }
                                }
                                objBPM2 = l622.BPM();
                                l656 = l658;
                                if (objBPM2 == null) {
                                    L31 l31 = (L31) AbstractC36439HSu.A0P((HT4) objBPM2, IB0.class, 1477807089);
                                    l656 = l658;
                                    if (l31 != null) {
                                        strA1J2 = AbstractC36435HSq.A1J(l31);
                                        l657 = l658;
                                    }
                                    if (immutableListA0x3 == null) {
                                    }
                                }
                            }
                            l655 = null;
                            if (l622 != null) {
                                objBPM3 = l622.BPM();
                                l655 = l65A0V3;
                                if (objBPM3 == null) {
                                }
                                objBPM2 = l622.BPM();
                                l656 = l658;
                                if (objBPM2 == null) {
                                }
                            }
                        } else {
                            c43306Kco = c43306KcoA01;
                            interfaceC17470kT2 = interfaceC17470kT;
                            if (!(jgu instanceof C39433Iox)) {
                                throw C18N.A16();
                            }
                            c41974Jss = AbstractC42037JuK.A01(jgu);
                            c43306Kco5 = c43306Kco;
                            interfaceC17470kT7 = interfaceC17470kT2;
                            c43306Kco5.A00 = i;
                            c43307Kcp2 = c43306Kco5;
                            interfaceC17470kT6 = interfaceC17470kT7;
                            if (interfaceC17470kT6.emit(c41974Jss, c43307Kcp2) == c0ay) {
                            }
                        }
                    }
                }
                return C0Es.A00;
        }
    }
}
