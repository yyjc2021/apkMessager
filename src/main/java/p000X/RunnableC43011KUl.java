package p000X;

import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.KUl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43011KUl implements Runnable {
    public static final String __redex_internal_original_name = "BottomSheetArtPickerPagerAdapter$updatePartialAppSwitchButton$1";
    public final /* synthetic */ C37627Hu0 A00;
    public final /* synthetic */ ListenableFuture A01;

    public RunnableC43011KUl(C37627Hu0 c37627Hu0, ListenableFuture listenableFuture) {
        this.A01 = listenableFuture;
        this.A00 = c37627Hu0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.A01.isDone()) {
                C37627Hu0 c37627Hu0 = this.A00;
                c37627Hu0.A0L = !AnonymousClass001.A1U(r2.get());
                c37627Hu0.A0J = null;
                C37627Hu0.A01(c37627Hu0);
            }
        } catch (Exception unused) {
        }
    }
}
