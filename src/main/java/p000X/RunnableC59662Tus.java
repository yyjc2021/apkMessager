package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Tus, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59662Tus implements Runnable {
    public static final String __redex_internal_original_name = "PollMutationMsysImplementation$executeCallbackInUiThread$1";
    public final /* synthetic */ UAG A00;
    public final /* synthetic */ boolean A01;

    @NeverInline
    public RunnableC59662Tus(UAG uag, boolean z) {
        this.A01 = z;
        this.A00 = uag;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.A01;
        UAG uag = this.A00;
        if (z) {
            uag.onSuccess();
        } else {
            uag.onFailure(null);
        }
    }
}
