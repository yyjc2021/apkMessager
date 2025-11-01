package p000X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.text.TextUtils;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import androidx.preference.Preference;

/* renamed from: X.Jz2, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class MenuItemOnMenuItemClickListenerC42183Jz2 implements MenuItem.OnMenuItemClickListener, View.OnCreateContextMenuListener {
    public Preference A00;

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        Preference preference = this.A00;
        CharSequence charSequenceA06 = preference.A06();
        if (!preference.A0K || TextUtils.isEmpty(charSequenceA06)) {
            return;
        }
        contextMenu.setHeaderTitle(charSequenceA06);
        contextMenu.add(0, 0, 0, 2132021055).setOnMenuItemClickListener(this);
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        Preference preference = this.A00;
        Context context = preference.A0b;
        ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
        CharSequence charSequenceA06 = preference.A06();
        clipboardManager.setPrimaryClip(ClipData.newPlainText("Preference", charSequenceA06));
        AbstractC165607oQ.A1G(context, C18O.A0f(context, charSequenceA06, 2132030697), 0);
        return true;
    }
}
