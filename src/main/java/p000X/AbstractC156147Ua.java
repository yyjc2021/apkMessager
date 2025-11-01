package p000X;

import android.view.Menu;
import android.view.MenuItem;
import com.facebook.orca.R;
import com.facebook.user.model.User;

/* renamed from: X.7Ua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC156147Ua {
    public static final void A00(Menu menu, User user) {
        MenuItem menuItemFindItem = menu.findItem(R.id._name_removed__res_0x7f0b0263);
        if (menuItemFindItem != null) {
            menuItemFindItem.setTitle(user.A02() == C2MA.NOT_BLOCKED ? 2132025699 : 2132025972);
        }
    }
}
