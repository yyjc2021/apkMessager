package p000X;

import com.facebook.messaging.communitymessaging.mccoreevents.msysthreadview.composer.activateevent.ActivateMessengerCoreEventCreationFromComposerEvent;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes5.dex */
public final class AJj implements InterfaceC164527mK {
    public ThreadKey A00;
    public MigColorScheme A01;
    public C146906tL A02;
    public HashSet A03;
    public boolean A04;

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A03;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{DataSourceComposerEvent.class, ActivateMessengerCoreEventCreationFromComposerEvent.class});
        this.A03 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "MessengerCommunityCoreEventComposerPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof ActivateMessengerCoreEventCreationFromComposerEvent) {
            if (!this.A04) {
                this.A04 = true;
            }
            MigColorScheme migColorScheme = this.A01;
            ThreadKey threadKey = this.A00;
            Number number = (Number) this.A02.A00;
            AbstractC93764aE.A13(c137236bs, migColorScheme, threadKey);
            if (number != null) {
                C272118f.A01(67852);
                C21081A4q.A01(c137236bs.A00, migColorScheme, C0RG.A0j, number.longValue(), threadKey.A0w());
                return;
            }
            return;
        }
        if (composerEvent instanceof DataSourceComposerEvent) {
            Object obj = ((DataSourceComposerEvent) composerEvent).A00;
            if (obj instanceof C60X) {
                if (!this.A04) {
                    this.A04 = true;
                }
                C60X c60x = (C60X) obj;
                C146906tL c146906tL = this.A02;
                C24750yX.A0I(c60x, c146906tL);
                C1515873j c1515873j = (C1515873j) c60x.A00().A00(C1515873j.A03);
                c146906tL.A00 = c1515873j != null ? c1515873j.A02 : null;
            }
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A04) {
            return;
        }
        this.A04 = true;
    }
}
