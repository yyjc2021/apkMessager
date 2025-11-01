package p000X;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kk4, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43722Kk4 extends C0RQ implements Function0 {
    public static final C43722Kk4 A00 = new C43722Kk4();

    public C43722Kk4() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        AtomicInteger atomicInteger = new AtomicInteger(0);
        D5X d5x = new D5X();
        d5x.A00 = "";
        d5x.A02 = "";
        d5x.A05 = false;
        d5x.A03 = concurrentLinkedQueue;
        d5x.A01 = "";
        d5x.A04 = atomicInteger;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return d5x;
    }
}
