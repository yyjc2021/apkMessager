package p000X;

import android.view.MenuItem;
import android.view.View;
import java.util.List;

/* loaded from: classes5.dex */
public final class A8O implements InterfaceC44202Ksk {
    public View A00;
    public InterfaceC164647mX A01;
    public List A02;

    @Override // p000X.InterfaceC44202Ksk
    public boolean onMenuItemClick(MenuItem menuItem) {
        C24750yX.A0G(menuItem, 0);
        InterfaceC22188AhH interfaceC22188AhH = (InterfaceC22188AhH) this.A02.get(menuItem.getItemId());
        View view = this.A00;
        return interfaceC22188AhH.Bux(AbstractC93734aB.A0B(view), view, this.A01);
    }
}
