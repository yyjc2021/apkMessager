package p000X;

import android.view.MenuItem;

/* renamed from: X.Jyu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class MenuItemOnMenuItemClickListenerC42175Jyu implements MenuItem.OnMenuItemClickListener {
    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        C24750yX.A0G(menuItem, 0);
        AbstractC41993JtO abstractC41993JtO = ((C37907Hzx) menuItem).A00;
        if (abstractC41993JtO == null) {
            return true;
        }
        abstractC41993JtO.A06();
        return true;
    }
}
