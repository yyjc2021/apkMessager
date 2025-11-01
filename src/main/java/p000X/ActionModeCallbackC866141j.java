package p000X;

import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.41j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ActionModeCallbackC866141j implements ActionMode.Callback {
    public final List A00 = new ArrayList();

    @Override // android.view.ActionMode.Callback
    public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        boolean zA0Q = C24750yX.A0Q(0, actionMode, menuItem);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            if (((C4ZO) it.next()).BnX(menuItem)) {
                return zA0Q;
            }
        }
        return false;
    }

    @Override // android.view.ActionMode.Callback
    public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        boolean zA0V = C24750yX.A0V(actionMode, menu);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((C4ZO) it.next()).ByZ(menu);
        }
        return zA0V;
    }

    @Override // android.view.ActionMode.Callback
    public void onDestroyActionMode(ActionMode actionMode) {
        C24750yX.A0G(actionMode, 0);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // android.view.ActionMode.Callback
    public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        boolean z;
        C24750yX.A0I(actionMode, menu);
        Iterator it = this.A00.iterator();
        while (true) {
            while (it.hasNext()) {
                z = ((C4ZO) it.next()).CLi(menu) || z;
            }
            return z;
        }
    }
}
