package p000X;

import com.facebook.messaging.graph.plugins.lifecycle.contextualprofile.ContextualProfileObserverImplementation;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.FdI, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32848FdI {
    public C33667FtV A00;

    public void A00() {
        C34073G3j c34073G3j = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c34073G3j.A03;
        c1ye.A05("messaging.profile.lifecycle.ContextualProfileLifecycleInterfaceSpec", "onProfileDismissed");
        try {
            if (C34073G3j.A00(c34073G3j)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.graph.lifecycle.contextualprofile.ContextualProfileObserverImplementation", "onProfileDismissed");
                try {
                    try {
                        ContextualProfileObserverImplementation contextualProfileObserverImplementation = c34073G3j.A02;
                        ((C181108fd) C273418w.A0D(contextualProfileObserverImplementation.A01)).A03("contact_share_cta_profile_cancel", null);
                        ((C181108fd) C273418w.A0D(contextualProfileObserverImplementation.A01)).A04("Contextual Profile Dismissed", null);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }
}
