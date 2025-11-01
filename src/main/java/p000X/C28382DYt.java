package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.send.event.SendMessageEvent;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.DYt, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28382DYt implements InterfaceC164527mK {
    public C27056Co7 A00;
    public C27057Co8 A01;
    public HashSet A02;
    public boolean A03;

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A02;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0t = AbstractC22361AkM.A0t(SendMessageEvent.class);
        this.A02 = hashSetA0t;
        return hashSetA0t;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "AiBotThreadFirstSendPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof SendMessageEvent) {
            if (!this.A03) {
                this.A03 = true;
            }
            C27057Co8 c27057Co8 = this.A01;
            C27056Co7 c27056Co7 = this.A00;
            boolean zA0V = C24750yX.A0V(c27057Co8, c27056Co7);
            if (c27057Co8.A00) {
                return;
            }
            Iterator it = c27056Co7.A00.iterator();
            if (it.hasNext()) {
                it.next();
                throw AnonymousClass001.A0R("onSend");
            }
            c27057Co8.A00 = zA0V;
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
