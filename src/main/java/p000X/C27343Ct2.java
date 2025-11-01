package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.communitycreation.navigation.impl.CommunityCreationNavigationImplementation;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ct2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27343Ct2 {
    public Context A00;
    public FbUserSession A01;
    public C4H2 A02;
    public InterfaceC875145m A03;
    public CommunityCreationNavigationImplementation A04;
    public C4CP A05;
    public C1YE A06;
    public Object A07;

    public static boolean A00(C27343Ct2 c27343Ct2) {
        boolean zBooleanValue;
        Boolean bool;
        Boolean boolBZU;
        if (c27343Ct2.A07 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c27343Ct2.A06;
            c1ye.A02("messaging.communitymessaging.communitycreation.navigation.impl.CommunityCreationNavigationImplementation");
            try {
                try {
                    C4H2 c4h2 = c27343Ct2.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.communitycreation.navigation.CommunitymessagingCommunitycreationNavigationKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = CQP.A00;
                        if (i2 != i || (bool = CQP.A01) == null) {
                            if (CQP.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.communitymessaging.communitycreation.navigation.CommunitymessagingCommunitycreationNavigationKillSwitch");
                                try {
                                    try {
                                        CQP.A01 = true;
                                        CQP.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = CQP.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        Context context = c27343Ct2.A00;
                        InterfaceC875145m interfaceC875145m = c27343Ct2.A03;
                        FbUserSession fbUserSession = c27343Ct2.A01;
                        C4CP c4cp = c27343Ct2.A05;
                        AbstractC93764aE.A0j(1, context, interfaceC875145m, fbUserSession);
                        CommunityCreationNavigationImplementation communityCreationNavigationImplementation = new CommunityCreationNavigationImplementation();
                        communityCreationNavigationImplementation.A00 = context;
                        communityCreationNavigationImplementation.A02 = interfaceC875145m;
                        communityCreationNavigationImplementation.A01 = fbUserSession;
                        communityCreationNavigationImplementation.A05 = c4cp;
                        communityCreationNavigationImplementation.A03 = AbstractC22354AkF.A0S();
                        communityCreationNavigationImplementation.A04 = C273318u.A00(82871);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c27343Ct2.A04 = communityCreationNavigationImplementation;
                        c27343Ct2.A07 = C1Y5.A02;
                    } else {
                        c27343Ct2.A07 = C1Y5.A03;
                    }
                } catch (Exception e2) {
                    c27343Ct2.A07 = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c27343Ct2.A07 != C1Y5.A03;
    }
}
