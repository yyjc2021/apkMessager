package p000X;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public final class Rg1 extends C0RQ implements Function1 {
    public static final Rg1 A00 = new Rg1();

    public Rg1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws ExecutionException, InterruptedException {
        Future future = (Future) obj;
        C24750yX.A0G(future, 0);
        Object obj2 = future.get();
        C24750yX.A0C(obj2);
        return obj2;
    }
}
