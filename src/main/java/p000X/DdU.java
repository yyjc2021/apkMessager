package p000X;

import com.facebook.resources.p103ui.FbTextView;

/* loaded from: classes6.dex */
public final class DdU implements Runnable {
    public static final String __redex_internal_original_name = "EmojiPongFragment$showFireworks$1$1";
    public final /* synthetic */ C667330b A00;

    public DdU(C667330b c667330b) {
        this.A00 = c667330b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C667330b c667330b = this.A00;
        AbstractC93754aD.A17(c667330b.A0U);
        FbTextView fbTextView = c667330b.A0U;
        if (fbTextView != null) {
            fbTextView.setAlpha(1.0f);
        }
    }
}
