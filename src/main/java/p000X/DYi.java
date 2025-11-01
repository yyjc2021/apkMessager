package p000X;

import com.facebook.messaging.msys.thread.composer.plugin.location.events.ActivateLocation;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.audio.event.ActivateAudio;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes6.dex */
public final class DYi implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{ActivateAudio.class, ActivateLocation.class});
        this.A00 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "TriggerFgsTypeUpdatePlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if ((composerEvent instanceof ActivateAudio) || (composerEvent instanceof ActivateLocation)) {
            if (!this.A01) {
                this.A01 = true;
            }
            ((C24K) C272118f.A01(65681)).A03();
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
