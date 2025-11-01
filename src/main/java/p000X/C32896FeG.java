package p000X;

import android.app.ProgressDialog;
import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;

@Deprecated
/* renamed from: X.FeG */
/* loaded from: classes7.dex */
public final class C32896FeG {
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public InterfaceC76673fl A03;

    public void A00(Runnable runnable, int i, int i2) {
        Context context = this.A00;
        ProgressDialog progressDialogShow = ProgressDialog.show(this.A00, context.getString(i), context.getString(i2), true);
        ListenableFuture listenableFutureSubmit = ((AnonymousClass469) this.A01.get()).submit(runnable);
        C1E6.A0C(this.A02, ED8.A00(progressDialogShow, this, 1), listenableFutureSubmit);
    }
}
