package p000X;

import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jca, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41125Jca {
    /* JADX WARN: Removed duplicated region for block: B:32:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AnonymousClass271 A00(C1GB c1gb, InterfaceC881248q interfaceC881248q, AbstractC40091J0f abstractC40091J0f, Integer num) {
        Integer num2;
        Integer num3;
        boolean z;
        boolean z2;
        boolean z3;
        Object c37086HiJ;
        boolean z4;
        boolean z5;
        if (abstractC40091J0f instanceof C39392IoI) {
            num2 = C0RG.A00;
            if (num != num2) {
                boolean z6 = num == C0RG.A0N;
                num3 = C0RG.A01;
                z = num == num3 || num == C0RG.A0N;
                C39392IoI c39392IoI = (C39392IoI) abstractC40091J0f;
                float f = c39392IoI.A00;
                float f2 = c39392IoI.A01;
                int i = c39392IoI.A03;
                int i2 = c39392IoI.A02;
                if (z6) {
                    z4 = true;
                    if (!z) {
                        z5 = false;
                        c37086HiJ = new C37088HiL(f, f2, 0.0f, 0.0f, i, i2, z4, z5);
                    }
                    c37086HiJ = new C37088HiL(f, f2, 0.0f, 0.0f, i, i2, z4, z4);
                } else {
                    z4 = false;
                    if (z) {
                        z5 = true;
                        c37086HiJ = new C37088HiL(f, f2, 0.0f, 0.0f, i, i2, z4, z5);
                    }
                    c37086HiJ = new C37088HiL(f, f2, 0.0f, 0.0f, i, i2, z4, z4);
                }
            }
        } else {
            if (!(abstractC40091J0f instanceof C39391IoH)) {
                throw C18N.A16();
            }
            num2 = C0RG.A00;
            if (num != num2) {
                boolean z7 = num == C0RG.A0N;
                num3 = C0RG.A01;
                z = num == num3 || num == C0RG.A0N;
                C39391IoH c39391IoH = (C39391IoH) abstractC40091J0f;
                float f3 = c39391IoH.A01;
                int i3 = c39391IoH.A02;
                float f4 = c39391IoH.A00;
                if (z7) {
                    z2 = true;
                    if (!z) {
                        z3 = false;
                        c37086HiJ = new C37086HiJ(f3, f4, i3, z2, z3);
                    }
                    c37086HiJ = new C37086HiJ(f3, f4, i3, z2, z2);
                } else {
                    z2 = false;
                    if (z) {
                        z3 = true;
                        c37086HiJ = new C37086HiJ(f3, f4, i3, z2, z3);
                    }
                    c37086HiJ = new C37086HiJ(f3, f4, i3, z2, z2);
                }
            }
        }
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A06, 0, AbstractC165627oS.A0F());
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C29X c29xA0T = AbstractC165637oT.A0T(C61672qw.A00(null, num3, 1.0f, 1), num2, c37086HiJ);
        C41681s6 c41681s6 = c2h4A0V.A00;
        AbstractC22353AkE.A1J(c41681s6, AbstractC22360AkL.A0O(c1gb, c41681s6), c2h4A0V, c29xA0T);
        return C2H5.A0Y(c41681s6AgU, c2h4A0V, c29xA00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004d, code lost:
    
        if (p000X.AbstractC12100Xa.A0E(((p000X.KKN) r1).A00) == 1) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(AnonymousClass655 anonymousClass655, AbstractC40091J0f abstractC40091J0f, Function1 function1) {
        Object objA0N;
        AnonymousClass271 anonymousClass271A00;
        Object objInvoke;
        KKM kkm;
        C1GB c1gb;
        Integer num;
        C24750yX.A0G(abstractC40091J0f, 1);
        C41681s6 c41681s6 = anonymousClass655.A00;
        C42498K9w c42498K9w = new C42498K9w();
        c42498K9w.A00 = c41681s6;
        c42498K9w.A02 = AnonymousClass001.A0t();
        c42498K9w.A01 = new C120955my(c41681s6);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(c42498K9w);
        List list = c42498K9w.A02;
        if (list.isEmpty()) {
            return;
        }
        List list2 = c42498K9w.A02;
        if (!list2.isEmpty() && list2.size() <= 1) {
            InterfaceC44161Ks5 interfaceC44161Ks5 = (InterfaceC44161Ks5) list2.get(0);
            if (!(interfaceC44161Ks5 instanceof KKM)) {
                if (!(interfaceC44161Ks5 instanceof KKN)) {
                    throw C18N.A16();
                }
            }
            InterfaceC44161Ks5 interfaceC44161Ks52 = (InterfaceC44161Ks5) c42498K9w.A02.get(0);
            if (interfaceC44161Ks52 instanceof KKM) {
                KKM kkm2 = (KKM) interfaceC44161Ks52;
                AnonymousClass655.A00(A00(kkm2.A00, c42498K9w, abstractC40091J0f, C0RG.A0N), anonymousClass655, kkm2.A01, false);
                return;
            } else {
                if (!(interfaceC44161Ks52 instanceof KKN)) {
                    throw C18N.A16();
                }
                KKN kkn = (KKN) interfaceC44161Ks52;
                AnonymousClass655.A02(anonymousClass655, kkn.A00, kkn.A01, new C36627Hac(19, abstractC40091J0f, interfaceC44161Ks52));
                return;
            }
        }
        int size = list.size();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            InterfaceC44161Ks5 interfaceC44161Ks53 = (InterfaceC44161Ks5) obj;
            boolean zA1O = AnonymousClass001.A1O(i);
            boolean zA1P = AnonymousClass001.A1P(i, size - 1);
            if (zA1O && (interfaceC44161Ks53 instanceof KKM)) {
                kkm = (KKM) interfaceC44161Ks53;
                c1gb = kkm.A00;
                num = C0RG.A00;
            } else if (zA1P && (interfaceC44161Ks53 instanceof KKM)) {
                kkm = (KKM) interfaceC44161Ks53;
                c1gb = kkm.A00;
                num = C0RG.A01;
            } else {
                if ((zA1O || zA1P) && (interfaceC44161Ks53 instanceof KKN)) {
                    KKN kkn2 = (KKN) interfaceC44161Ks53;
                    Iterable iterableA0p = kkn2.A00;
                    Object objA0P = null;
                    if (zA1O) {
                        objA0N = AbstractC12100Xa.A0N(iterableA0p);
                        iterableA0p = AbstractC12100Xa.A0o(iterableA0p, 1);
                    } else {
                        objA0N = null;
                    }
                    if (zA1P) {
                        objA0P = AbstractC12100Xa.A0P(iterableA0p);
                        iterableA0p = AbstractC12100Xa.A0p(iterableA0p, AbstractC12100Xa.A0E(iterableA0p) - 1);
                    }
                    if (objA0N != null) {
                        AnonymousClass655.A00(A00((C1GB) kkn2.A02.invoke(c42498K9w.A01, objA0N), c42498K9w, abstractC40091J0f, C0RG.A00), anonymousClass655, kkn2.A01.invoke(objA0N), false);
                    }
                    Function1 function12 = kkn2.A01;
                    AnonymousClass655.A02(anonymousClass655, iterableA0p, function12, new C36627Hac(17, abstractC40091J0f, interfaceC44161Ks53));
                    if (objA0P != null) {
                        anonymousClass271A00 = A00((C1GB) kkn2.A02.invoke(c42498K9w.A01, objA0P), c42498K9w, abstractC40091J0f, C0RG.A01);
                        objInvoke = function12.invoke(objA0P);
                        AnonymousClass655.A00(anonymousClass271A00, anonymousClass655, objInvoke, false);
                    }
                } else if (interfaceC44161Ks53 instanceof KKM) {
                    kkm = (KKM) interfaceC44161Ks53;
                    c1gb = kkm.A00;
                    num = C0RG.A0C;
                } else {
                    if (!(interfaceC44161Ks53 instanceof KKN)) {
                        throw C18N.A16();
                    }
                    C24750yX.A0K(interfaceC44161Ks53, "null cannot be cast to non-null type com.meta.foa.cds.widgets.section.CdsSectionScope.SectionCall.Children<kotlin.Any?>");
                    KKN kkn3 = (KKN) interfaceC44161Ks53;
                    AnonymousClass655.A02(anonymousClass655, kkn3.A00, kkn3.A01, new C36627Hac(18, abstractC40091J0f, interfaceC44161Ks53));
                }
                i = i2;
            }
            anonymousClass271A00 = A00(c1gb, c42498K9w, abstractC40091J0f, num);
            objInvoke = kkm.A01;
            AnonymousClass655.A00(anonymousClass271A00, anonymousClass655, objInvoke, false);
            i = i2;
        }
    }
}
