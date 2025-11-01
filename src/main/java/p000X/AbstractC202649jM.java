package p000X;

import com.facebook.xapp.messaging.composer.replacement.event.CtaClickEvent;
import redex.C$StoreFenceHelper;

/* renamed from: X.9jM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC202649jM {
    public static final CtaClickEvent A00(String str) {
        CtaClickEvent ctaClickEvent;
        C6FS c6fsA00 = C7VE.A00(str);
        int iOrdinal = c6fsA00.ordinal();
        if (iOrdinal == 134) {
            return null;
        }
        if (iOrdinal != 8) {
            ctaClickEvent = new CtaClickEvent();
            ctaClickEvent.A00 = c6fsA00;
        } else {
            String strA00 = AbstractC22351AkC.A00(63);
            C7JX c7jx = new C7JX();
            c7jx.A01 = strA00;
            c7jx.A00 = c6fsA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ctaClickEvent = new CtaClickEvent();
            ctaClickEvent.A00 = c7jx;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ctaClickEvent;
    }
}
