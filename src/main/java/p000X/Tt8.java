package p000X;

import com.facebook.chatheads.view.bubble.BubbleView;

/* loaded from: classes11.dex */
public final class Tt8 implements Runnable {
    public static final String __redex_internal_original_name = "BubbleView$4";
    public final /* synthetic */ BubbleView A00;

    public Tt8(BubbleView bubbleView) {
        this.A00 = bubbleView;
    }

    @Override // java.lang.Runnable
    public void run() {
        C4GG c4ggA0p = AbstractC36437HSs.A0p(this.A00.A0M.values());
        while (c4ggA0p.hasNext()) {
            c4ggA0p.next();
        }
    }
}
