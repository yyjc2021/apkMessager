package p000X;

import java.lang.ref.WeakReference;

/* renamed from: X.AOt */
/* loaded from: classes5.dex */
public final class RunnableC21491AOt implements Runnable {
    public static final String __redex_internal_original_name = "ConnectionStatusDataSource$HideConnectedBannerRunnable";
    public String A00;
    public WeakReference A01;

    @Override // java.lang.Runnable
    public void run() {
        C5OB c5ob = (C5OB) this.A01.get();
        if (c5ob != null) {
            AnonymousClass289 anonymousClass289 = C5OB.A0H;
            if (c5ob.A01 == C0RG.A0C) {
                C5OB.A06(c5ob, this.A00);
            }
        }
    }
}
