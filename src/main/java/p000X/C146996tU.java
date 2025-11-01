package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.send.event.MessageSentEvent;
import com.google.common.base.Preconditions;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.6tU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C146996tU implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final InterfaceC36410HRk A02;
    public final boolean A03;

    public C146996tU(C146986tT c146986tT) {
        InterfaceC36410HRk interfaceC36410HRk = c146986tT.A00;
        Object obj = interfaceC36410HRk;
        if (interfaceC36410HRk != null) {
            this.A02 = interfaceC36410HRk;
            boolean z = c146986tT.A01;
            Object objValueOf = Boolean.valueOf(z);
            obj = objValueOf;
            if (objValueOf != null) {
                this.A03 = z;
                this.A00 = null;
                return;
            }
        }
        Preconditions.checkNotNull(obj);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(MessageSentEvent.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "AddChatheadStatePlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof MessageSentEvent) {
            if (!this.A01) {
                this.A01 = true;
            }
            MessageSentEvent messageSentEvent = (MessageSentEvent) composerEvent;
            InterfaceC36410HRk interfaceC36410HRk = this.A02;
            boolean z = this.A03;
            C24750yX.A0G(messageSentEvent, 0);
            C24750yX.A0G(interfaceC36410HRk, 1);
            String str = ((AbstractC187088rA) messageSentEvent.A00).A0A;
            if (str != null) {
                interfaceC36410HRk.A8U(str.hashCode(), "is_chathead", String.valueOf(z));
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
