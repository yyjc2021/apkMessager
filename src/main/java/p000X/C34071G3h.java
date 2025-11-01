package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.graph.plugins.lifecycle.contactmanagement.ContactManagementObserverImplementation;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.G3h, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34071G3h {
    public FbUserSession A00;
    public C4H2 A01;
    public ContactManagementObserverImplementation A02;
    public C1YE A03;
    public Object A04;

    public static boolean A00(C34071G3h c34071G3h) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (c34071G3h.A04 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c34071G3h.A03;
            c1ye.A02("messaging.graph.lifecycle.contactmanagement.ContactManagementObserverImplementation");
            try {
                try {
                    C4H2 c4h2 = c34071G3h.A01;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.graph.plugins.lifecycle.GraphLifecycleKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC138666eW.A00 != i || (bool = AbstractC138666eW.A01) == null) ? AbstractC138666eW.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c34071G3h.A00;
                        C24750yX.A0G(fbUserSession, 1);
                        ContactManagementObserverImplementation contactManagementObserverImplementation = new ContactManagementObserverImplementation();
                        contactManagementObserverImplementation.A00 = fbUserSession;
                        contactManagementObserverImplementation.A01 = C273518x.A00(99746);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c34071G3h.A02 = contactManagementObserverImplementation;
                        c34071G3h.A04 = C1Y5.A02;
                    } else {
                        c34071G3h.A04 = C1Y5.A03;
                    }
                } catch (Exception e) {
                    c34071G3h.A04 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c34071G3h.A04 != C1Y5.A03;
    }
}
