package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.aibot.event.ImagineSentEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.hotlike.event.HotLikeSendEvent;
import com.facebook.xapp.messaging.composer.send.event.MessageSentEvent;
import com.facebook.xapp.messaging.composer.send.event.SendMessageEvent;
import com.facebook.xapp.messaging.composer.softinput.event.UpdateSoftInput;
import com.google.common.base.Preconditions;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.6ta */
/* loaded from: classes4.dex */
public final class C147056ta implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final InterfaceC30152EAm A02;
    public final EBO A03;

    public C147056ta(C147046tZ c147046tZ) {
        this.A02 = c147046tZ.A00;
        EBO ebo = c147046tZ.A01;
        if (ebo == null) {
            Preconditions.checkNotNull(ebo);
            throw C0RU.createAndThrow();
        }
        this.A03 = ebo;
        this.A00 = null;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(HotLikeSendEvent.class, MessageSentEvent.class, SendMessageEvent.class, ImagineSentEvent.class, UpdateSoftInput.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "AiTypeaheadPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if ((composerEvent instanceof SendMessageEvent) || (composerEvent instanceof ImagineSentEvent) || (composerEvent instanceof HotLikeSendEvent)) {
            if (!this.A01) {
                this.A01 = true;
            }
            InterfaceC30152EAm interfaceC30152EAm = this.A02;
            if (interfaceC30152EAm != null) {
                interfaceC30152EAm.CTQ();
                return;
            }
            return;
        }
        if (!(composerEvent instanceof UpdateSoftInput)) {
            if (composerEvent instanceof MessageSentEvent) {
                if (!this.A01) {
                    this.A01 = true;
                }
                C24750yX.A0G(interfaceC1518978u, 0);
                interfaceC1518978u.Cvj(new AnonymousClass712());
                return;
            }
            return;
        }
        if (!this.A01) {
            this.A01 = true;
        }
        UpdateSoftInput updateSoftInput = (UpdateSoftInput) composerEvent;
        InterfaceC30152EAm interfaceC30152EAm2 = this.A02;
        C24750yX.A0G(updateSoftInput, 0);
        if (updateSoftInput.A01) {
            if (interfaceC30152EAm2 != null) {
                interfaceC30152EAm2.CB3();
            }
        } else if (interfaceC30152EAm2 != null) {
            interfaceC30152EAm2.CAy();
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
