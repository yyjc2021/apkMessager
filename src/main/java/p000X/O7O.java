package p000X;

import android.widget.ViewSwitcher;
import com.facebook.browser.lite.chrome.container.BondiBrowserHeader;

/* loaded from: classes9.dex */
public final class O7O implements Runnable {
    public static final String __redex_internal_original_name = "BondiBrowserHeader$maybeShowMetadataTextRotation$runnable$1";
    public final /* synthetic */ BondiBrowserHeader A00;

    public O7O(BondiBrowserHeader bondiBrowserHeader) {
        this.A00 = bondiBrowserHeader;
    }

    @Override // java.lang.Runnable
    public void run() {
        BondiBrowserHeader bondiBrowserHeader = this.A00;
        ViewSwitcher viewSwitcher = bondiBrowserHeader.A05;
        if (viewSwitcher == null || viewSwitcher.getDisplayedChild() != 0) {
            ViewSwitcher viewSwitcher2 = bondiBrowserHeader.A05;
            if (viewSwitcher2 != null) {
                viewSwitcher2.showPrevious();
            }
        } else {
            ViewSwitcher viewSwitcher3 = bondiBrowserHeader.A05;
            if (viewSwitcher3 != null) {
                viewSwitcher3.showNext();
            }
        }
        bondiBrowserHeader.A0R.postDelayed(this, 4000L);
    }
}
