package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes7.dex */
public final class H89 implements C4LW {
    public ListenableFuture A00;
    public SettableFuture A01;

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        SettableFuture settableFuture = this.A01;
        if (settableFuture != null) {
            settableFuture.setException(th);
        }
        this.A01 = null;
        this.A00 = null;
    }

    @Override // p000X.C4LW
    public void onSuccess(Object obj) {
        SettableFuture settableFuture = this.A01;
        if (settableFuture != null) {
            settableFuture.set(obj);
        }
        this.A01 = null;
        this.A00 = null;
    }
}
