package p000X;

import com.facebook.wearable.common.comms.hera.shared.lifecycle.impl.HeraLifecycleObserver;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public final class LB1 extends C0RQ implements Function0 {
    public static final LB1 A00 = new LB1();

    public LB1() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return HeraLifecycleObserver.INSTANCE;
    }
}
