package p000X;

import com.google.common.collect.EvictingQueue;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QIi {
    public double A00;
    public long A01 = 2000;
    public EvictingQueue A02 = new EvictingQueue(10);

    public QIi() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
