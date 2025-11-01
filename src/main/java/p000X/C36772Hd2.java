package p000X;

import java.util.Map;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Hd2, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36772Hd2 {
    public RunnableFuture A01;
    public final AtomicInteger A02 = new AtomicInteger(-1);
    public C36651Hb0 A00 = null;

    public C36772Hd2(C118825ig c118825ig, C36611HaM c36611HaM, Map map) {
        this.A01 = AbstractC29681Kj.A00("Tree bind", new FutureTask(new CallableC36777Hd7(6, c118825ig, c36611HaM, map)));
    }
}
