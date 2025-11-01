package p000X;

import com.facebook.litho.LithoView;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DdV implements Runnable {
    public static final String __redex_internal_original_name = "EmojiPongFragment$updateAvatarView$1$1";
    public final /* synthetic */ C667330b A00;

    public DdV(C667330b c667330b) {
        this.A00 = c667330b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C667330b c667330b = this.A00;
        String str = c667330b.A0b;
        if (str == null || str.length() == 0) {
            LithoView lithoView = c667330b.A09;
            if (lithoView != null) {
                lithoView.setVisibility(8);
                return;
            }
            return;
        }
        LithoView lithoView2 = c667330b.A09;
        if (lithoView2 != null) {
            lithoView2.setVisibility(0);
        }
        LithoView lithoView3 = c667330b.A09;
        if (lithoView3 != null) {
            String str2 = c667330b.A0b;
            C24877Bms c24877Bms = new C24877Bms();
            c24877Bms.A00 = str2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView3.A10(c24877Bms);
        }
    }
}
