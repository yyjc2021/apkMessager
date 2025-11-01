package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.neue.nux.plugins.interactions.mobile.impl.GoToLauncherImpl;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.MuO */
/* loaded from: classes9.dex */
public final class C48136MuO {
    public FbUserSession A00;
    public C4H2 A01;
    public C1YE A02;
    public GoToLauncherImpl A03;
    public Object A04;

    public static boolean A00(C48136MuO c48136MuO) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c48136MuO.A04 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c48136MuO.A02;
            c1ye.A02("messaging.neue.nux.interactions.mobile.impl.GoToLauncherImpl");
            try {
                try {
                    C4H2 c4h2 = c48136MuO.A01;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.neue.nux.plugins.interactions.mobile.NeueNuxInteractionsMobileKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC46733MNn.A00;
                        if (i2 != i || (bool = AbstractC46733MNn.A01) == null) {
                            if (AbstractC46733MNn.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.neue.nux.interactions.mobile.NeueNuxInteractionsMobileKillSwitch");
                                try {
                                    try {
                                        AbstractC46733MNn.A01 = true;
                                        AbstractC46733MNn.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC46733MNn.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = c48136MuO.A00;
                        C24750yX.A0G(fbUserSession, 1);
                        GoToLauncherImpl goToLauncherImpl = new GoToLauncherImpl();
                        goToLauncherImpl.A00 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c48136MuO.A03 = goToLauncherImpl;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c48136MuO.A04 = obj;
                } catch (Exception e2) {
                    c48136MuO.A04 = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c48136MuO.A04 != C1Y5.A03;
    }
}
