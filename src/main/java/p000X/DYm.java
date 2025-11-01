package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.softinput.event.UpdateSoftInput;
import com.facebook.xapp.messaging.composer.thread.event.OnThreadClosedEvent;
import java.util.HashSet;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DYm implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{ActivateEvent.class, OnThreadClosedEvent.class});
        this.A00 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "BelowComposerSpacePlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (!(composerEvent instanceof ActivateEvent)) {
            if (composerEvent instanceof OnThreadClosedEvent) {
                if (!this.A01) {
                    this.A01 = true;
                }
                C70B c70b = (C70B) InterfaceC1518978u.A00(interfaceC1518978u, C70B.class);
                C18O.A1K(c137236bs, 0, c70b);
                if (c70b.A03) {
                    AbstractC167517se.A02(c137236bs, new UpdateSoftInput(false, c70b.A00));
                    return;
                }
                return;
            }
            return;
        }
        if (!this.A01) {
            this.A01 = true;
        }
        ActivateEvent activateEvent = (ActivateEvent) composerEvent;
        C7Jb c7Jb = (C7Jb) InterfaceC1518978u.A00(interfaceC1518978u, C7Jb.class);
        AbstractC93754aD.A1K(activateEvent, c7Jb);
        boolean z = c7Jb.A01;
        boolean zBl6 = activateEvent.Bl6();
        C7Jb c7Jb2 = new C7Jb();
        c7Jb2.A01 = zBl6;
        c7Jb2.A00 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC1518978u.Cvj(c7Jb2);
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A01) {
            return;
        }
        this.A01 = true;
    }
}
