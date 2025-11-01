package p000X;

import com.facebook.messaging.graph.plugins.lifecycle.contactmanagement.ContactManagementObserverImplementation;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Fd8 */
/* loaded from: classes7.dex */
public final class C32841Fd8 {
    public C33649FtD A00;

    public void A00() {
        C34071G3h c34071G3h = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c34071G3h.A03;
        c1ye.A05("messaging.graph.contactmanagement.ContactManagementLifeCycleInterfaceSpec", "onRenderComplete");
        try {
            if (C34071G3h.A00(c34071G3h)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.graph.lifecycle.contactmanagement.ContactManagementObserverImplementation", "onRenderComplete");
                try {
                    try {
                        ContactManagementObserverImplementation contactManagementObserverImplementation = c34071G3h.A02;
                        ContactManagementObserverImplementation.A00(contactManagementObserverImplementation).A00("contact_render_complete", null);
                        G9Q g9qA00 = ContactManagementObserverImplementation.A00(contactManagementObserverImplementation);
                        if (g9qA00.A00 != 0) {
                            AbstractC93744aC.A0O(g9qA00.A01).flowEndSuccess(g9qA00.A00);
                            g9qA00.A00 = 0L;
                        }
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
