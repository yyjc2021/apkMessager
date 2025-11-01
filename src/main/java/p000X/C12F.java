package p000X;

import java.util.concurrent.Executor;

/* renamed from: X.12F, reason: invalid class name */
/* loaded from: classes.dex */
public final class C12F {
    public Runnable A00;
    public Executor A01;

    public void A00() {
        try {
            this.A01.execute(this.A00);
        } catch (RuntimeException e) {
            C18960nH.A0M("ExecutionList", "RuntimeException while executing runnable=%s with executor=%s", e, this.A00, this.A01);
        }
    }
}
