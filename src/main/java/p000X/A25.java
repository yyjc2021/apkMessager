package p000X;

import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.perf.background.BackgroundStartupDetector;

/* loaded from: classes5.dex */
public final class A25 {
    public static final C28051Cd A03 = C18O.A0K(AbstractC28041Cc.A00, "emoji_default_expression");
    public Boolean A00;
    public final C273418w A01 = C18N.A0L();
    public final C273418w A02 = C273518x.A00(BackgroundStartupDetector.ACTIVITY_CREATE_QUEUE_DRAINED);

    public final void A00(InterfaceC161447h8 interfaceC161447h8, String str) {
        C24750yX.A0G(interfaceC161447h8, 1);
        if (A01()) {
            return;
        }
        if (!"EMOJI".equals(str)) {
            ((C100884nR) C273418w.A0D(this.A02)).A05("CONSECUTIVE_EMOJI_SENDS", null);
            return;
        }
        if (((OneLineComposerView) ((C136686aw) interfaceC161447h8).A00).A0r == C0RG.A0C) {
            C0M4 c0m4 = this.A02.A00;
            ((C100884nR) c0m4.get()).A06("CONSECUTIVE_EMOJI_SENDS", null);
            if (((C100884nR) c0m4.get()).A03("CONSECUTIVE_EMOJI_SENDS", null) > 5) {
                C18N.A1I(C273418w.A0A(this.A01), A03, true);
                this.A00 = true;
            }
        }
    }

    public final boolean A01() {
        Boolean boolValueOf = this.A00;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(C18N.A1W(C273418w.A0B(this.A01), A03));
            this.A00 = boolValueOf;
        }
        C24750yX.A0F(boolValueOf);
        return boolValueOf.booleanValue();
    }
}
