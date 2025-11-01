package p000X;

import com.facebook.rsys.execution.gen.TaskExecutor;
import com.facebook.rsys.execution.simplethread.gen.SimpleThreadTaskExecutor;
import kotlin.jvm.functions.Function0;

/* renamed from: X.913, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass913 extends C0RQ implements Function0 {
    public static final AnonymousClass913 A00 = new AnonymousClass913();

    public AnonymousClass913() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        TaskExecutor taskExecutorCreateTaskExecutor = SimpleThreadTaskExecutor.CProxy.createTaskExecutor("rsys-signaling");
        C24750yX.A0C(taskExecutorCreateTaskExecutor);
        return taskExecutorCreateTaskExecutor;
    }
}
