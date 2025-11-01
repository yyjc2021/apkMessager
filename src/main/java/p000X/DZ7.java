package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.contextmenu.event.ContextMenuItemTapEvent;
import com.google.common.base.Preconditions;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes6.dex */
public final class DZ7 implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final ThreadKey A02;

    public DZ7(C26975Cmd c26975Cmd) {
        ThreadKey threadKey = c26975Cmd.A00;
        Preconditions.checkNotNull(threadKey);
        this.A02 = threadKey;
        this.A00 = null;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0t = AbstractC22361AkM.A0t(ContextMenuItemTapEvent.class);
        this.A00 = hashSetA0t;
        return hashSetA0t;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "PublicChannelsComposerEventsLoggerPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof ContextMenuItemTapEvent) {
            if (!this.A01) {
                this.A01 = true;
            }
            ContextMenuItemTapEvent contextMenuItemTapEvent = (ContextMenuItemTapEvent) composerEvent;
            ThreadKey threadKey = this.A02;
            C24750yX.A0G(c137236bs, 0);
            C24750yX.A0H(contextMenuItemTapEvent, 1, threadKey);
            AbstractC93754aD.A14(c137236bs.A00);
            if (contextMenuItemTapEvent.A00.ordinal() == 5) {
                C22369AkV.A06(AbstractC165607oQ.A12(threadKey), 233, 3, 3);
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
