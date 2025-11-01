package p000X;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.7yM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C170877yM {
    public ComposerEvent A00;

    @NeverInline
    public static void A00(C89744Gn c89744Gn, ComposerEvent composerEvent) {
        C170877yM c170877yM = new C170877yM();
        c170877yM.A00 = composerEvent;
        c89744Gn.A00(c170877yM);
    }

    public final ComposerEvent A01() {
        ComposerEvent composerEvent = this.A00;
        if (composerEvent != null) {
            return composerEvent;
        }
        C24750yX.A0O("event");
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public final void A02(ComposerEvent composerEvent) {
        C24750yX.A0G(composerEvent, 0);
        this.A00 = composerEvent;
    }
}
