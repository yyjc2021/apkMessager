package p000X;

import android.os.Handler;
import android.os.Looper;
import com.facebook.rsys.execution.gen.Task;
import com.facebook.rsys.execution.gen.TaskExecutor;

/* renamed from: X.HYk */
/* loaded from: classes8.dex */
public final class C36557HYk extends TaskExecutor {
    public final /* synthetic */ C36556HYj A00;

    public C36557HYk(C36556HYj c36556HYj) {
        this.A00 = c36556HYj;
    }

    @Override // com.facebook.rsys.execution.gen.TaskExecutor
    public void execute(Task task, long j) {
        C24750yX.A0G(task, 0);
        ((Handler) this.A00.A0E.getValue()).postDelayed(new RunnableC42959KSl(task), j);
    }

    @Override // com.facebook.rsys.execution.gen.TaskExecutor
    public boolean isCurrent() {
        return C24750yX.areEqual(((Handler) this.A00.A0E.getValue()).getLooper(), Looper.myLooper());
    }
}
