package p000X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class D8d {
    public static final void A00(Context context) throws Resources.NotFoundException {
        C24750yX.A0G(context, 1);
        C125865w9 c125865w9 = (C125865w9) C28231Dh.A01(context, 49309);
        context.getResources();
        String strA0q = AbstractC22360AkL.A0q(context);
        c125865w9.A02(new GRP(null, DC8.A00, null, context.getResources().getString(2132023187), strA0q, -1));
    }

    public static final void A01(View view, MigColorScheme migColorScheme, String str) {
        C24750yX.A0I(view, migColorScheme);
        ((C93834aM) AbstractC272018e.A07(AbstractC93734aB.A0B(view), 67082)).A03(view, migColorScheme, str);
    }

    public final void A02(Activity activity, MigColorScheme migColorScheme, String str, boolean z) {
        View viewFindViewById;
        AbstractC93764aE.A13(activity, migColorScheme, str);
        View viewFindViewById2 = activity.findViewById(R.id.content);
        if (z) {
            Object parent = viewFindViewById2.getParent();
            C24750yX.A0K(parent, C18M.A00(0));
            viewFindViewById = ((View) parent).findViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0e20);
        } else {
            viewFindViewById = null;
        }
        ((C93834aM) AbstractC272018e.A07(AbstractC93734aB.A0B(viewFindViewById2), 67082)).A00(null, viewFindViewById2, viewFindViewById, migColorScheme, null, str, null, -1, 0, false);
    }
}
