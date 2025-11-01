package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class HL0 extends C0RQ implements Function1 {
    public static final HL0 A00 = new HL0();

    public HL0() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ThreadSummary threadSummary = (ThreadSummary) obj;
        C24750yX.A0G(threadSummary, 0);
        return threadSummary.A1s;
    }
}
