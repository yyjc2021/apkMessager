package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.messaging.msys.thread.aibot.threadsurfing.contextmenu.AiBotThreadSurfingContextMenuFragment;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.fragment.event.OnAttachFragmentEvent;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes6.dex */
public final class DYk implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0t = AbstractC22361AkM.A0t(OnAttachFragmentEvent.class);
        this.A00 = hashSetA0t;
        return hashSetA0t;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "ThreadSurfingPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof OnAttachFragmentEvent) {
            if (!this.A01) {
                this.A01 = true;
            }
            OnAttachFragmentEvent onAttachFragmentEvent = (OnAttachFragmentEvent) composerEvent;
            C24750yX.A0I(c137236bs, onAttachFragmentEvent);
            Fragment fragment = onAttachFragmentEvent.A00;
            if (fragment instanceof AiBotThreadSurfingContextMenuFragment) {
                ((AiBotThreadSurfingContextMenuFragment) fragment).A00 = new C26949CmD(c137236bs);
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
