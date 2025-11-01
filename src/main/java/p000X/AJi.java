package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.composer.plugin.extensions.events.ActivateExtension;
import com.facebook.messaging.publicchats.prompts.composerextension.CreatePromptExtensionExtras;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.publicchats.prompt.composer.events.ActivatePromptCreationEvent;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes5.dex */
public final class AJi implements InterfaceC164527mK {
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
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{ActivatePromptCreationEvent.class});
        this.A02 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "PromptComposerEntryPointPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof ActivatePromptCreationEvent) {
            if (!this.A03) {
                this.A03 = true;
            }
            FbUserSession fbUserSession = this.A00;
            ThreadKey threadKey = this.A01;
            C24750yX.A0G(c137236bs, 0);
            C18Q.A0W(fbUserSession, threadKey, capabilities);
            if (capabilities.A00(152)) {
                if (capabilities.A00(223) || C18N.A1X(C1CO.A08(), 36318990787885912L)) {
                    AbstractC167517se.A02(c137236bs, new ActivateExtension(EDJ.A00(new CreatePromptExtensionExtras(threadKey))));
                }
            }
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
