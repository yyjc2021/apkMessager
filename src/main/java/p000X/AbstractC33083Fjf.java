package p000X;

import android.R;
import android.app.Service;
import android.content.res.Resources;
import android.view.View;
import androidx.fragment.app.Fragment;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fjf */
/* loaded from: classes7.dex */
public abstract class AbstractC33083Fjf {
    public static final C32879Fdt A00(Fragment fragment) {
        int width;
        int height;
        if (AnonymousClass039.A00(fragment.getContext(), Service.class) != null) {
            Resources resourcesA05 = AbstractC93744aC.A05(fragment);
            C24750yX.A0C(resourcesA05);
            View view = fragment.mView;
            if (view == null) {
                throw AnonymousClass001.A0O();
            }
            View viewRequireViewById = view.getRootView().requireViewById(R.id.content);
            C24750yX.A0C(viewRequireViewById);
            width = viewRequireViewById.getWidth() - resourcesA05.getDimensionPixelSize(com.facebook.orca.R.dimen._name_removed__res_0x7f070013);
            height = ((viewRequireViewById.getHeight() - viewRequireViewById.getPaddingTop()) - viewRequireViewById.getPaddingBottom()) - resourcesA05.getDimensionPixelSize(com.facebook.orca.R.dimen._name_removed__res_0x7f07000a);
        } else {
            width = -1;
            height = -1;
        }
        C32879Fdt c32879Fdt = new C32879Fdt();
        c32879Fdt.A02 = width;
        c32879Fdt.A01 = height;
        c32879Fdt.A00 = -1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32879Fdt;
    }
}
