package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.graph.plugins.lifecycle.contextualprofile.ContextualProfileObserverImplementation;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.G3j, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34073G3j {
    public FbUserSession A00;
    public C4H2 A01;
    public ContextualProfileObserverImplementation A02;
    public C1YE A03;
    public Object A04;

    public static boolean A00(C34073G3j c34073G3j) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c34073G3j.A04 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c34073G3j.A03;
            c1ye.A02("messaging.graph.lifecycle.contextualprofile.ContextualProfileObserverImplementation");
            try {
                try {
                    C4H2 c4h2 = c34073G3j.A01;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.graph.plugins.lifecycle.GraphLifecycleKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC138666eW.A00 != i || (bool = AbstractC138666eW.A01) == null) ? AbstractC138666eW.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c34073G3j.A00;
                        C24750yX.A0G(fbUserSession, 1);
                        ContextualProfileObserverImplementation contextualProfileObserverImplementation = new ContextualProfileObserverImplementation();
                        contextualProfileObserverImplementation.A00 = fbUserSession;
                        contextualProfileObserverImplementation.A01 = C273518x.A00(67951);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c34073G3j.A02 = contextualProfileObserverImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c34073G3j.A04 = obj;
                } catch (Exception e) {
                    c34073G3j.A04 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c34073G3j.A04 != C1Y5.A03;
    }
}
