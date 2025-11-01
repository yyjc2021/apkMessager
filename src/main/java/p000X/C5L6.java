package p000X;

import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.5L6, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5L6 implements C48Y {
    public final /* synthetic */ SettableFuture A00;

    public C5L6(SettableFuture settableFuture) {
        this.A00 = settableFuture;
    }

    @Override // p000X.C48Y
    public final void Ct4(Object obj) {
        this.A00.set(obj);
    }
}
