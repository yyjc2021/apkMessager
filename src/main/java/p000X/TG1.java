package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.zero.sdk.fb4a.ZeroSDKServiceProvider;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TG1 {
    public final C273418w A04 = C273518x.A00(49240);
    public final C273418w A05 = C273518x.A00(49161);
    public final C273418w A06 = C273518x.A00(16691);
    public final C273418w A03 = C273518x.A00(16582);
    public final C273418w A01 = C273318u.A00(163959);
    public final C273418w A02 = C273318u.A00(163982);
    public final C0M4 A00 = C273518x.A00(163956);

    public final void A00(FbUserSession fbUserSession, InterfaceC60105U8f interfaceC60105U8f, String str) {
        C57261Sjt c57261SjtA09;
        C24750yX.A0G(fbUserSession, 0);
        C273418w c273418w = this.A05;
        c273418w.get();
        AbstractC93744aC.A17(FbInjector.A00());
        long jAxI = ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36602329771874472L);
        c273418w.get();
        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A00(), 65552));
        boolean zA1X = C18N.A1X(C1CO.A08(), 2342163864008934291L);
        C0M4 c0m4 = this.A03.A00;
        InterfaceC78003jp interfaceC78003jp = ((ZeroSDKServiceProvider) c0m4.get()).A00;
        if (interfaceC78003jp == null || !((C58412TDu) interfaceC78003jp.getState()).A06) {
            c57261SjtA09 = ((C50e) C273418w.A0D(this.A04)).A09(fbUserSession, str);
        } else {
            C1068750f c1068750f = new C1068750f();
            C59348Tmk c59348Tmk = C59348Tmk.A00;
            U8X u8x = C50h.A00;
            C1069350m c1069350m = new C1069350m(new C1069550o(new C1069450n(c59348Tmk)), new U8X[]{u8x, c1068750f});
            C58381TCh c58381TCh = new C58381TCh(fbUserSession, this, str);
            U8X u8x2 = C50h.A02;
            TBK tbk = new TBK(c58381TCh);
            final C1069350m c1069350m2 = new C1069350m(new C59336TmY(tbk), new U8X[]{u8x, c1069350m, u8x2});
            c57261SjtA09 = (C57261Sjt) c1069350m2.get(interfaceC78003jp.getState());
            if (c57261SjtA09 == null) {
                String strA0i = C18P.A0i();
                final C30421Nt c30421Nt = ((ZeroSDKServiceProvider) c0m4.get()).A07;
                C59310Tly c59310Tly = (C59310Tly) C273418w.A0D(this.A01);
                C59338Tma c59338Tma = new C59338Tma(interfaceC60105U8f);
                Object objA0D = C273418w.A0D(this.A02);
                InterfaceC78003jp interfaceC78003jp2 = c30421Nt.A00;
                if (interfaceC78003jp2 == null || !((C58412TDu) interfaceC78003jp2.getState()).A06) {
                    throw AnonymousClass001.A0L("SubsciberGroup must be linked with a headers-enabled store");
                }
                final C59337TmZ c59337TmZ = new C59337TmZ();
                c59337TmZ.A02 = false;
                c59337TmZ.A00 = null;
                c59337TmZ.A01 = c59338Tma;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C59294Tli c59294Tli = new C59294Tli();
                c59294Tli.A01 = strA0i;
                c59294Tli.A00 = c1069350m2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C5HQ c5hqA00 = C5HO.A00(c59294Tli, c59310Tly, c30421Nt, c59337TmZ);
                if (c59337TmZ.A02) {
                    c5hqA00.A00();
                } else {
                    c59337TmZ.A00 = c5hqA00;
                }
                if (objA0D != null && jAxI > 0) {
                    AnonymousClass001.A09().postDelayed(new Runnable() { // from class: X.Tw6
                        public static final String __redex_internal_original_name = "HeadersSubscriber$$ExternalSyntheticLambda0";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C59337TmZ c59337TmZ2 = c59337TmZ;
                            Object obj = c1069350m2.get(c30421Nt.A00.getState());
                            Sfi sfi = new Sfi();
                            sfi.A00 = obj;
                            sfi.A01 = true;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c59337TmZ2.CTG(sfi);
                        }
                    }, jAxI);
                }
                SO2 so2 = new SO2();
                so2.A02 = zA1X;
                so2.A00 = str;
                so2.A01 = strA0i;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC78003jp.AOu(so2);
                return;
            }
        }
        interfaceC60105U8f.CQN(c57261SjtA09, false);
    }

    public final void A01(FbUserSession fbUserSession, InterfaceC60105U8f interfaceC60105U8f, String str) {
        C24750yX.A0G(fbUserSession, 0);
        C57261Sjt c57261SjtA09 = ((C50e) C273418w.A0D(this.A04)).A09(fbUserSession, str);
        if (c57261SjtA09 == null) {
            C0M4 c0m4 = this.A06.A00;
            if (((C40691qE) c0m4.get()).A05(C18M.A00(88)) && ((C40691qE) c0m4.get()).A05(C18M.A00(30))) {
                this.A05.get();
                if (C18N.A1X(C1CO.A08(), 36320854795371413L)) {
                    A00(fbUserSession, interfaceC60105U8f, AbstractC44809L6o.A00(566));
                    return;
                }
            }
        }
        interfaceC60105U8f.CQN(c57261SjtA09, false);
    }
}
