package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QNN {
    public C06E A00;
    public C06E A01;

    public QNN(C06E c06e, C06E c06e2) {
        this.A00 = c06e;
        this.A01 = c06e2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("IOLinkInputRollover(queued=");
        sbA0k.append(this.A00);
        sbA0k.append(", received=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
