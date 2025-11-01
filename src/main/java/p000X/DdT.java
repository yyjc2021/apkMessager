package p000X;

import com.facebook.resources.p103ui.FbFrameLayout;

/* loaded from: classes6.dex */
public final class DdT implements Runnable {
    public static final String __redex_internal_original_name = "EmojiPongFragment$showEmojiShower$1";
    public final /* synthetic */ C667330b A00;

    public DdT(C667330b c667330b) {
        this.A00 = c667330b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FbFrameLayout fbFrameLayout = this.A00.A0Q;
        if (fbFrameLayout != null) {
            fbFrameLayout.setVisibility(8);
        }
    }
}
