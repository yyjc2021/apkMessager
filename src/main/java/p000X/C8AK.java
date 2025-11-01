package p000X;

import java.util.BitSet;

/* renamed from: X.8AK, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8AK extends AbstractC88894Cm {
    public C41681s6 A00;
    public C8AJ A01;
    public final BitSet A02;
    public final String[] A03;

    public C8AK(C41681s6 c41681s6, C8AJ c8aj) {
        super(c8aj, c41681s6, 0, 0);
        this.A03 = new String[]{"audioGatingConfig", "colorScheme", "eventPublisher", "fbUserSession", "isAuthorViewer", "isPrefetchEnabled", "renderableMessage", "repository", "threadKey", "willRecreateOnOrientationChange"};
        BitSet bitSet = new BitSet(10);
        this.A02 = bitSet;
        this.A01 = c8aj;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public C8AJ A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 10);
        C8AJ c8aj = this.A01;
        C52052Sj c52052SjNewEventTrigger = c8aj.A03;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(this.A00, c8aj, -1267288999);
        }
        c8aj.A03 = c52052SjNewEventTrigger;
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return c8aj;
    }
}
