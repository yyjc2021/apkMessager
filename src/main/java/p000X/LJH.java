package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes9.dex */
public final class LJH extends ArrayAdapter {
    public InterfaceC76673fl A00;
    public OUR A01;
    public AbstractC48678NGv A02;

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        return false;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i) {
        return ((OUU) getItem(i)).BBP().ordinal();
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        FbUserSession fbUserSessionA0F = ECI.A0F(this.A00);
        return this.A01.BNs(view, viewGroup, fbUserSessionA0F, (OUU) getItem(i), this.A02);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return MJW.values().length;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i) {
        return ((OUU) getItem(i)).BBP().mSelectable;
    }
}
