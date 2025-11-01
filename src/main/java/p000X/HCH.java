package p000X;

import com.facebook.messaging.threadview.params.ThreadViewParams;

/* loaded from: classes7.dex */
public final class HCH implements Runnable {
    public static final String __redex_internal_original_name = "InboxMontageViewFragmentListener$requestShowThreadWithUser$1$1$1";
    public final /* synthetic */ F1S A00;
    public final /* synthetic */ ThreadViewParams A01;

    public HCH(F1S f1s, ThreadViewParams threadViewParams) {
        this.A00 = f1s;
        this.A01 = threadViewParams;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A0A.CPo(this.A01);
    }
}
