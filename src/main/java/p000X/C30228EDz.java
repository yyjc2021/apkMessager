package p000X;

import com.facebook.messaging.contactstab.plugins.loader.activenow.ContactsTabActiveNowLoader;
import com.facebook.messaging.internalprefs.presence.MessengerInternalPresenceDebugActivity;
import com.facebook.presence.DefaultPresenceManager;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* renamed from: X.EDz */
/* loaded from: classes7.dex */
public final class C30228EDz extends AbstractC882749i {

    /* renamed from: $t */
    public final int f1630$t;
    public final Object A00;

    @NeverInline
    public C30228EDz(Object obj, int i) {
        this.f1630$t = i;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC882749i
    public void A02() {
        switch (this.f1630$t) {
            case 0:
                ((C48Q) C273418w.A0D(((C30222EDt) this.A00).A06)).DCN(C18N.A0g());
                return;
            case 1:
                ((C48Q) C273418w.A0D(((ContactsTabActiveNowLoader) this.A00).A02)).DCN(C18N.A0g());
                return;
            case 2:
                MessengerInternalPresenceDebugActivity.A1B((MessengerInternalPresenceDebugActivity) this.A00);
                return;
            case 3:
                AbstractC93734aB.A0I(((EGJ) this.A00).A1R).post(new Runnable() { // from class: X.EJq
                    public static final String __redex_internal_original_name = "MontageViewerPageFragment$6$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        EGJ.A0k((EGJ) this.A00.A00);
                    }
                });
                return;
            case 4:
                C25708C6f c25708C6f = (C25708C6f) this.A00;
                DefaultPresenceManager defaultPresenceManager = (DefaultPresenceManager) ((C46M) C273418w.A0D(c25708C6f.A05));
                C1BN.A09();
                c25708C6f.A01 = AbstractC12100Xa.A0m(DefaultPresenceManager.A08(defaultPresenceManager, true));
                ((C48Q) C273418w.A0D(c25708C6f.A03)).DCN(C18N.A0g());
                c25708C6f.A1d();
                return;
            case 5:
                C4GG c4ggA0e = C18N.A0e(C8L0.A00((C8L0) this.A00));
                while (c4ggA0e.hasNext()) {
                    ((InterfaceC22215Ahs) c4ggA0e.next()).ClA();
                }
                return;
            default:
                G5W g5w = (G5W) this.A00;
                synchronized (g5w) {
                    if (C273418w.A00(g5w.A03) > g5w.A00 + g5w.A01) {
                        Future future = g5w.A08;
                        if (future != null) {
                            future.cancel(false);
                            g5w.A08 = null;
                        }
                        G5W.A00(g5w);
                    } else if (g5w.A08 == null) {
                        g5w.A08 = AbstractC93754aD.A0z(g5w.A04).schedule(new HBK(g5w), g5w.A01, TimeUnit.MILLISECONDS);
                    }
                }
                return;
        }
    }
}
