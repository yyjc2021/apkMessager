package p000X;

import com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.google.common.base.Preconditions;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.85X */
/* loaded from: classes5.dex */
public final class C85X implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final MessagingConnectionBlackoutLogger A02;

    public C85X(C85W c85w) {
        MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger = c85w.A00;
        if (messagingConnectionBlackoutLogger == null) {
            Preconditions.checkNotNull(messagingConnectionBlackoutLogger);
            throw C0RU.createAndThrow();
        }
        this.A02 = messagingConnectionBlackoutLogger;
        this.A00 = null;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(C1513872m.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "ConnectionBlackoutLogger";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof C1513872m) {
            if (!this.A01) {
                this.A01 = true;
            }
            MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger = this.A02;
            C24750yX.A0G(messagingConnectionBlackoutLogger, 0);
            Iterator it = messagingConnectionBlackoutLogger.A0I.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                MessagingConnectionBlackoutLogger.A08(messagingConnectionBlackoutLogger, new C61892rJ(iIntValue, 0, MessagingConnectionBlackoutLogger.A01(messagingConnectionBlackoutLogger, iIntValue), messagingConnectionBlackoutLogger), iIntValue);
            }
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A01) {
            return;
        }
        this.A01 = true;
    }
}
