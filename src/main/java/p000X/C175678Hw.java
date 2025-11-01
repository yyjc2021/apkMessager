package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.concurrent.Executor;

/* renamed from: X.8Hw */
/* loaded from: classes5.dex */
public final class C175678Hw {
    public int A00;
    public FbUserSession A01;
    public C175488Hc A02;
    public C8HU A03;
    public C8I0 A04;
    public C40561pr A05;
    public InterfaceC89804Gu A06;
    public C49W A07;
    public boolean A08;
    public final C1Ae A0A;
    public final C273418w A0C;
    public final C273418w A0B = C273518x.A00(16424);
    public final C273418w A0D = C273518x.A00(65730);
    public final AbstractC191298zS A0F = new C191408zd(this, 7);
    public final AbstractC1919993c A09 = new C191398zc(this, 5);
    public final C175688Hx A0E = new C175688Hx(this);
    public final C4H8 A0G = new C187788sY(this, 5);

    public C175678Hw(C1Ae c1Ae) {
        this.A0A = c1Ae;
        this.A0C = C273318u.A03(c1Ae.A00.A00, 66397);
    }

    public static final void A00(final C175678Hw c175678Hw) {
        if (c175678Hw.A01 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323406006472904L)) {
            ((Executor) c175678Hw.A0D.A00.get()).execute(new Runnable() { // from class: X.8Fh
                public static final String __redex_internal_original_name = "EffectAutoApplyManagerImpl$maybeAutoApplyEffect$1";

                @Override // java.lang.Runnable
                public final void run() {
                    C175678Hw.A01(this.A00);
                }
            });
        } else {
            C273418w.A07(c175678Hw.A0B).A06(new AQ1(c175678Hw));
        }
    }

    public static final void A01(C175678Hw c175678Hw) {
        String str;
        if (c175678Hw.A08) {
            return;
        }
        FbUserSession fbUserSession = c175678Hw.A01;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            InterfaceC22260Aig interfaceC22260AigA01 = ((C8QT) AbstractC93754aD.A0m(c175678Hw.A0A, fbUserSession, 66451)).A01();
            if (interfaceC22260AigA01 == null) {
                return;
            }
            C8I3 c8i3 = C8I3.TOUCH_UP;
            if (!A02(c8i3, c175678Hw) || !interfaceC22260AigA01.BDo()) {
                return;
            }
            C273418w.A0G(c175678Hw.A0C);
            AbstractC93764aE.A0i();
            if (!C18N.A1X(C1CO.A08(), 36319218412698738L)) {
                return;
            }
            C8HU c8hu = c175678Hw.A03;
            if (c8hu == null) {
                str = "effectSharedState";
            } else {
                EffectItem effectItem = (EffectItem) AbstractC12100Xa.A0V(c8hu.A07(c8i3));
                if (effectItem == null) {
                    return;
                }
                C175488Hc c175488Hc = c175678Hw.A02;
                if (c175488Hc != null) {
                    if (c175488Hc.A0C(effectItem)) {
                        C186998qy c186998qy = new C186998qy();
                        c186998qy.A00 = effectItem;
                        Integer num = C0RG.A06;
                        c186998qy.A01 = num;
                        C2N6.A07(num, "effectTrigger");
                        interfaceC22260AigA01.Cyc(new A26(c186998qy));
                    } else {
                        C8I0 c8i0 = c175678Hw.A04;
                        if (c8i0 == null) {
                            str = "assetProxy";
                        } else {
                            c8i0.A05(null, new ACN(interfaceC22260AigA01, c175678Hw), effectItem, false);
                        }
                    }
                    c175678Hw.A08 = true;
                    return;
                }
                str = "videoExpressionLoader";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A02(C8I3 c8i3, C175678Hw c175678Hw) {
        String str;
        C49W c49w;
        C40561pr c40561pr = c175678Hw.A05;
        if (c40561pr == null) {
            str = "appModelState";
        } else {
            if (AbstractC186988qx.A02(c40561pr.A01()).callState == 0) {
                return false;
            }
            C8HU c8hu = c175678Hw.A03;
            if (c8hu == null) {
                str = "effectSharedState";
            } else {
                if (c8hu.A0C()) {
                    return false;
                }
                str = "effectSharedState";
                if (c8i3 == C8I3.FILTERS) {
                    C8HU c8hu2 = c175678Hw.A03;
                    if (c8hu2 != null) {
                        if (c8hu2.A0D()) {
                            return false;
                        }
                        if (c8i3 != C8I3.TOUCH_UP) {
                        }
                    }
                } else if (c8i3 != C8I3.TOUCH_UP) {
                    c49w = c175678Hw.A07;
                    if (c49w == null) {
                        return c49w.BYq();
                    }
                    str = "callState";
                } else {
                    C8HU c8hu3 = c175678Hw.A03;
                    if (c8hu3 != null) {
                        if (c8hu3.A0E()) {
                            return false;
                        }
                        c49w = c175678Hw.A07;
                        if (c49w == null) {
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
