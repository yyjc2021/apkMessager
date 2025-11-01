package p000X;

import com.facebook.messaging.communitymessaging.mccoreevents.msysthreadview.composer.activateevent.ActivateMessengerCoreEventCreationFromComposerEvent;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes5.dex */
public final class AJf implements InterfaceC164527mK {
    public ThreadKey A00;
    public MigColorScheme A01;
    public HashSet A02;
    public boolean A03;

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A02;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{ActivateMessengerCoreEventCreationFromComposerEvent.class});
        this.A02 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "MessengerGroupChatCoreEventComposerPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof ActivateMessengerCoreEventCreationFromComposerEvent) {
            if (!this.A03) {
                this.A03 = true;
            }
            MigColorScheme migColorScheme = this.A01;
            ThreadKey threadKey = this.A00;
            AbstractC93764aE.A13(c137236bs, migColorScheme, threadKey);
            ((C21081A4q) C272118f.A01(67852)).A02(c137236bs.A00, threadKey, migColorScheme, C0RG.A0j);
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A03) {
            return;
        }
        this.A03 = true;
    }
}
