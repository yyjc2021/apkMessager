package p000X;

import android.os.Handler;
import android.os.Message;
import android.view.MenuItem;

/* renamed from: X.Jvn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class MenuItemOnMenuItemClickListenerC42120Jvn implements Handler.Callback, MenuItem.OnMenuItemClickListener {
    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            return false;
        }
        ((AbstractC41993JtO) message.obj).A06();
        return true;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ((C37943I1n) menuItem).A00.A06();
        return true;
    }
}
