package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import redex.C$StoreFenceHelper;

/* renamed from: X.9tC */
/* loaded from: classes5.dex */
public final class C207599tC {
    public final C200149dH A00;
    public final C273418w A01;
    public final C273418w A02 = AbstractC93734aB.A0b();
    public final C273418w A03;

    public C207599tC() {
        boolean zA1V;
        C273418w c273418wA00 = C273518x.A00(67019);
        this.A03 = c273418wA00;
        this.A01 = C273518x.A00(66688);
        C199809cQ c199809cQ = (C199809cQ) C273418w.A0D(c273418wA00);
        C188998vQ c188998vQ = (C188998vQ) C273418w.A0D(this.A01);
        if (c188998vQ.A05) {
            zA1V = c188998vQ.A04;
        } else {
            zA1V = C18N.A1V(C1DO.A09, c188998vQ.A06, 36310894792214173L);
            c188998vQ.A04 = zA1V;
            c188998vQ.A05 = true;
        }
        InterfaceC21873Abs c21166AAw = zA1V ? new C21166AAw() : new C21165AAv();
        C188998vQ c188998vQ2 = (C188998vQ) C273418w.A0D(this.A01);
        if (!c188998vQ2.A03) {
            c188998vQ2.A00 = (int) C18N.A0A(C1DO.A09, c188998vQ2.A06, 36592369768989483L);
            c188998vQ2.A03 = true;
        }
        C199419bS c199419bS = new C199419bS();
        c199419bS.A00 = c21166AAw;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C24750yX.A0G(c199809cQ, 1);
        C200149dH c200149dH = new C200149dH();
        c200149dH.A01 = c199809cQ;
        c200149dH.A00 = c199419bS;
        c200149dH.A02 = AnonymousClass001.A0w();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c200149dH;
        ((MobileConfigUnsafeContext) AbstractC93744aC.A0L(this.A02)).Ac4(36318745998670186L);
        ((MobileConfigUnsafeContext) AbstractC93744aC.A0L(this.A02)).Ac4(36318745998735723L);
    }
}
