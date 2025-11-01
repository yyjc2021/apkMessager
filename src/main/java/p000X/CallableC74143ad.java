package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Callable;

/* renamed from: X.3ad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class CallableC74143ad implements Callable, C0M5 {
    public final /* synthetic */ C1BT A00;
    public final /* synthetic */ C4FG A01;
    public final /* synthetic */ C1C0 A02;
    public final /* synthetic */ Callable A03;

    @NeverInline
    public CallableC74143ad(C1BT c1bt, C4FG c4fg, C1C0 c1c0, Callable callable) {
        this.A00 = c1bt;
        this.A03 = callable;
        this.A02 = c1c0;
        this.A01 = c4fg;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        C1C0 c1c0 = this.A02;
        C4FG c4fg = this.A01;
        c1c0.A02(c4fg);
        try {
            return this.A03.call();
        } finally {
            c1c0.A01(c4fg);
        }
    }

    @Override // p000X.C0M5
    public Object getInnerRunnable() {
        return this.A03;
    }
}
