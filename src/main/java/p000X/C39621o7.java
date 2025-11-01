package p000X;

import android.os.Handler;
import android.os.Looper;
import java.util.LinkedList;
import java.util.Queue;

/* renamed from: X.1o7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39621o7 implements InterfaceC90464Kc {
    public boolean A00;
    public final Queue A01;
    public final Handler A02;

    public C39621o7(Handler handler) {
        C24750yX.A0G(handler, 1);
        this.A02 = handler;
        this.A01 = new LinkedList();
    }

    @Override // p000X.InterfaceC90464Kc
    public void execute(Runnable runnable) {
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = this.A02;
        if (!C24750yX.areEqual(looperMyLooper, handler.getLooper())) {
            handler.post(runnable);
            return;
        }
        if (this.A00) {
            this.A01.add(runnable);
            return;
        }
        this.A00 = true;
        while (true) {
            runnable.run();
            Queue queue = this.A01;
            if (queue.isEmpty()) {
                this.A00 = false;
                return;
            }
            runnable = (Runnable) queue.remove();
        }
    }
}
