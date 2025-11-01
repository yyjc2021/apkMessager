package p000X;

import com.facebook.resources.p103ui.FbFrameLayout;
import java.util.Collections;

/* renamed from: X.Dh2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28803Dh2 implements Runnable {
    public static final String __redex_internal_original_name = "EmojiPongFragment$showFireworks$1$2$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C667330b A01;
    public final /* synthetic */ FbFrameLayout A02;

    public RunnableC28803Dh2(C667330b c667330b, FbFrameLayout fbFrameLayout, int i) {
        this.A00 = i;
        this.A02 = fbFrameLayout;
        this.A01 = c667330b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.A00;
        FbFrameLayout fbFrameLayout = this.A02;
        if (i == fbFrameLayout.getChildCount() - 1) {
            fbFrameLayout.setVisibility(8);
            Collections.shuffle(this.A01.A0v);
        }
    }
}
