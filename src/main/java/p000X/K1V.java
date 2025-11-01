package p000X;

import android.view.MenuItem;
import android.widget.PopupMenu;
import com.facebook.orca.R;

/* loaded from: classes8.dex */
public final class K1V implements PopupMenu.OnMenuItemClickListener {
    public final /* synthetic */ KCQ A00;

    public K1V(KCQ kcq) {
        this.A00 = kcq;
    }

    @Override // android.widget.PopupMenu.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        KCQ kcq = this.A00;
        int itemId = menuItem.getItemId();
        InterfaceC44613KzX interfaceC44613KzX = kcq.A0E;
        if (interfaceC44613KzX == null) {
            return false;
        }
        if (itemId == R.id._name_removed__res_0x7f0b0a6c) {
            return interfaceC44613KzX.BQL();
        }
        if (itemId == R.id._name_removed__res_0x7f0b08f4) {
            return interfaceC44613KzX.BQJ();
        }
        if (itemId == R.id._name_removed__res_0x7f0b145f) {
            return interfaceC44613KzX.BQy();
        }
        if (itemId == R.id._name_removed__res_0x7f0b073c) {
            return interfaceC44613KzX.BQj();
        }
        if (itemId == R.id._name_removed__res_0x7f0b00b1) {
            return interfaceC44613KzX.BPu();
        }
        return false;
    }
}
