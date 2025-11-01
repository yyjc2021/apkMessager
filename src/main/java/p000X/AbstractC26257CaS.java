package p000X;

import android.content.Context;
import android.net.Uri;
import android.util.TypedValue;
import android.view.View;
import android.widget.PopupWindow;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.CaS */
/* loaded from: classes6.dex */
public abstract class AbstractC26257CaS {
    public static final void A00(Uri uri, View view, C2ON c2on, FbUserSession fbUserSession, C45761zk c45761zk, MigColorScheme migColorScheme, String str, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, Function0 function07, Function0 function08, Function0 function09, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        C24750yX.A0G(fbUserSession, 0);
        AbstractC93764aE.A0j(1, view, migColorScheme, c45761zk);
        Context context = view.getContext();
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
        C03G c03gA0x = AbstractC22352AkD.A0x();
        C29684Dwd c29684DwdA01 = C29684Dwd.A01(c03gA0x, 47);
        C29692Dwl c29692Dwl = new C29692Dwl(function0, c29684DwdA01, 41);
        C29692Dwl c29692Dwl2 = new C29692Dwl(function02, c29684DwdA01, 42);
        C29692Dwl c29692Dwl3 = new C29692Dwl(function03, c29684DwdA01, 43);
        C29692Dwl c29692Dwl4 = new C29692Dwl(function04, c29684DwdA01, 44);
        C29692Dwl c29692Dwl5 = new C29692Dwl(function05, c29684DwdA01, 45);
        C29692Dwl c29692Dwl6 = new C29692Dwl(c29684DwdA01, function06, 46);
        C29692Dwl c29692Dwl7 = new C29692Dwl(function07, c29684DwdA01, 47);
        C29692Dwl c29692Dwl8 = new C29692Dwl(c29684DwdA01, function08, 48);
        C29692Dwl c29692Dwl9 = function09 != null ? new C29692Dwl(c29684DwdA01, function09, 49) : null;
        C25229Bsg c25229Bsg = new C25229Bsg();
        c25229Bsg.A02 = fbUserSession;
        c25229Bsg.A04 = migColorScheme;
        c25229Bsg.A03 = c45761zk;
        c25229Bsg.A0J = z;
        c25229Bsg.A01 = c2on;
        c25229Bsg.A05 = str;
        c25229Bsg.A00 = uri;
        c25229Bsg.A0L = z2;
        c25229Bsg.A0G = z3;
        c25229Bsg.A0M = z4;
        c25229Bsg.A0K = z5;
        c25229Bsg.A0I = z6;
        c25229Bsg.A0H = z7;
        c25229Bsg.A0F = z8;
        c25229Bsg.A0D = c29692Dwl;
        c25229Bsg.A08 = c29692Dwl2;
        c25229Bsg.A09 = c29692Dwl3;
        c25229Bsg.A0C = c29692Dwl4;
        c25229Bsg.A0E = c29692Dwl5;
        c25229Bsg.A0A = c29692Dwl6;
        c25229Bsg.A0B = c29692Dwl7;
        c25229Bsg.A06 = c29692Dwl8;
        c25229Bsg.A07 = c29692Dwl9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        PopupWindow popupWindow = new PopupWindow((View) LithoView.A03(c25229Bsg, c41681s6A0L), -2, -2, true);
        c03gA0x.element = popupWindow;
        popupWindow.setElevation(50.0f);
        context.getResources();
        int iApplyDimension = (int) TypedValue.applyDimension(1, 180.0f, C18O.A08(context));
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, 20.0f, C18O.A08(context));
        PopupWindow popupWindow2 = (PopupWindow) c03gA0x.element;
        if (!AbstractC49292Ff.A00(context)) {
            iApplyDimension2 = (-iApplyDimension) - iApplyDimension2;
        }
        popupWindow2.showAsDropDown(view, iApplyDimension2, 0, 8388613);
    }
}
