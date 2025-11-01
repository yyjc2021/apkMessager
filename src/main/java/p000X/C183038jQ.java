package p000X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.8jQ */
/* loaded from: classes5.dex */
public final class C183038jQ {
    public final C273418w A00;
    public final C273418w A01;
    public final C1Ae A02;
    public final C273418w A03;
    public final C273418w A04;

    public C183038jQ(C1Ae c1Ae) {
        this.A02 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A01 = C273318u.A03(interfaceC76673fl, 66739);
        this.A00 = C273318u.A03(interfaceC76673fl, 66789);
        this.A03 = C273318u.A03(interfaceC76673fl, 66740);
        this.A04 = C273318u.A03(interfaceC76673fl, 66741);
    }

    @NeverInline
    public static final C2KB A00(InterfaceC51822Ri interfaceC51822Ri, String str) {
        C24750yX.A0G(interfaceC51822Ri, 0);
        C2KB c2kb = new C2KB(System.identityHashCode(interfaceC51822Ri), AbstractC10760Rg.A0Z("ViewCompatComponent_", str));
        c2kb.A02 = interfaceC51822Ri;
        c2kb.A00 = -1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2kb;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 19, insn: 0x0095: INVOKE (r1 I:X.1GB) = 
      (r13v2 ?? I:X.94B)
      (r14v0 ?? I:com.facebook.auth.usersession.FbUserSession)
      (r15v0 ?? I:X.1s6)
      (r16v0 ?? I:X.8r6)
      (r17v0 ?? I:X.AjS)
      (r18v0 ?? I:X.8gO)
      (r19 I:X.8jP)
      (r20 I:X.8r0)
     VIRTUAL call: X.94B.A02(com.facebook.auth.usersession.FbUserSession, X.1s6, X.8r6, X.AjS, X.8gO, X.8jP, X.8r0):X.1GB A[MD:(com.facebook.auth.usersession.FbUserSession, X.1s6, X.8r6, X.AjS, X.8gO, X.8jP, X.8r0):X.1GB (m)], block:B:71:0x007d */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e2  */
    /* JADX WARN: Type inference failed for: r19v0, types: [X.8jP] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C178278Zr A01(final FbUserSession fbUserSession, C41681s6 c41681s6, final InterfaceC187048r6 interfaceC187048r6, InterfaceC22305AjS interfaceC22305AjS, final C181488gO c181488gO, C183028jP c183028jP, InterfaceC163777l0 interfaceC163777l0, final InterfaceC187018r0 interfaceC187018r0) throws Exception {
        final InterfaceC183898l1 interfaceC183898l1;
        C1GB c1gb;
        boolean z;
        ?? A02;
        InterfaceC22304AjR interfaceC22304AjR;
        final InterfaceC22305AjS interfaceC22305AjSBG0 = interfaceC22305AjS;
        boolean z2 = interfaceC163777l0 instanceof C94B;
        if (!z2) {
            z = interfaceC163777l0 instanceof InterfaceC183898l1;
            interfaceC183898l1 = (InterfaceC183898l1) interfaceC163777l0;
            if (interfaceC183898l1 != null) {
                throw AnonymousClass001.A0O();
            }
            InterfaceC51822Ri interfaceC51822RiA00 = ((C9w2) C273418w.A0D(this.A01)).A00(fbUserSession, interfaceC183898l1);
            String strA0Y = AnonymousClass001.A0Y(interfaceC183898l1);
            C24750yX.A0C(strA0Y);
            C2KB c2kbA00 = A00(interfaceC51822RiA00, strA0Y);
            if (c41681s6.A02 != null) {
                ((AbstractC63432tz) c2kbA00).A01 = c41681s6.A0O();
            }
            c2kbA00.mBuilderContextName = C1GB.getBuilderContextName(c41681s6.A0C);
            final C273418w c273418w = this.A03;
            final C273418w c273418w2 = this.A04;
            c2kbA00.A01 = new C3CP(fbUserSession, c273418w, c273418w2, interfaceC187048r6, interfaceC22305AjSBG0, c181488gO, interfaceC183898l1, interfaceC187018r0) { // from class: X.9Qg
                public final FbUserSession A00;
                public final C0M4 A01;
                public final C0M4 A02;
                public final C181488gO A03;
                public final InterfaceC183898l1 A04;
                public final InterfaceC187048r6 A05;
                public final InterfaceC22305AjS A06;
                public final InterfaceC187018r0 A07;

                {
                    C18O.A1M(c273418w, 3, c273418w2);
                    this.A00 = fbUserSession;
                    this.A04 = interfaceC183898l1;
                    this.A01 = c273418w;
                    this.A02 = c273418w2;
                    this.A03 = c181488gO;
                    this.A06 = interfaceC22305AjSBG0;
                    this.A07 = interfaceC187018r0;
                    this.A05 = interfaceC187048r6;
                }

                /* JADX WARN: Multi-variable type inference failed */
                private final void A00(View view, InterfaceC183898l1 interfaceC183898l12) {
                    FbUserSession fbUserSession2;
                    InterfaceC187018r0 interfaceC187018r02;
                    InterfaceC22305AjS interfaceC22305AjS2 = this.A06;
                    if (interfaceC22305AjS2 == null || !(interfaceC183898l12 instanceof InterfaceC163787l1)) {
                        fbUserSession2 = this.A00;
                        C181488gO c181488gO2 = this.A03;
                        interfaceC187018r02 = this.A07;
                        interfaceC183898l12.AC3(view, fbUserSession2, this.A05, c181488gO2, interfaceC187018r02);
                    } else {
                        fbUserSession2 = this.A00;
                        C181488gO c181488gO3 = this.A03;
                        interfaceC187018r02 = this.A07;
                        ((InterfaceC163787l1) interfaceC183898l12).ABx(view, fbUserSession2, this.A05, interfaceC22305AjS2, c181488gO3, interfaceC187018r02);
                    }
                    if (view instanceof InterfaceC22007Ae4) {
                        ((InterfaceC22007Ae4) view).D6v(fbUserSession2, interfaceC187018r02);
                    }
                }

                @Override // p000X.C3CP
                public /* bridge */ /* synthetic */ void A01(View view) throws Exception {
                    C1932799z c1932799z = (C1932799z) view;
                    C24750yX.A0G(c1932799z, 0);
                    try {
                        View view2 = c1932799z.A01;
                        if (view2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        A00(view2, this.A04);
                        c1932799z.A00(false);
                    } catch (Exception e) {
                        ((C208799w3) this.A02.get()).A00(this.A03.A03, e);
                        InterfaceC163777l0 interfaceC163777l02 = (InterfaceC163777l0) this.A01.get();
                        if (!(interfaceC163777l02 instanceof InterfaceC183898l1)) {
                            throw e;
                        }
                        InterfaceC183898l1 interfaceC183898l12 = (InterfaceC183898l1) interfaceC163777l02;
                        if (c1932799z.A00 == null) {
                            View viewAMC = interfaceC183898l12.AMC(c1932799z);
                            boolean z3 = false;
                            if (c1932799z.A01 != c1932799z.A02) {
                                z3 = true;
                                c1932799z.removeAllViews();
                            }
                            c1932799z.A00 = viewAMC;
                            if (z3) {
                                c1932799z.addView(viewAMC, new ViewGroup.LayoutParams(-2, -2));
                                c1932799z.A02 = viewAMC;
                            }
                        }
                        View view3 = c1932799z.A00;
                        if (view3 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        A00(view3, interfaceC183898l12);
                        c1932799z.A00(true);
                    }
                }
            };
            c2kbA00.A00 = 0;
            c1gb = c2kbA00;
            return new C178278Zr(c1gb, false);
        }
        if (!z) {
            return null;
        }
        if (!z2) {
            interfaceC183898l1 = (InterfaceC183898l1) interfaceC163777l0;
            if (interfaceC183898l1 != null) {
            }
        } else {
            if (interfaceC22305AjS == null && ((interfaceC22304AjR = c181488gO.A03.A09) == null || (interfaceC22305AjSBG0 = interfaceC22304AjR.BG0()) == null)) {
                return null;
            }
            try {
                C94B c94b = (C94B) interfaceC163777l0;
                return c94b instanceof C140936iW ? new C178278Zr(((C140936iW) c94b).A02(fbUserSession, c41681s6, interfaceC187048r6, interfaceC22305AjSBG0, c181488gO, c183028jP, interfaceC187018r0), false) : new C178278Zr(c94b.A02(fbUserSession, c41681s6, interfaceC187048r6, interfaceC22305AjSBG0, c181488gO, c183028jP, interfaceC187018r0), true);
            } catch (Exception e) {
                ((C208799w3) C273418w.A0D(this.A04)).A00(c181488gO.A03, e);
                C0M4 c0m4 = this.A00.A00;
                if (!(c0m4.get() instanceof C94B)) {
                    throw e;
                }
                InterfaceC163777l0 interfaceC163777l02 = (InterfaceC163777l0) c0m4.get();
                C24750yX.A0K(interfaceC163777l02, "null cannot be cast to non-null type com.facebook.messaging.xma.LithoStyleRenderer");
                C94B c94b2 = (C94B) interfaceC163777l02;
                boolean z3 = c94b2 instanceof C140936iW;
                C1GB c1gbA02 = c94b2.A02(fbUserSession, c41681s6, interfaceC187048r6, interfaceC22305AjSBG0, c181488gO, A02, interfaceC187018r0);
                c1gb = c1gbA02;
                if (!z3) {
                    return new C178278Zr(c1gbA02, true);
                }
            }
        }
        return new C178278Zr(c1gb, false);
    }
}
