package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.draftlistener.event.SetDraftListenerEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.typingindicator.event.UserCancelTypingEvent;
import com.facebook.xapp.messaging.composer.typingindicator.event.UserTypingEvent;
import java.lang.ref.Reference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.6wl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C148886wl implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final C146906tL A02;
    public final C146906tL A03;

    public C148886wl() {
        C146906tL c146906tL = new C146906tL();
        c146906tL.A00 = false;
        this.A02 = c146906tL;
        this.A03 = new C146906tL();
        this.A00 = null;
    }

    private void A00() {
        if (this.A01) {
            return;
        }
        C146906tL c146906tL = this.A02;
        C146906tL c146906tL2 = this.A03;
        boolean zA0Q = C24750yX.A0Q(0, c146906tL, c146906tL2);
        C146906tL.A01(c146906tL, false);
        c146906tL2.A00 = AbstractC93734aB.A1C(null);
        this.A01 = zA0Q;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(C74n.class, UserCancelTypingEvent.class, SetDraftListenerEvent.class, UserTypingEvent.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "DraftListenerPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        Reference reference;
        C146906tL c146906tL;
        boolean z;
        if (composerEvent instanceof UserTypingEvent) {
            if (!this.A01) {
                A00();
            }
            reference = (Reference) this.A03.A00;
            c146906tL = this.A02;
            C24750yX.A0G(reference, 0);
            z = true;
            C24750yX.A0G(c146906tL, 1);
        } else {
            if (!(composerEvent instanceof C74n) && !(composerEvent instanceof UserCancelTypingEvent)) {
                if (composerEvent instanceof SetDraftListenerEvent) {
                    A00();
                    SetDraftListenerEvent setDraftListenerEvent = (SetDraftListenerEvent) composerEvent;
                    C146906tL c146906tL2 = this.A03;
                    C24750yX.A0I(setDraftListenerEvent, c146906tL2);
                    c146906tL2.A00 = AbstractC93734aB.A1C(setDraftListenerEvent.A00);
                    return;
                }
                return;
            }
            if (!this.A01) {
                A00();
            }
            reference = (Reference) this.A03.A00;
            c146906tL = this.A02;
            z = false;
            C24750yX.A0G(reference, 0);
            C24750yX.A0G(c146906tL, 1);
        }
        Boolean bool = (Boolean) c146906tL.A00;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        C80R c80r = (C80R) reference.get();
        if (zBooleanValue != z) {
            c146906tL.A00 = Boolean.valueOf(z);
            if (c80r != null) {
                c80r.A00.A00 = z;
            }
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z) {
            return;
        }
        A00();
    }
}
