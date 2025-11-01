package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QIQ {
    public static final QIQ A02;
    public long A00;
    public boolean A01;

    static {
        QIQ qiq = new QIQ();
        qiq.A00 = -9223372036854775807L;
        qiq.A01 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = qiq;
    }
}
