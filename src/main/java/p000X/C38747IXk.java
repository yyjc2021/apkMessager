package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.IXk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38747IXk extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A03;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A04;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A05;
    public C89744Gn A06;
    public C89744Gn A07;
    public C89744Gn A08;
    public C89744Gn A09;
    public C52052Sj A0A;
    public C52052Sj A0B;
    public C52052Sj A0C;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC36982HgW A0D;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C49363Nmn A0E;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC44612KzW A0F;

    @Comparable(type = 13)
    public C142556le A0G;

    @Comparable(type = 13)
    public C4N1 A0H;

    @Comparable(type = 13)
    public C36791HdL A0I;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0J;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0K;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0L;

    public C38747IXk() {
        super("BasePaginationSection");
        this.A0J = true;
        this.A00 = 1;
        this.A01 = 5;
        this.A02 = 10;
    }

    public static C1GB A00(C1GB c1gb, C44101wk c44101wk, boolean z) {
        if (z) {
            AnonymousClass273 anonymousClass273A0S = AbstractC22353AkE.A0S(c44101wk);
            anonymousClass273A0S.A19(1);
            return anonymousClass273A0S.A00;
        }
        if (C18N.A1X(C1CO.A08(), 36311955623579772L)) {
            IUM ium = new IUM();
            IG2 ig2 = new IG2(ium, c44101wk, 0, 0);
            ig2.A01 = ium;
            ig2.A00 = c44101wk;
            ium.A02 = "tail_load_spinner";
            ig2.A0D();
            return ig2.A01;
        }
        if (c1gb != null) {
            return c1gb;
        }
        IUM ium2 = new IUM();
        IG2 ig22 = new IG2(ium2, c44101wk, 0, 0);
        ig22.A01 = ium2;
        ig22.A00 = c44101wk;
        ig22.A0D();
        return ig22.A01;
    }

    public static C89744Gn A01(C44101wk c44101wk) {
        if (c44101wk.A0V() == null) {
            return null;
        }
        return ((C38747IXk) c44101wk.A0V()).A06;
    }

    public static C89744Gn A02(C44101wk c44101wk) {
        if (c44101wk.A0V() == null) {
            return null;
        }
        return ((C38747IXk) c44101wk.A0V()).A07;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1333837402:
                C2KK c2kk = (C2KK) obj;
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C44101wk c44101wk = (C44101wk) c1gf.A00;
                int i = c2kk.A04;
                float f = c2kk.A00;
                EnumC39723Its enumC39723Its = (EnumC39723Its) c89744Gn.A03[0];
                IX2 ix2 = (IX2) super.A03;
                C49363Nmn c49363Nmn = ((C38747IXk) c4aq).A0E;
                InterfaceC44612KzW interfaceC44612KzW = ix2.A01;
                AtomicBoolean atomicBoolean = ix2.A04;
                AbstractC93744aC.A17(c44101wk.A0C);
                C41592Jk8 c41592Jk8 = (C41592Jk8) C272118f.A01(98628);
                boolean z = true;
                if (!(C18N.A1X(C1CO.A08(), 36315962828859884L) && c49363Nmn == null) && (f > 50.0f || i > c41592Jk8.A00)) {
                    if (!atomicBoolean.get()) {
                        interfaceC44612KzW.BfN(c44101wk, c49363Nmn, enumC39723Its);
                    }
                    return null;
                }
                z = false;
                atomicBoolean.set(z);
                return null;
            case -714058481:
                C44101wk c44101wk2 = (C44101wk) c89744Gn.A00.A00;
                int i2 = ((JOY) obj).A00;
                IX2 ix22 = (IX2) super.A03;
                JTK jtk = ix22.A00;
                InterfaceC44612KzW interfaceC44612KzW2 = ix22.A01;
                if (i2 == 1) {
                    if (jtk.A04.get()) {
                        jtk.A03.execute(new KRD(jtk));
                    }
                    interfaceC44612KzW2.C06(c44101wk2);
                    return null;
                }
                return null;
            case 1706202311:
                AbstractC36438HSt.A1Q((C44101wk) c89744Gn.A00.A00);
                throw AnonymousClass001.A0R("dispatchEvent");
            case 1784618281:
                C44101wk c44101wk3 = (C44101wk) c89744Gn.A00.A00;
                C89744Gn c89744Gn2 = (C89744Gn) c89744Gn.A03[0];
                Object obj2 = ((C2QO) obj).A01;
                JL8 jl8 = new JL8();
                jl8.A00 = obj2;
                C2Q5 c2q5 = (C2Q5) c89744Gn2.A00(jl8);
                C2GO c2goA00 = C2GL.A00(c44101wk3);
                c2goA00.A1l(AbstractC90174Ip.A0F(c44101wk3, C38747IXk.class, "BasePaginationSection", new Object[]{obj2}, 1706202311));
                c2goA00.A2P(new C2Q6(c2q5).A00);
                return AbstractC22354AkF.A0d(c2goA00.A2N(), c2q5);
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0R(C52052Sj c52052Sj) {
        int i = c52052Sj.A02;
        if (i == -153942713) {
            C44101wk c44101wk = (C44101wk) c52052Sj.A00;
            C38747IXk c38747IXk = (C38747IXk) c52052Sj.A01;
            ((IX2) ((AbstractC874845h) c38747IXk).A03).A01.C5K(c44101wk, c38747IXk.A0E, c38747IXk.A02, c38747IXk.A00);
            return null;
        }
        if (i == 1954813542) {
            C44101wk c44101wk2 = (C44101wk) c52052Sj.A00;
            C38747IXk c38747IXk2 = (C38747IXk) c52052Sj.A01;
            ((IX2) ((AbstractC874845h) c38747IXk2).A03).A01.COc(c44101wk2, c38747IXk2.A0E, c38747IXk2.A02, c38747IXk2.A00);
            return null;
        }
        if (i == 2111713739) {
            C44101wk c44101wk3 = (C44101wk) c52052Sj.A00;
            C38747IXk c38747IXk3 = (C38747IXk) c52052Sj.A01;
            ((IX2) ((AbstractC874845h) c38747IXk3).A03).A01.C5L(c44101wk3, c38747IXk3.A0E, c38747IXk3.A02, c38747IXk3.A00);
        }
        return null;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        IX2 ix2 = (IX2) abstractC64162vT;
        IX2 ix22 = (IX2) abstractC64162vT2;
        ix22.A03 = ix2.A03;
        ix22.A04 = ix2.A04;
        ix22.A02 = ix2.A02;
        ix22.A01 = ix2.A01;
        ix22.A00 = ix2.A00;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0V(C45111yW c45111yW) {
        if (c45111yW != null) {
            this.A0I = (C36791HdL) c45111yW.A01(C36791HdL.class);
            this.A0G = (C142556le) c45111yW.A01(C142556le.class);
            this.A0H = (C4N1) c45111yW.A01(C4N1.class);
        }
    }

    @Override // p000X.AbstractC90174Ip
    public void A0X(C45201yg c45201yg, C44101wk c44101wk, int i, int i2, int i3, long j, boolean z, boolean z2) {
        IX2 ix2 = (IX2) super.A03;
        C49363Nmn c49363Nmn = this.A0E;
        JTK jtk = ix2.A00;
        InterfaceC44612KzW interfaceC44612KzW = ix2.A01;
        AtomicBoolean atomicBoolean = ix2.A03;
        interfaceC44612KzW.CPE(c45201yg, c44101wk, c49363Nmn, i, i2, i3);
        if (jtk.A04.get()) {
            jtk.A03.execute(new KRC(jtk));
        }
        if (c49363Nmn == null || c49363Nmn.A03.list.size() == 0) {
            return;
        }
        atomicBoolean.set(true);
    }

    @Override // p000X.AbstractC90174Ip
    public void A0a(C44101wk c44101wk) {
        IX2 ix2 = (IX2) super.A03;
        InterfaceC44612KzW interfaceC44612KzW = this.A0F;
        JTK jtk = (JTK) AbstractC272018e.A05(99128);
        String strA0e = C18O.A0e();
        AbstractC36438HSt.A1Q(c44101wk);
        AtomicBoolean atomicBooleanA1K = AbstractC36435HSq.A1K(false);
        AtomicBoolean atomicBooleanA1K2 = AbstractC36435HSq.A1K(false);
        if (strA0e != null) {
            ix2.A02 = strA0e;
        }
        if (interfaceC44612KzW != null) {
            ix2.A01 = interfaceC44612KzW;
        }
        if (jtk != null) {
            ix2.A00 = jtk;
        }
        ix2.A04 = atomicBooleanA1K;
        ix2.A03 = atomicBooleanA1K2;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0021  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0f(C44101wk c44101wk, int i, int i2, int i3, int i4, int i5) {
        boolean z;
        IX2 ix2 = (IX2) super.A03;
        C49363Nmn c49363Nmn = this.A0E;
        EnumC36982HgW enumC36982HgW = this.A0D;
        int i6 = this.A02;
        boolean z2 = this.A0J;
        int i7 = this.A01;
        int i8 = this.A00;
        InterfaceC44612KzW interfaceC44612KzW = ix2.A01;
        AtomicBoolean atomicBoolean = ix2.A04;
        if (z2) {
            z = enumC36982HgW != EnumC36982HgW.FROM_LOCAL_STALE_CACHE;
        }
        if (i6 <= 0) {
            i6 = 10;
        }
        if (!z || c49363Nmn == null) {
            return;
        }
        if (i2 != -1 && c49363Nmn.A03.hasNextPage) {
            interfaceC44612KzW.BjP(c44101wk, c49363Nmn, i, i2, i3);
        }
        AbstractC93744aC.A17(c44101wk.A0C);
        if (!C18N.A1X(C1CO.A08(), 36311955623514235L)) {
            if (i2 == -1 || !c49363Nmn.A03.hasNextPage || i2 + 1 < i3 - i7) {
                if (i == -1 || i + 1 > 5) {
                    return;
                }
                if (c49363Nmn.A03.hasPreviousPage) {
                }
            }
            interfaceC44612KzW.C5K(c44101wk, c49363Nmn, i6, i8);
        }
        if (atomicBoolean.get()) {
            if (i2 == -1 || !c49363Nmn.A03.hasNextPage || i2 + 1 < i3) {
                if (i == -1 || i + 1 > 1) {
                    return;
                }
                if (c49363Nmn.A03.hasPreviousPage) {
                    return;
                }
                interfaceC44612KzW.C5L(c44101wk, c49363Nmn, i6, i8);
                return;
            }
            interfaceC44612KzW.C5K(c44101wk, c49363Nmn, i6, i8);
        }
    }

    @Override // p000X.AbstractC90174Ip
    public boolean A0h(AbstractC874845h abstractC874845h, AbstractC874845h abstractC874845h2) {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01c6  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C45141yZ A0i(C44101wk c44101wk) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        C2Pu c2PuA01;
        IX2 ix2 = (IX2) super.A03;
        C49363Nmn c49363Nmn = this.A0E;
        EnumC36982HgW enumC36982HgW = this.A0D;
        C89744Gn c89744Gn = this.A05;
        C89744Gn c89744Gn2 = this.A04;
        C1GB c1gb = this.A03;
        boolean z5 = this.A0J;
        boolean z6 = this.A0L;
        boolean z7 = this.A0K;
        C36791HdL c36791HdL = this.A0I;
        C142556le c142556le = this.A0G;
        String str = ix2.A02;
        InterfaceC44612KzW interfaceC44612KzW = ix2.A01;
        if (c142556le != null) {
            try {
                c142556le.A01.execute(new KX3(AbstractC90174Ip.A0E(c44101wk, C38747IXk.class, "BasePaginationSection", -714058481), c142556le, str));
            } catch (Throwable th) {
                interfaceC44612KzW.CPF(c44101wk, c49363Nmn);
                AbstractC36438HSt.A1Q(c44101wk);
                throw th;
            }
        }
        AbstractC93744aC.A17(c44101wk.A0C);
        if (c49363Nmn == null) {
            interfaceC44612KzW.Bjg(c44101wk);
        }
        EnumC36982HgW enumC36982HgW2 = EnumC36982HgW.FROM_LOCAL_STALE_CACHE;
        if (enumC36982HgW == enumC36982HgW2 || c49363Nmn == null) {
            z = false;
        } else {
            z = true;
            if (!c49363Nmn.A03.hasNextPage) {
            }
        }
        if (enumC36982HgW == enumC36982HgW2 || c49363Nmn == null) {
            z2 = false;
        } else {
            z2 = true;
            if (!c49363Nmn.A03.hasPreviousPage) {
            }
        }
        if (enumC36982HgW == enumC36982HgW2 || c49363Nmn == null) {
            z3 = false;
        } else {
            z3 = true;
            if (!c49363Nmn.A03.isLoadingNext) {
            }
        }
        if (enumC36982HgW == enumC36982HgW2 || c49363Nmn == null) {
            z4 = false;
        } else {
            z4 = true;
            if (!c49363Nmn.A03.isLoadingPrevious) {
            }
        }
        if (C18N.A1X(C1CO.A08(), 36311955623514235L) && c49363Nmn != null && !z && !z2 && !z3 && !z4) {
            interfaceC44612KzW.C2s(c44101wk);
        }
        EnumC39723Its enumC39723Its = EnumC39723Its.NEXT;
        MI5 mi5B4J = interfaceC44612KzW.B4J(enumC39723Its);
        EnumC39723Its enumC39723Its2 = EnumC39723Its.PREVIOUS;
        MI5 mi5B4J2 = interfaceC44612KzW.B4J(enumC39723Its2);
        AbstractC36438HSt.A1Q(c44101wk);
        C89744Gn c89744Gn3 = c44101wk.A0V() == null ? null : ((C38747IXk) c44101wk.A0V()).A08;
        AbstractC36438HSt.A1Q(c44101wk);
        AbstractC36438HSt.A1Q(c44101wk);
        AbstractC36438HSt.A1Q(c44101wk);
        C89744Gn c89744GnA02 = A02(c44101wk);
        boolean zA1T = AnonymousClass001.A1T(c49363Nmn);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        AbstractC874845h abstractC874845hA01 = null;
        if (interfaceC44612KzW.ADX()) {
            if (c89744GnA02 == null || !MI5.A07.equals(mi5B4J2)) {
                C1GB c1gbA00 = A00(c1gb, c44101wk, z7);
                if (z5 && z2 && c1gbA00 != null) {
                    C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
                    ((C4DK) c51502PvA00).A00.A07 = "previousPageSpinner";
                    C2GO c2goA0e = AbstractC165607oQ.A0e(c1gbA00, c44101wk);
                    c2goA0e.A1k(AbstractC90174Ip.A0F(c44101wk, C38747IXk.class, "BasePaginationSection", new Object[]{enumC39723Its2}, -1333837402));
                    c51502PvA00.A04(c2goA0e);
                    c51502PvA00.A06(Boolean.valueOf(z6));
                    c2PuA01 = c51502PvA00.A01();
                } else {
                    c2PuA01 = null;
                }
                c45131yYA0W.A01(c2PuA01);
            } else {
                Throwable th2 = c36791HdL == null ? null : c36791HdL.A08;
                JL9 jl9 = new JL9();
                jl9.A00 = th2;
                c45131yYA0W.A01((AbstractC874845h) c89744GnA02.A00(jl9));
            }
        }
        if (c89744Gn3 == null || c89744Gn == null) {
            throw AnonymousClass001.A0L("Only accepts single render Event handler");
        }
        C2Q1 c2q1A0U = AbstractC22353AkE.A0U(c44101wk, c49363Nmn == null ? ImmutableList.m410of() : c49363Nmn.A03.list);
        c2q1A0U.A05(c89744Gn3);
        c2q1A0U.A04(c89744Gn);
        c2q1A0U.A03(c89744Gn2);
        c45131yYA0W.A01(c2q1A0U.A01());
        if (c89744GnA02 == null || !MI5.A09.equals(mi5B4J)) {
            C1GB c1gbA002 = A00(c1gb, c44101wk, z7);
            if (c1gbA002 != null) {
                if ((z5 && z) || zA1T) {
                    C51502Pv c51502PvA002 = C2Pu.A00(c44101wk);
                    ((C4DK) c51502PvA002).A00.A07 = "nextPageSpinner";
                    C2GO c2goA0e2 = AbstractC165607oQ.A0e(c1gbA002, c44101wk);
                    c2goA0e2.A1k(AbstractC90174Ip.A0F(c44101wk, C38747IXk.class, "BasePaginationSection", new Object[]{enumC39723Its}, -1333837402));
                    c51502PvA002.A04(c2goA0e2);
                    c51502PvA002.A06(Boolean.valueOf(z6));
                    abstractC874845hA01 = c51502PvA002.A01();
                }
            }
            C45141yZ c45141yZ = c45131yYA0W.A00;
            interfaceC44612KzW.CPF(c44101wk, c49363Nmn);
            if (c44101wk.A0V() != null) {
                c44101wk.A0V();
            }
            return c45141yZ;
        }
        Throwable th3 = c36791HdL != null ? c36791HdL.A08 : null;
        JL9 jl92 = new JL9();
        jl92.A00 = th3;
        abstractC874845hA01 = (AbstractC874845h) c89744GnA02.A00(jl92);
        c45131yYA0W.A01(abstractC874845hA01);
        C45141yZ c45141yZ2 = c45131yYA0W.A00;
        interfaceC44612KzW.CPF(c44101wk, c49363Nmn);
        if (c44101wk.A0V() != null) {
        }
        return c45141yZ2;
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC64162vT A0j() {
        return new IX2();
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC874845h A0k(boolean z) {
        C38747IXk c38747IXk = (C38747IXk) super.A0k(z);
        c38747IXk.A03 = AbstractC93754aD.A0R(c38747IXk.A03);
        if (!z) {
            ((AbstractC874845h) c38747IXk).A03 = new IX2();
        }
        return c38747IXk;
    }

    @Override // p000X.AbstractC874845h
    public void A0l(C41681s6 c41681s6, C44501xT c44501xT) {
        AbstractC22358AkJ.A1G(c41681s6, this.A0C, this, c44501xT);
        AbstractC22358AkJ.A1G(c41681s6, this.A0A, this, c44501xT);
        C52052Sj c52052Sj = this.A0B;
        if (c52052Sj != null) {
            AbstractC22355AkG.A1I(c41681s6, c52052Sj, this, c44501xT);
        }
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C38747IXk c38747IXk = (C38747IXk) abstractC874845h;
                if (this.A0J == c38747IXk.A0J) {
                    EnumC36982HgW enumC36982HgW = this.A0D;
                    EnumC36982HgW enumC36982HgW2 = c38747IXk.A0D;
                    if (enumC36982HgW != null) {
                        if (enumC36982HgW.equals(enumC36982HgW2)) {
                        }
                    } else if (enumC36982HgW2 != null) {
                        return false;
                    }
                    if (this.A0K == c38747IXk.A0K && this.A00 == c38747IXk.A00 && this.A0L == c38747IXk.A0L) {
                        C89744Gn c89744Gn = this.A04;
                        C89744Gn c89744Gn2 = c38747IXk.A04;
                        if (c89744Gn != null) {
                            if (!c89744Gn.isEquivalentTo(c89744Gn2)) {
                                return false;
                            }
                        } else if (c89744Gn2 != null) {
                            return false;
                        }
                        C89744Gn c89744Gn3 = this.A05;
                        C89744Gn c89744Gn4 = c38747IXk.A05;
                        if (c89744Gn3 != null) {
                            if (!c89744Gn3.isEquivalentTo(c89744Gn4)) {
                                return false;
                            }
                        } else if (c89744Gn4 != null) {
                            return false;
                        }
                        C1GB c1gb = this.A03;
                        C1GB c1gb2 = c38747IXk.A03;
                        if (c1gb != null) {
                            if (!C82753sd.A05(c1gb, c1gb2, z)) {
                                return false;
                            }
                        } else if (c1gb2 != null) {
                            return false;
                        }
                        if (this.A01 == c38747IXk.A01 && this.A02 == c38747IXk.A02) {
                            C49363Nmn c49363Nmn = this.A0E;
                            C49363Nmn c49363Nmn2 = c38747IXk.A0E;
                            if (c49363Nmn != null) {
                                if (!c49363Nmn.equals(c49363Nmn2)) {
                                    return false;
                                }
                            } else if (c49363Nmn2 != null) {
                                return false;
                            }
                            InterfaceC44612KzW interfaceC44612KzW = this.A0F;
                            InterfaceC44612KzW interfaceC44612KzW2 = c38747IXk.A0F;
                            if (interfaceC44612KzW != null) {
                                if (!interfaceC44612KzW.equals(interfaceC44612KzW2)) {
                                    return false;
                                }
                            } else if (interfaceC44612KzW2 != null) {
                                return false;
                            }
                            C36791HdL c36791HdL = this.A0I;
                            C36791HdL c36791HdL2 = c38747IXk.A0I;
                            if (c36791HdL != null) {
                                if (!c36791HdL.equals(c36791HdL2)) {
                                    return false;
                                }
                            } else if (c36791HdL2 != null) {
                                return false;
                            }
                            C142556le c142556le = this.A0G;
                            C142556le c142556le2 = c38747IXk.A0G;
                            if (c142556le != null) {
                                if (!c142556le.equals(c142556le2)) {
                                    return false;
                                }
                            } else if (c142556le2 != null) {
                                return false;
                            }
                            C4N1 c4n1 = this.A0H;
                            C4N1 c4n12 = c38747IXk.A0H;
                            if (c4n1 != null) {
                                if (!c4n1.equals(c4n12)) {
                                    return false;
                                }
                            } else if (c4n12 != null) {
                                return false;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }
}
