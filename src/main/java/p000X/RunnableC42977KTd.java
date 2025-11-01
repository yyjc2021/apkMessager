package p000X;

import android.app.Dialog;

/* renamed from: X.KTd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC42977KTd implements Runnable {
    public static final String __redex_internal_original_name = "AutoFlexAndFreemiumDialogs$6";
    public final /* synthetic */ C41704Jm7 A00;

    public RunnableC42977KTd(C41704Jm7 c41704Jm7) {
        this.A00 = c41704Jm7;
    }

    @Override // java.lang.Runnable
    public void run() {
        Dialog dialog;
        C41704Jm7 c41704Jm7 = this.A00;
        if (c41704Jm7.A0C.get() || (dialog = c41704Jm7.A00) == null) {
            return;
        }
        dialog.show();
    }
}
