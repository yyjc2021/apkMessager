package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.text.event.ComposerSendKeyEvent;
import com.facebook.xapp.messaging.composer.text.event.InsertTextEvent;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.DYw */
/* loaded from: classes6.dex */
public final class C28385DYw implements InterfaceC164527mK {
    public EBB A00;
    public EBO A01;
    public HashSet A02;
    public boolean A03;
    public boolean A04;

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A02;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{ComposerSendKeyEvent.class, InsertTextEvent.class});
        this.A02 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "OrcaTextPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof InsertTextEvent) {
            InsertTextEvent insertTextEvent = (InsertTextEvent) composerEvent;
            EBO ebo = this.A01;
            C24750yX.A0I(insertTextEvent, ebo);
            ebo.A7k(insertTextEvent.A00);
            return;
        }
        if (composerEvent instanceof ComposerSendKeyEvent) {
            ComposerSendKeyEvent composerSendKeyEvent = (ComposerSendKeyEvent) composerEvent;
            EBO ebo2 = this.A01;
            C24750yX.A0I(composerSendKeyEvent, ebo2);
            ebo2.AOw(composerSendKeyEvent.A00);
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (this.A03) {
            return;
        }
        AnonymousClass705 anonymousClass705 = (AnonymousClass705) InterfaceC1518978u.A00(interfaceC1518978u, AnonymousClass705.class);
        EBB ebb = this.A00;
        boolean z2 = this.A04;
        AbstractC93764aE.A0j(0, c137236bs, anonymousClass705, ebb);
        C1510771f c1510771fA0d = anonymousClass705.A00;
        if (c1510771fA0d == null) {
            c1510771fA0d = AbstractC22363AkO.A0d(interfaceC1518978u, anonymousClass705);
            C866241k.A00(AbstractC93754aD.A0U(((C136726b0) ebb).A00)).A03.add(new KBV(c1510771fA0d));
        }
        if (z2) {
            c1510771fA0d.A00(new C1511371l(c137236bs));
        }
        this.A03 = true;
    }
}
