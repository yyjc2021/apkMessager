package p000X;

import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.hotlike.event.HotLikeCancelComposerEvent;
import com.facebook.xapp.messaging.composer.hotlike.event.HotLikeSendComposerEvent;
import com.facebook.xapp.messaging.composer.hotlike.event.HotLikeStartComposerEvent;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.DYo */
/* loaded from: classes6.dex */
public final class C28377DYo implements InterfaceC164527mK {
    public EBB A00;
    public HashSet A01;
    public boolean A02;

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A01;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{HotLikeSendComposerEvent.class, HotLikeStartComposerEvent.class, HotLikeCancelComposerEvent.class});
        this.A01 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "OrcaHotLikePlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        C7n9 c7n9;
        C7n9 c7n92;
        if (composerEvent instanceof HotLikeStartComposerEvent) {
            if (!this.A02) {
                this.A02 = true;
            }
            HotLikeStartComposerEvent hotLikeStartComposerEvent = (HotLikeStartComposerEvent) composerEvent;
            EBB ebb = this.A00;
            C24750yX.A0I(hotLikeStartComposerEvent, ebb);
            Emoji emoji = hotLikeStartComposerEvent.A01;
            if (emoji != null) {
                C136646ar c136646ar = ((C136726b0) ebb).A00.A1W.A00;
                if (c136646ar.A0G == null || !c136646ar.A20()) {
                    return;
                }
                c136646ar.A0G.CVw(emoji);
                return;
            }
            return;
        }
        if (composerEvent instanceof HotLikeSendComposerEvent) {
            if (!this.A02) {
                this.A02 = true;
            }
            EBB ebb2 = this.A00;
            C24750yX.A0G(ebb2, 0);
            C136646ar c136646ar2 = ((C136726b0) ebb2).A00.A1W.A00;
            if (!c136646ar2.A20() || (c7n92 = c136646ar2.A0G) == null) {
                return;
            }
            c7n92.C8X();
            return;
        }
        if (composerEvent instanceof HotLikeCancelComposerEvent) {
            if (!this.A02) {
                this.A02 = true;
            }
            EBB ebb3 = this.A00;
            C24750yX.A0G(ebb3, 0);
            C136646ar c136646ar3 = ((C136726b0) ebb3).A00.A1W.A00;
            if (!c136646ar3.A20() || (c7n9 = c136646ar3.A0G) == null) {
                return;
            }
            c7n9.C8W();
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A02) {
            return;
        }
        this.A02 = true;
    }
}
