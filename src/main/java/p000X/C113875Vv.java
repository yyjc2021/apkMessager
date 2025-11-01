package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: X.5Vv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C113875Vv {
    public final AtomicReferenceArray A00 = new AtomicReferenceArray(128);
    public volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    public volatile /* synthetic */ int consumerIndex$volatile;
    public volatile /* synthetic */ Object lastScheduledTask$volatile;
    public volatile /* synthetic */ int producerIndex$volatile;
    public static final /* synthetic */ AtomicReferenceFieldUpdater A04 = AtomicReferenceFieldUpdater.newUpdater(C113875Vv.class, Object.class, "lastScheduledTask$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater A03 = AtomicIntegerFieldUpdater.newUpdater(C113875Vv.class, "producerIndex$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater A02 = AtomicIntegerFieldUpdater.newUpdater(C113875Vv.class, "consumerIndex$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater A01 = AtomicIntegerFieldUpdater.newUpdater(C113875Vv.class, "blockingTasksInBuffer$volatile");

    public static final AbstractRunnableC89434Fc A00(C113875Vv c113875Vv) {
        AbstractRunnableC89434Fc abstractRunnableC89434Fc;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = A02;
            int i = atomicIntegerFieldUpdater.get(c113875Vv);
            if (i - A03.get(c113875Vv) == 0) {
                return null;
            }
            int i2 = i & StringTreeSet.OFFSET_BASE_ENCODING;
            if (atomicIntegerFieldUpdater.compareAndSet(c113875Vv, i, i + 1) && (abstractRunnableC89434Fc = (AbstractRunnableC89434Fc) c113875Vv.A00.getAndSet(i2, null)) != null) {
                if (abstractRunnableC89434Fc.A01) {
                    A01.decrementAndGet(c113875Vv);
                }
                return abstractRunnableC89434Fc;
            }
        }
    }
}
