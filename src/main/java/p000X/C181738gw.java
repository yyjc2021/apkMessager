package p000X;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.8gw */
/* loaded from: classes5.dex */
public final class C181738gw {
    public MigColorScheme A00;

    public final void A00(Context context, View view, PopupWindow.OnDismissListener onDismissListener, FbUserSession fbUserSession, ThreadKey threadKey, List list, int i, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        MigColorScheme migColorScheme = this.A00;
        if (migColorScheme != null) {
            int iAeB = migColorScheme.AeB();
            C9A9 c9a9 = new C9A9(LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0139, (ViewGroup) null), -2, -2, true);
            c9a9.A01 = fbUserSession;
            c9a9.A00 = context;
            c9a9.setElevation(10.0f);
            if (!z) {
                c9a9.setOutsideTouchable(true);
                c9a9.setInputMethodMode(2);
                c9a9.setSoftInputMode(0);
                c9a9.getContentView().setFocusableInTouchMode(true);
            }
            Drawable drawable = context.getDrawable(C01903.composer_menu_rounded_corners);
            if (drawable != null) {
                AbstractC165617oR.A10(PorterDuff.Mode.SRC_IN, drawable, iAeB);
            }
            c9a9.getContentView().setBackgroundDrawable(drawable);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            int i2 = -(view.getMeasuredHeight() + ((AbstractC165627oS.A03(context) + (context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001b) * 2)) * list.size()));
            LithoView lithoView = (LithoView) AbstractC165617oR.A0B(c9a9.getContentView(), R.id._name_removed__res_0x7f0b0544);
            C24159BbI c24159BbI = new C24159BbI();
            c24159BbI.A00 = c9a9;
            c24159BbI.A01 = list;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A10(c24159BbI);
            c9a9.showAsDropDown(view, i, i2);
            c9a9.setOnDismissListener(onDismissListener);
            if (threadKey == null || !threadKey.A1L()) {
                return;
            }
            ((MobileConfigUnsafeContext) C1CO.A08()).Bfl(36319892722630412L);
        }
    }
}
