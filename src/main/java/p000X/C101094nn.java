package p000X;

import com.google.common.base.Preconditions;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.4nn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C101094nn {
    public final ReentrantReadWriteLock A00 = new ReentrantReadWriteLock();
    public final C101104no A01 = new C101104no(this);

    public C101104no A00() {
        this.A00.writeLock().lock();
        return this.A01;
    }

    public void A01() {
        Preconditions.checkState(this.A00.writeLock().isHeldByCurrentThread());
    }
}
