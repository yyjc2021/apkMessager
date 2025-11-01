package p000X;

import android.view.MenuItem;

/* renamed from: X.0UX, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0UX {
    public static void A00(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof C0TU) {
            ((C0TU) menuItem).Cxi(charSequence);
        } else {
            menuItem.setContentDescription(charSequence);
        }
    }
}
