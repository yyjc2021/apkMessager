package p000X;

import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import com.facebook.payments.p093ui.PaymentsFormSaveButton;
import com.facebook.widget.titlebar.TitleBarButtonSpec;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.JFt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40474JFt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void A00(Menu menu, List list) {
        int i;
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            TitleBarButtonSpec titleBarButtonSpec = (TitleBarButtonSpec) it.next();
            int i3 = titleBarButtonSpec.A07;
            Number numberValueOf = i3 != -1 ? Integer.valueOf(i3) : (Number) AbstractC41187Jdb.A00.get(i2);
            C24750yX.A0F(numberValueOf);
            MenuItem menuItemAdd = menu.add(0, numberValueOf.intValue(), 0, "");
            View view = titleBarButtonSpec.A09;
            if (view != null) {
                menuItemAdd.setActionView(view);
            } else {
                int i4 = titleBarButtonSpec.A03;
                if (i4 != 0) {
                    menuItemAdd.setActionView(i4);
                    View actionView = menuItemAdd.getActionView();
                    if (actionView != 0) {
                        if (actionView instanceof InterfaceC44141Krl) {
                            InterfaceC44141Krl interfaceC44141Krl = (InterfaceC44141Krl) actionView;
                            if (titleBarButtonSpec.A0I || (i = titleBarButtonSpec.A04) == -1) {
                                i = titleBarButtonSpec.A02;
                            }
                            ((PaymentsFormSaveButton) interfaceC44141Krl).A00.setTextColor(i);
                        }
                        actionView.setContentDescription(titleBarButtonSpec.A0C);
                        actionView.setSelected(titleBarButtonSpec.A0K);
                    }
                }
            }
            int i5 = titleBarButtonSpec.A05;
            if (i5 != -1) {
                menuItemAdd.setIcon(i5);
            }
            String str = titleBarButtonSpec.A0E;
            if (str != null) {
                menuItemAdd.setTitle(str);
            }
            String str2 = titleBarButtonSpec.A0C;
            if (str2 != null) {
                C0UX.A00(menuItemAdd, str2);
            }
            menuItemAdd.setShowAsAction(titleBarButtonSpec.A08);
            menuItemAdd.setEnabled(titleBarButtonSpec.A0I);
            i2++;
            if (i2 >= AbstractC41187Jdb.A00.size()) {
                return;
            }
        }
    }
}
