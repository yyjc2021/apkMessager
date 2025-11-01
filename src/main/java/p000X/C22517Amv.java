package p000X;

import java.util.BitSet;

/* renamed from: X.Amv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22517Amv extends AbstractC88894Cm {
    public C41681s6 A00;
    public C22516Amu A01;
    public final BitSet A02;
    public final String[] A03;

    public C22517Amv(C41681s6 c41681s6, C22516Amu c22516Amu) {
        super(c22516Amu, c41681s6, 0, 0);
        this.A03 = new String[]{"fbUserSession", "galleryService", "isViewOnceSelected", "mediaItemAddToRule", "mediaItemEditRule", "mediaItemSendRule", "migColorScheme", "shouldShowBackgroundOnButtons", "shouldShowViewOnceToggle", "tintColor"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(10);
        this.A02 = bitSetA1D;
        this.A01 = c22516Amu;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public C22516Amu A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 10);
        C22516Amu c22516Amu = this.A01;
        C52052Sj c52052SjNewEventTrigger = c22516Amu.A06;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A00, c22516Amu, -1203683575);
        }
        c22516Amu.A06 = c52052SjNewEventTrigger;
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return c22516Amu;
    }
}
