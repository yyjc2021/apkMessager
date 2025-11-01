package p000X;

import android.view.MenuItem;
import android.view.View;

/* loaded from: classes6.dex */
public final class DEe implements MenuItem.OnMenuItemClickListener {
    public final /* synthetic */ View A00;
    public final /* synthetic */ BTR A01;

    public DEe(View view, BTR btr) {
        this.A01 = btr;
        this.A00 = view;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        ((View.OnClickListener) this.A01.A00).onClick(this.A00);
        return true;
    }
}
