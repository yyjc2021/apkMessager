package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.SingletonImmutableSet;

/* renamed from: X.5nK */
/* loaded from: classes4.dex */
public final class C121175nK {
    public final C273418w A01 = C273318u.A00(131108);
    public final C273418w A04 = C273318u.A00(131112);
    public final C273418w A08 = C273518x.A00(16518);
    public final C273418w A0B = C273318u.A00(131116);
    public final C273418w A09 = C273318u.A00(131681);
    public final C273418w A0A = C273318u.A00(131114);
    public final C273418w A06 = C273318u.A00(131115);
    public final C273418w A00 = C273518x.A00(131160);
    public final C273418w A05 = C273318u.A00(131113);
    public final C273418w A07 = C273518x.A00(131109);
    public final C273418w A03 = C273318u.A00(131691);
    public final C273418w A02 = C273518x.A00(131111);

    public final C121415nj A00(FbUserSession fbUserSession, InterstitialTrigger interstitialTrigger, InterfaceC164617mU interfaceC164617mU, String str, long j, long j2, boolean z) {
        String strAuD = interfaceC164617mU.AuD();
        long jB0T = interfaceC164617mU.B0T();
        long jBFs = interfaceC164617mU.BFs();
        C121205nN c121205nN = (C121205nN) C1C7.A02(null, fbUserSession, 131110);
        EnumC61062pl enumC61062plAeh = interfaceC164617mU.Aeh();
        C157147Yn c157147Yn = null;
        if (enumC61062plAeh != null) {
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            if (enumC61062plAeh.ordinal() != 0) {
                throw C18N.A16();
            }
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
            if (mobileConfigUnsafeContext.Ac4(36310521104957872L)) {
                c157147Yn = new C157147Yn(enumC61062plAeh, (MPO) C273418w.A0D(c121205nN.A00), mobileConfigUnsafeContext.AxI(36591996081733943L) * 60000);
            }
        }
        N1k n1k = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314854728868769L) ? new N1k((InterfaceC12540aG) this.A08.A00.get()) : null;
        SingletonImmutableSet singletonImmutableSet = new SingletonImmutableSet(interstitialTrigger);
        this.A01.A00.get();
        C24750yX.A0G(strAuD, 1);
        C121225nQ c121225nQ = new C121225nQ(fbUserSession, strAuD);
        C121235nR c121235nR = (C121235nR) this.A04.A00.get();
        C121245nS c121245nS = (C121245nS) this.A0B.A00.get();
        this.A09.A00.get();
        C119215jh c119215jh = new C119215jh(fbUserSession);
        C121255nT c121255nT = (C121255nT) this.A0A.A00.get();
        C121265nU c121265nU = (C121265nU) this.A06.A00.get();
        C121275nV c121275nV = (C121275nV) this.A07.A00.get();
        this.A03.A00.get();
        return new C121415nj(new Object((C121395nh) this.A05.A00.get()) { // from class: X.5ni
            public final C121395nh A00;

            public C121405ni(C121395nh c121395nh) {
                C24750yX.A0G(c121395nh, 1);
                this.A00 = c121395nh;
            }
        }, c157147Yn, n1k, new C121295nX((InterfaceC12540aG) this.A08.A00.get()), (C121385ng) this.A02.A00.get(), c119215jh, new C121285nW(interfaceC164617mU), c121235nR, c121255nT, c121225nQ, c121265nU, c121275nV, c121245nS, singletonImmutableSet, strAuD, str, ((InterfaceC17960lN) this.A00.A00.get()).now(), j, j2, jB0T, jBFs, z);
    }
}
