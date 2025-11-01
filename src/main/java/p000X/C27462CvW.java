package p000X;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.MenuItem;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$style.C01942;

/* renamed from: X.CvW */
/* loaded from: classes6.dex */
public final class C27462CvW {
    public final C1CI A00 = (C1CI) C272118f.A01(16424);

    public void A00(Context context, MenuItem menuItem) {
        this.A00.A01();
        C24750yX.A0G(context, 1);
        ContextThemeWrapper contextThemeWrapperA06 = C0DE.A06(context, R.attr._name_removed__res_0x7f04001a, C01942._name_removed__res_0x7f1f04dd);
        int iA01 = C0DE.A01(contextThemeWrapperA06, R.attr._name_removed__res_0x7f04023f, contextThemeWrapperA06.getColor(C01872._name_removed__res_0x7f18004d));
        menuItem.setIcon(C133596Pk.A00(contextThemeWrapperA06.getDrawable(C01892.msgr_ic_search), C0DE.A00(contextThemeWrapperA06), iA01));
    }
}
