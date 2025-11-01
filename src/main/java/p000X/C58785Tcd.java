package p000X;

import java.util.concurrent.Executor;

/* renamed from: X.Tcd, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58785Tcd implements InterfaceC36416HRw {
    public InterfaceC36416HRw A00;
    public Executor A01;

    @Override // p000X.HRT
    public void onError(Throwable th) {
        this.A01.execute(new RunnableC59653Tuj(this, th));
    }

    @Override // p000X.InterfaceC36416HRw
    public void onSuccess() {
        this.A01.execute(new TtD(this));
    }
}
