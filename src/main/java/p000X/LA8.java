package p000X;

import com.google.common.base.Preconditions;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes9.dex */
public final class LA8 extends AtomicReference implements Executor, Runnable {
    public static final String __redex_internal_original_name = "ExecutionSequencer$TaskNonReentrantExecutor";
    public Executor delegate;
    public C125175ur sequencer;
    public Thread submitting;
    public Runnable task;

    @Override // java.util.concurrent.Executor
    public void execute(Runnable task) {
        if (get() == LB2.CANCELLED) {
            this.delegate = null;
            this.sequencer = null;
            return;
        }
        this.submitting = Thread.currentThread();
        try {
            C125175ur c125175ur = this.sequencer;
            c125175ur.getClass();
            C125185us c125185us = c125175ur.A00;
            if (c125185us.A01 == this.submitting) {
                this.sequencer = null;
                Preconditions.checkState(AnonymousClass001.A1T(c125185us.A00));
                c125185us.A00 = task;
                Executor executor = this.delegate;
                executor.getClass();
                c125185us.A02 = executor;
                this.delegate = null;
            } else {
                Executor executor2 = this.delegate;
                executor2.getClass();
                this.delegate = null;
                this.task = task;
                executor2.execute(this);
            }
        } finally {
            this.submitting = null;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        Executor executor;
        Thread threadCurrentThread = Thread.currentThread();
        if (threadCurrentThread != this.submitting) {
            Runnable runnable = this.task;
            runnable.getClass();
            this.task = null;
            runnable.run();
            return;
        }
        C125185us c125185us = new C125185us();
        c125185us.A01 = threadCurrentThread;
        C125175ur c125175ur = this.sequencer;
        c125175ur.getClass();
        c125175ur.A00 = c125185us;
        this.sequencer = null;
        try {
            Runnable runnable2 = this.task;
            runnable2.getClass();
            this.task = null;
            runnable2.run();
            while (true) {
                Runnable runnable3 = c125185us.A00;
                if (runnable3 == null || (executor = c125185us.A02) == null) {
                    break;
                }
                c125185us.A00 = null;
                c125185us.A02 = null;
                executor.execute(runnable3);
            }
        } finally {
            c125185us.A01 = null;
        }
    }
}
