package p000X;

import com.facebook.litho.LithoView;

/* loaded from: classes6.dex */
public final class DdW implements Runnable {
    public static final String __redex_internal_original_name = "EmojiPongFragment$updateAvatarView$2$1";
    public final /* synthetic */ C667330b A00;

    public DdW(C667330b c667330b) {
        this.A00 = c667330b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LithoView lithoView = this.A00.A09;
        if (lithoView != null) {
            lithoView.setVisibility(8);
        }
    }
}
