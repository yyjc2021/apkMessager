package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.24d */
/* loaded from: classes2.dex */
public final class C468224d {
    public final C273418w A03 = C273518x.A00(67219);
    public final C273418w A09 = C273318u.A00(67914);
    public final C273418w A01 = C273518x.A00(82183);
    public final C273418w A04 = C273318u.A00(82218);
    public final C273418w A05 = C273318u.A00(82228);
    public final C273418w A08 = C273318u.A00(67401);
    public final C273418w A07 = C273318u.A00(68698);
    public final C273418w A06 = C273318u.A00(68697);
    public final C273418w A00 = C273518x.A00(67915);
    public final C273418w A02 = C273518x.A00(67917);

    public static final C22F A00(C468224d c468224d) {
        return (C22F) c468224d.A09.A00.get();
    }

    private final boolean A01(FbUserSession fbUserSession) {
        return ((C468824j) C1C7.A01(null, null, fbUserSession, 82229)).A07(((C462121l) this.A00.A00.get()).A01(), ((C469124m) C1C7.A01(null, null, fbUserSession, 82162)).A01());
    }

    private final boolean A02(FbUserSession fbUserSession) {
        return ((C462021k) C1C7.A01(null, null, fbUserSession, 82261)).A06(((C462121l) this.A00.A00.get()).A01(), ((C469124m) C1C7.A01(null, null, fbUserSession, 82162)).A01());
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0381  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer A03(FbUserSession fbUserSession) {
        String str;
        String str2;
        C0M4 c0m4 = this.A03.A00;
        if (((AnonymousClass223) c0m4.get()).A0G()) {
            C22H c22h = (C22H) this.A08.A00.get();
            C0M4 c0m42 = c22h.A03.A00;
            if (!((C468324e) c0m42.get()).A00) {
                ((C468324e) c0m42.get()).A00 = true;
                if (((FbSharedPreferences) c22h.A00.A00.get()).Ac7(AbstractC462821t.A01((C462721s) c22h.A02.A00.get(), C1DM.A7D), false)) {
                    C22B c22b = ((C22A) C1C7.A01(null, null, fbUserSession, 66213)).A00;
                    C22I c22i = new C22I();
                    C22C c22c = c22b.A04;
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = c22c.mMailboxApiHandleMetaProvider.ARm(2);
                    MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                    if (!interfaceExecutorC879147rARm.CtE(new C56234Ryi(c22c, mailboxFutureImpl, 12))) {
                        mailboxFutureImpl.cancel(false);
                    }
                    mailboxFutureImpl.addResultCallback(new C62522sM(c22i, 0));
                    c22i.A04(new C22391Akr(c22h, 2));
                }
            }
            InterfaceC90164Io interfaceC90164IoA06 = ((AnonymousClass223) c0m4.get()).A06();
            C1DO c1do = C1DO.A07;
            C24750yX.A0D(c1do);
            if (((MobileConfigUnsafeContext) interfaceC90164IoA06).AcD(c1do, 2342158735827544093L)) {
                C468624h c468624h = (C468624h) this.A02.A00.get();
                C61632qs c61632qsA00 = C468624h.A00(c468624h);
                if (!c61632qsA00.A02) {
                    Number number = (Number) c61632qsA00.A01;
                    if (number != null) {
                        C0M4 c0m43 = c468624h.A03.A00;
                        if (!C18N.A1V(c1do, AnonymousClass223.A01(c0m43), 2342158735829051430L) || C273418w.A00(c468624h.A02) >= (C18N.A0A(c1do, AnonymousClass223.A01(c0m43), 36597201591996111L) * 60000) + number.longValue()) {
                            C0M4 c0m44 = this.A00.A00;
                            C21n c21nA01 = ((C462121l) c0m44.get()).A01();
                            C21n c21nA012 = ((C462121l) c0m44.get()).A01();
                            C21n c21n = C21n.A03;
                            if (c21nA012 == c21n) {
                                C22F c22fA00 = A00(this);
                                FbSharedPreferences fbSharedPreferencesA03 = C22F.A03(c22fA00);
                                C28061Ce c28061Ce = C1DM.A6P;
                                if (!fbSharedPreferencesA03.BRj(AbstractC462821t.A01(C22F.A01(c22fA00), c28061Ce)) && ((MobileConfigUnsafeContext) ((AnonymousClass223) c0m4.get()).A06()).AcD(c1do, 36315726624139371L) && ((MobileConfigUnsafeContext) ((AnonymousClass223) c0m4.get()).A06()).AcD(c1do, 36315726624270444L)) {
                                    A00(this).A0H();
                                    C22F c22fA002 = A00(this);
                                    C48c c48cA02 = C22F.A02(c22fA002);
                                    c48cA02.CkB(AbstractC462821t.A00(c22fA002, c28061Ce), C22F.A00(c22fA002).now());
                                    c48cA02.commitImmediately();
                                }
                            }
                            ((C468824j) C1C7.A01(null, null, fbUserSession, 82229)).A04(((C462121l) c0m44.get()).A01());
                            if (!A00(this).A0N() || ((C468924k) this.A04.A00.get()).A00(fbUserSession, null)) {
                                C77473il c77473il = (C77473il) this.A01.A00.get();
                                Long l = c77473il.A01;
                                if (l != null) {
                                    if (((InterfaceC17960lN) c77473il.A02.A00.get()).now() - l.longValue() < 20000) {
                                        str2 = "Nux not started as we are still in 20 second nux cooldown time";
                                        C18960nH.A0E("NeueAvailabilityProvider", str2);
                                    }
                                }
                                C77483im c77483im = (C77483im) this.A07.A00.get();
                                C0M4 c0m45 = c77483im.A00.A00;
                                if (((AnonymousClass223) c0m45.get()).A0G() && !((MobileConfigUnsafeContext) ((AnonymousClass223) c0m45.get()).A06()).AcD(c1do, 36315726609786886L) && !((C22F) c77483im.A01.A00.get()).A0N()) {
                                    Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                    C24750yX.A0C(contextA00);
                                    InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
                                    FbUserSession fbUserSession2 = C19p.A07;
                                    FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                                    c77483im.A02.A00.get();
                                    C24750yX.A0G(fbUserSessionA06, 0);
                                    if ((!C469524r.A00() || !C18N.A1X(C1CO.A08(), 2342158735829313577L)) && c77483im.A04.contains(c21nA01) && ((C27546Cx8) C273418w.A0D(c77483im.A03)).A00(fbUserSessionA06) != CLT.A0F) {
                                        return C0RG.A00;
                                    }
                                }
                                C77493in c77493in = (C77493in) this.A06.A00.get();
                                Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                C24750yX.A0C(contextA002);
                                InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA002, null, 65552);
                                FbUserSession fbUserSession3 = C19p.A07;
                                FbUserSession fbUserSessionA062 = C1BN.A06(interfaceC90234Iy2);
                                if (((MobileConfigUnsafeContext) ((AnonymousClass223) c77493in.A00.A00.get()).A06()).AcD(c1do, 36315726609917959L)) {
                                    str = "restore nux disabled by MC";
                                } else {
                                    C0M4 c0m46 = c77493in.A01.A00;
                                    if (((C22F) c0m46.get()).A0N() && !((C22F) c0m46.get()).A0O(fbUserSessionA062)) {
                                        str = "restore flow completed";
                                    } else if (c21nA01 == null || c21nA01 == c21n) {
                                        if (((C22465Am5) c77493in.A02.A00.get()).A01(c21nA01) != EnumC22467Am7.A09) {
                                            return C0RG.A01;
                                        }
                                        if (!((C468924k) this.A04.A00.get()).A00(fbUserSession, null)) {
                                            return C0RG.A0C;
                                        }
                                        if (((C24o) this.A05.A00.get()).A00(fbUserSession, ((C469124m) C1C7.A01(null, null, fbUserSession, 82162)).A01())) {
                                            return C0RG.A0N;
                                        }
                                        if (((C469824u) C1C7.A01(null, null, fbUserSession, 67395)).A00() instanceof C22X) {
                                            return C0RG.A0j;
                                        }
                                        if (((C469624s) C1C7.A01(null, null, fbUserSession, 67396)).A00() instanceof C22X) {
                                            return C0RG.A0Y;
                                        }
                                        if (((C468824j) C1C7.A01(null, null, fbUserSession, 82229)).A06(((C462121l) c0m44.get()).A01())) {
                                            return C0RG.A0u;
                                        }
                                        if (A01(fbUserSession)) {
                                            return C0RG.A15;
                                        }
                                        if (A02(fbUserSession)) {
                                            return C0RG.A1G;
                                        }
                                    } else {
                                        str = "no backup present";
                                    }
                                }
                                C18960nH.A0E("RestoreAvailabilityChecker", str);
                                if (!((C468924k) this.A04.A00.get()).A00(fbUserSession, null)) {
                                }
                            } else {
                                if (!((C24o) this.A05.A00.get()).A00(fbUserSession, ((C469124m) C1C7.A01(null, null, fbUserSession, 82162)).A01()) && !(((C469624s) C1C7.A01(null, null, fbUserSession, 67396)).A00() instanceof C22X) && !((C468824j) C1C7.A01(null, null, fbUserSession, 82229)).A06(((C462121l) c0m44.get()).A01()) && !A01(fbUserSession) && !A02(fbUserSession) && !(((C469824u) C1C7.A01(null, null, fbUserSession, 67395)).A00() instanceof C22X) && !A00(this).A0O(fbUserSession)) {
                                    str2 = "user completed the nux flow and no post nux flow eligible";
                                }
                                C18960nH.A0E("NeueAvailabilityProvider", str2);
                            }
                        }
                    }
                }
            }
        }
        return C0RG.A02;
    }

    public final void A04() {
        ((C77473il) C273418w.A0D(this.A01)).A00();
        A00(this).A0H();
        C22F c22fA00 = A00(this);
        C48c c48cA02 = C22F.A02(c22fA00);
        c48cA02.Co4(AbstractC462821t.A00(c22fA00, C1DM.A5z));
        c48cA02.Co4(AbstractC462821t.A00(c22fA00, C1DM.A60));
        c48cA02.Co4(AbstractC462821t.A00(c22fA00, C1DM.A61));
        c48cA02.commitImmediately();
        C468624h.A01(new C61632qs(), (C468624h) C273418w.A0D(this.A02));
    }
}
