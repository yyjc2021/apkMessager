package p000X;

import android.view.MenuItem;

/* loaded from: classes8.dex */
public final class KXF implements Runnable {
    public static final String __redex_internal_original_name = "CascadingMenuPopup$3$1";
    public final /* synthetic */ MenuItem A00;
    public final /* synthetic */ K28 A01;
    public final /* synthetic */ C40183J3x A02;
    public final /* synthetic */ K2O A03;

    public KXF(MenuItem menuItem, K28 k28, C40183J3x c40183J3x, K2O k2o) {
        this.A01 = k28;
        this.A02 = c40183J3x;
        this.A00 = menuItem;
        this.A03 = k2o;
    }

    @Override // java.lang.Runnable
    public void run() {
        C40183J3x c40183J3x = this.A02;
        if (c40183J3x != null) {
            ViewOnKeyListenerC37369Hos viewOnKeyListenerC37369Hos = this.A01.A00;
            viewOnKeyListenerC37369Hos.A0N = true;
            c40183J3x.A01.A0D(false);
            viewOnKeyListenerC37369Hos.A0N = false;
        }
        MenuItem menuItem = this.A00;
        if (menuItem.isEnabled() && menuItem.hasSubMenu()) {
            this.A03.A0I(menuItem, null, 4);
        }
    }
}
