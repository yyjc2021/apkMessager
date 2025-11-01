package p000X;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.7se */
/* loaded from: classes5.dex */
public abstract class AbstractC167517se {
    @NeverInline
    public static final void A00(C137236bs c137236bs) {
        Object obj = c137236bs.A01.get(C1512671y.class);
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        ((C1512671y) obj).A00 = true;
    }

    public static final void A01(C137236bs c137236bs) {
        Object obj = c137236bs.A01.get(EBH.class);
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        C146846tF c146846tF = ((C143526nJ) ((EBH) obj)).A02;
        if (c146846tF == null) {
            C18960nH.A0F(AbstractC93724aA.A00(624), AbstractC93724aA.A00(811));
        } else if (c146846tF.A01) {
            c146846tF.A01 = false;
            C146846tF.A03(c146846tF);
        }
    }

    public static final void A02(C137236bs c137236bs, ComposerEvent composerEvent) {
        C24750yX.A0G(c137236bs, 0);
        C24750yX.A0G(composerEvent, 1);
        Object obj = c137236bs.A01.get(EBH.class);
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        ((EBH) obj).ARc(composerEvent);
    }
}
