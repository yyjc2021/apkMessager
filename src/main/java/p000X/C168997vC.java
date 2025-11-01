package p000X;

import java.util.BitSet;

/* renamed from: X.7vC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C168997vC extends AbstractC88894Cm {
    public C41681s6 A00;
    public C168987vB A01;
    public final BitSet A02;
    public final String[] A03;

    public C168997vC(C41681s6 c41681s6, C168987vB c168987vB) {
        super(c168987vB, c41681s6, 0, 0);
        this.A03 = new String[]{"dispatchKeyTrigger", "fbUserSession", "getTextTrigger", "isExpanded", "replaceTextTrigger", "requestFocusTrigger", "setSelectionTrigger", "setTextTrigger"};
        BitSet bitSet = new BitSet(8);
        this.A02 = bitSet;
        this.A01 = c168987vB;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public C168987vB A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 8);
        C168987vB c168987vB = this.A01;
        C52052Sj c52052SjNewEventTrigger = c168987vB.A0f;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A00, c168987vB, -18567104);
        }
        c168987vB.A0f = c52052SjNewEventTrigger;
        C52052Sj c52052SjNewEventTrigger2 = c168987vB.A0V;
        if (c52052SjNewEventTrigger2 == null) {
            c52052SjNewEventTrigger2 = C1GB.newEventTrigger(this.A00, c168987vB, -1835636235);
        }
        c168987vB.A0V = c52052SjNewEventTrigger2;
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return c168987vB;
    }
}
