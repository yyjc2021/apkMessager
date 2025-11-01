package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Tut, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59663Tut implements Runnable {
    public static final String __redex_internal_original_name = "PollMutationTamImplementation$executeCallbackInUiThread$1";
    public final /* synthetic */ UAG A00;
    public final /* synthetic */ boolean A01;

    @NeverInline
    public RunnableC59663Tut(UAG uag, boolean z) {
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
