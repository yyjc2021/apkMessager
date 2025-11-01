package p000X;

import com.google.common.collect.EvictingQueue;
import redex.C$StoreFenceHelper;

/* renamed from: X.QIp, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53465QIp {
    public long A00;
    public final QIi A01;
    public final /* synthetic */ C8KY A02;

    public C53465QIp(C8KY c8ky) {
        this.A02 = c8ky;
        QIi qIi = new QIi();
        qIi.A01 = 2000L;
        qIi.A02 = new EvictingQueue(20);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = qIi;
    }
}
