package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.send.event.MessageSentEvent;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes5.dex */
public final class AJg implements InterfaceC164527mK {
    public FbUserSession A00;
    public ThreadKey A01;
    public HashSet A02;
    public boolean A03;

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A02;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{MessageSentEvent.class});
        this.A02 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "ArmadilloThreadSendAttemptLoggerPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof MessageSentEvent) {
            if (!this.A03) {
                this.A03 = true;
            }
            MessageSentEvent messageSentEvent = (MessageSentEvent) composerEvent;
            FbUserSession fbUserSession = this.A00;
            ThreadKey threadKey = this.A01;
            C18P.A1I(messageSentEvent, fbUserSession);
            String str = ((AbstractC187088rA) messageSentEvent.A00).A0A;
            if (threadKey == null || !threadKey.A15()) {
                return;
            }
            AbstractC93734aB.A1F(16427).execute(new HE0(fbUserSession, threadKey, str));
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
