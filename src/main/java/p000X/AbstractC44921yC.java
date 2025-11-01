package p000X;

import android.view.View;
import com.facebook.orca.R;

/* renamed from: X.1yC */
/* loaded from: classes2.dex */
public abstract class AbstractC44921yC {
    public static final InterfaceC875145m A00(View view) {
        if (view == null) {
            throw AnonymousClass001.A0P("The ContentViewManager can't be found without a view");
        }
        AbstractC44931yD.A00();
        int i = 0;
        boolean z = false;
        do {
            i++;
            if (view.getId() == 16908290) {
                z = true;
            }
            Object tag = view.getTag(R.id._name_removed__res_0x7f0b059d);
            if (tag == null) {
                Object parent = view.getParent();
                if (!(parent instanceof View)) {
                    break;
                }
                view = (View) parent;
            } else {
                if (tag instanceof InterfaceC875145m) {
                    return (InterfaceC875145m) tag;
                }
                throw C18O.A0W("This view's content_view_manager_tag should contain the ContentViewManager instance, or be null, but it contains a ", AnonymousClass001.A0Y(tag));
            }
        } while (view != null);
        throw new IllegalStateException(AbstractC10760Rg.A0I(i, "There is no ContentViewManager in this view hierarchy! Checked ", " views and did", z ? "" : " not", " see android.R.id.content"));
    }
}
