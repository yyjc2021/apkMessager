package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.mobileconfig.init.MobileConfigInit;
import java.util.Set;

/* renamed from: X.51O */
/* loaded from: classes4.dex */
public final class C51O implements InterfaceC164287lt, OWB {
    public final C273418w A02;
    public final C273418w A03;
    public final Set A04;
    public final C28371Dz A05 = (C28371Dz) C272118f.A01(65728);
    public final C273418w A01 = C273518x.A00(16489);
    public final C273418w A00 = C273318u.A00(65774);

    public C51O() {
        Set setA0A = AbstractC272018e.A0A(88);
        C24750yX.A0C(setA0A);
        this.A04 = setA0A;
        this.A03 = C273518x.A00(131086);
        this.A02 = C273518x.A00(131087);
    }

    public static final void A00(FbUserSession fbUserSession, InterfaceC90144Im interfaceC90144Im, C51O c51o) {
        if (((FbUserSessionImpl) fbUserSession).A04) {
            return;
        }
        C0M4 c0m4 = c51o.A00.A00;
        synchronized (c0m4.get()) {
            if (C1F8.A00(fbUserSession)) {
                String strA00 = C18M.A00(1924);
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C272118f.A01(65775);
                C24750yX.A0K(mobileConfigUnsafeContext, strA00);
                C1B0 c1b0A00 = AbstractC98824jb.A00((C1B0) mobileConfigUnsafeContext);
                if (c1b0A00 != null) {
                    c1b0A00.A0L();
                }
            }
        }
        ((C1F8) c0m4.get()).A02(interfaceC90144Im, fbUserSession);
    }

    @Override // p000X.OWB
    public C4ZB AbL(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        this.A05.execute(C0w1.A01(new RunnableC36097HEn(fbUserSession, ((C49Q) C273418w.A0D(this.A03)).Axm(), ((C49Q) C273418w.A0D(this.A02)).Axm(), this), "MobileConfigConfigurationComponent", 0));
        return null;
    }

    @Override // p000X.OWB
    public long B0X() {
        return 14400000L;
    }

    @Override // p000X.InterfaceC164287lt
    public void D5t(InterfaceC90144Im interfaceC90144Im, int i) {
        FbUserSession fbUserSessionA0K = C18P.A0K();
        if (i == 0) {
            throw AnonymousClass001.A0L(StringFormatUtil.formatStrLocaleSafe("%d is unexpected unitType for setUpManagerForUpdate", Integer.valueOf(i)));
        }
        if (i != 1 && i != 2 && i != 3) {
            if (i == 4) {
                A00(fbUserSessionA0K, interfaceC90144Im, this);
                return;
            } else if (i != 9) {
                throw AnonymousClass001.A0L(StringFormatUtil.formatStrLocaleSafe(C18M.A00(629), Integer.valueOf(i)));
            }
        }
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSessionA0K;
        boolean z = fbUserSessionImpl.A04;
        if (z) {
            return;
        }
        C0M4 c0m4 = this.A01.A00;
        ((MobileConfigInit) c0m4.get()).updateMobileConfigManagerHolderIfNecessary(fbUserSessionImpl.A02, z);
        ((MobileConfigInit) c0m4.get()).initNetwork(interfaceC90144Im);
    }

    @Override // p000X.InterfaceC164287lt
    public boolean DHX(InterfaceC90144Im interfaceC90144Im, AnonymousClass473 anonymousClass473, int i) {
        C24750yX.A0G(anonymousClass473, 0);
        FbUserSession fbUserSession = (FbUserSession) anonymousClass473;
        if (((FbUserSessionImpl) fbUserSession).A04) {
            return false;
        }
        A00(fbUserSession, interfaceC90144Im, this);
        C94744c8 c94744c8 = new C94744c8();
        c94744c8.A03 = true;
        c94744c8.A00 = i;
        return interfaceC90144Im.updateConfigs(c94744c8);
    }

    @Override // p000X.InterfaceC164287lt
    public boolean DHk(InterfaceC90144Im interfaceC90144Im, int i) {
        D5t(interfaceC90144Im, 2);
        C94744c8 c94744c8 = new C94744c8();
        c94744c8.A03 = true;
        c94744c8.A00 = i;
        return interfaceC90144Im.updateConfigs(c94744c8);
    }
}
