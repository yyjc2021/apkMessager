package p000X;

import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphservice.interfaces.Summary;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.IXb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38738IXb extends AbstractC874845h {

    @Comparable(type = 13)
    public InterfaceC140006gt A00;
    public C89744Gn A01;

    @Comparable(type = 13)
    public AbstractC52182Sx A02;

    @Comparable(type = 13)
    public C4N1 A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ENZ A04;

    public C38738IXb() {
        super("ResponseQuerySection");
    }

    @Override // p000X.AbstractC90174Ip
    public C45111yW A0P(C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AtomicReference atomicReference = ((C38730IWt) super.A03).A02;
        c45111yWA00.A03(InterfaceC140006gt.class, atomicReference != null ? atomicReference.get() : null);
        ENZ enz = this.A04;
        c45111yWA00.A03(C36791HdL.class, enz != null ? enz.A03 : null);
        ENZ enz2 = this.A04;
        c45111yWA00.A03(ViewerContext.class, enz2 != null ? enz2.A00 : null);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        C38730IWt c38730IWt = (C38730IWt) abstractC64162vT;
        C38730IWt c38730IWt2 = (C38730IWt) abstractC64162vT2;
        c38730IWt2.A00 = c38730IWt.A00;
        c38730IWt2.A02 = c38730IWt.A02;
        c38730IWt2.A01 = c38730IWt.A01;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0V(C45111yW c45111yW) {
        if (c45111yW != null) {
            this.A02 = (AbstractC52182Sx) c45111yW.A01(AbstractC52182Sx.class);
            this.A03 = (C4N1) c45111yW.A01(C4N1.class);
            this.A00 = (InterfaceC140006gt) c45111yW.A01(InterfaceC140006gt.class);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0080 A[PHI: r7
      0x0080: PHI (r7v1 boolean) = (r7v0 boolean), (r7v4 boolean) binds: [B:25:0x0075, B:27:0x007e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ad  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0X(C45201yg c45201yg, C44101wk c44101wk, int i, int i2, int i3, long j, boolean z, boolean z2) {
        C38730IWt c38730IWt = (C38730IWt) super.A03;
        ENZ enz = this.A04;
        AtomicReference atomicReference = c38730IWt.A02;
        C36943Hft c36943Hft = c38730IWt.A00;
        C36791HdL c36791HdL = enz.A03;
        if (c36791HdL != null) {
            c36943Hft = c36791HdL.A07;
        }
        InterfaceC140006gt interfaceC140006gtA02 = (InterfaceC140006gt) atomicReference.get();
        C145346qT c145346qT = (C145346qT) c36943Hft.A05.get();
        C0M4 c0m4 = c36943Hft.A03;
        c145346qT.A00((InterfaceC164907mx) c0m4.get());
        if (interfaceC140006gtA02 != null && c36791HdL != null) {
            ((C145356qU) c0m4.get()).A00();
        }
        J36 j36A00 = C36943Hft.A00(c36791HdL);
        C0M4 c0m42 = c36943Hft.A04;
        C139996gs c139996gs = (C139996gs) c0m42.get();
        if (interfaceC140006gtA02 == null && c36791HdL != null) {
            interfaceC140006gtA02 = c139996gs.A02(c36791HdL.A05);
        }
        if (interfaceC140006gtA02 != null) {
            c0m42.get();
            interfaceC140006gtA02.DD5("UI_INITIAL_LOAD");
        }
        if (j36A00 != null && interfaceC140006gtA02 != null) {
            GraphQLResult graphQLResult = enz.A02;
            if (graphQLResult != null) {
                Summary summary = ((AbstractC1519679d) graphQLResult).A02;
                if (summary == null) {
                    C36945Hfv.A00(interfaceC140006gtA02, null, EnumC36982HgW.FROM_LOCAL_CACHE, j36A00, c36943Hft.A06, j, z, z2);
                } else if (c36791HdL == null || enz.A05 != null) {
                    c36943Hft.A06.A01(interfaceC140006gtA02, summary, j36A00, j, z, z2);
                } else {
                    boolean z3 = true;
                    if (3 != c36791HdL.A00) {
                        z3 = false;
                        if (c36791HdL.A01 != -1) {
                            c36943Hft.A00 = enz;
                            if (!z3 || c36943Hft.A01) {
                                C36943Hft.A02(interfaceC140006gtA02, j36A00, c36791HdL, c36943Hft, j, z, z2);
                            } else {
                                c36943Hft.A01 = !c36791HdL.A01();
                                C36943Hft.A01(interfaceC140006gtA02, j36A00, c36791HdL, (C139996gs) c0m42.get(), ((AbstractC1519679d) graphQLResult).A00, c36943Hft.A02);
                            }
                        }
                    }
                }
            } else {
                Throwable th = enz.A05;
                if (th != null) {
                    interfaceC140006gtA02.ATA(th.getMessage());
                }
            }
        }
        if (c44101wk.A0V() != null) {
            c44101wk.A0V();
        }
    }

    @Override // p000X.AbstractC90174Ip
    public void A0a(C44101wk c44101wk) {
        C38730IWt c38730IWt = (C38730IWt) super.A03;
        InterfaceC140006gt interfaceC140006gtA02 = this.A00;
        C4N1 c4n1 = this.A03;
        C139996gs c139996gs = (C139996gs) C272118f.A01(49371);
        C36943Hft c36943Hft = new C36943Hft();
        if (interfaceC140006gtA02 == null && c4n1 != null) {
            interfaceC140006gtA02 = c139996gs.A02(c4n1);
        }
        AtomicReference atomicReference = new AtomicReference(interfaceC140006gtA02);
        AtomicBoolean atomicBooleanA10 = AbstractC93744aC.A10();
        c38730IWt.A02 = atomicReference;
        c38730IWt.A01 = atomicBooleanA10;
        c38730IWt.A00 = c36943Hft;
    }

    @Override // p000X.AbstractC90174Ip
    public boolean A0h(AbstractC874845h abstractC874845h, AbstractC874845h abstractC874845h2) {
        return true;
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        C38730IWt c38730IWt = (C38730IWt) super.A03;
        ENZ enz = this.A04;
        InterfaceC140006gt interfaceC140006gtA02 = this.A00;
        AbstractC52182Sx abstractC52182Sx = this.A02;
        AtomicReference atomicReference = c38730IWt.A02;
        C36943Hft c36943Hft = c38730IWt.A00;
        C139996gs c139996gs = (C139996gs) C272118f.A01(49371);
        C36791HdL c36791HdL = enz.A03;
        if (interfaceC140006gtA02 == null && c36791HdL != null) {
            interfaceC140006gtA02 = c139996gs.A02(c36791HdL.A05);
        }
        if (atomicReference != null && interfaceC140006gtA02 != null) {
            atomicReference.set(interfaceC140006gtA02);
        }
        if (c36791HdL != null) {
            c36943Hft = c36791HdL.A07;
        }
        if (atomicReference != null) {
            c36943Hft.A03((InterfaceC140006gt) atomicReference.get(), enz);
        }
        EnumC36982HgW enumC36982HgWA00 = AbstractC41114JcN.A00(enz);
        if (AbstractC45221yi.A00(abstractC52182Sx) && enumC36982HgWA00 != EnumC36982HgW.UNSET) {
            J36 j36A00 = C36943Hft.A00(c36791HdL);
            String strA0Z = AbstractC10760Rg.A0Z(j36A00 == null ? "" : AbstractC10760Rg.A0Z(j36A00.A00, "_"), enumC36982HgWA00 == EnumC36982HgW.FROM_NETWORK ? "nc" : "cc");
            C24750yX.A0G(strA0Z, 0);
            abstractC52182Sx.A00 = strA0Z;
            abstractC52182Sx.A01("_changeset", "_start", strA0Z);
        }
        C89744Gn c89744Gn = c44101wk.A0V() == null ? null : ((C38738IXb) c44101wk.A0V()).A01;
        Object obj = ((C112265Nr) enz).A04;
        EnumC46569MFw enumC46569MFwA01 = AbstractC41114JcN.A01(enz);
        Throwable th = enz.A05;
        EnumC36982HgW enumC36982HgWA002 = AbstractC41114JcN.A00(enz);
        JTJ jtj = new JTJ();
        jtj.A03 = obj;
        jtj.A02 = obj;
        jtj.A01 = enumC46569MFwA01;
        jtj.A04 = th;
        jtj.A00 = enumC36982HgWA002;
        return (C45141yZ) c89744Gn.A00(jtj);
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC64162vT A0j() {
        return new C38730IWt();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C38738IXb c38738IXb = (C38738IXb) abstractC874845h;
                ENZ enz = this.A04;
                ENZ enz2 = c38738IXb.A04;
                if (enz == null) {
                    if (enz2 != null) {
                        return false;
                    }
                }
                AbstractC52182Sx abstractC52182Sx = this.A02;
                AbstractC52182Sx abstractC52182Sx2 = c38738IXb.A02;
                if (abstractC52182Sx != null) {
                    if (!abstractC52182Sx.equals(abstractC52182Sx2)) {
                        return false;
                    }
                } else if (abstractC52182Sx2 != null) {
                    return false;
                }
                C4N1 c4n1 = this.A03;
                C4N1 c4n12 = c38738IXb.A03;
                if (c4n1 != null) {
                    if (!c4n1.equals(c4n12)) {
                        return false;
                    }
                } else if (c4n12 != null) {
                    return false;
                }
                InterfaceC140006gt interfaceC140006gt = this.A00;
                InterfaceC140006gt interfaceC140006gt2 = c38738IXb.A00;
                if (interfaceC140006gt != null) {
                    if (!interfaceC140006gt.equals(interfaceC140006gt2)) {
                        return false;
                    }
                } else if (interfaceC140006gt2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
