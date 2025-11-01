package p000X;

import android.view.MenuItem;

/* renamed from: X.Jyw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class MenuItemOnMenuItemClickListenerC42177Jyw implements MenuItem.OnMenuItemClickListener {
    public final /* synthetic */ C38901Ic7 A00;
    public final /* synthetic */ String A01;

    public MenuItemOnMenuItemClickListenerC42177Jyw(C38901Ic7 c38901Ic7, String str) {
        this.A00 = c38901Ic7;
        this.A01 = str;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        C38901Ic7 c38901Ic7 = this.A00;
        AbstractC18000lS.A02(c38901Ic7.A00, this.A01, null);
        ECH.A1T(ECH.A0e(c38901Ic7.A01), 2132025130);
        return true;
    }
}
