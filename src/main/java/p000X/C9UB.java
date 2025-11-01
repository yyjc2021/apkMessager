package p000X;

import com.facebook.rsys.execution.gen.Task;
import com.facebook.rsys.execution.gen.TaskExecutor;

/* renamed from: X.9UB, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9UB extends TaskExecutor {
    @Override // com.facebook.rsys.execution.gen.TaskExecutor
    public void execute(Task task, long j) {
        C24750yX.A0G(task, 0);
        task.run();
    }

    @Override // com.facebook.rsys.execution.gen.TaskExecutor
    public boolean isCurrent() {
        return true;
    }
}
