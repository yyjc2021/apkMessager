package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1fv */
/* loaded from: classes2.dex */
public abstract class AbstractC35411fv {
    public static final C28301Dr A00(Context context, Function1 function1) {
        C24750yX.A0G(context, 0);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(context, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        C1Dq c1Dq = new C1Dq((C4DX) ((C49Y) C28231Dh.A01(context, 65619)));
        c1Dq.A05(new C63632uO(function1, 4), "INBOX_MULTI_SELECT_MODE_TOGGLED");
        return c1Dq.A02();
    }

    public static final void A01(Context context, EnumC680638i enumC680638i) {
        Intent intentA08 = AnonymousClass001.A08("FOLDER_MULTI_SELECT_BULK_ACTION_BUTTON_CLICKED");
        C1BN.A0D(context);
        intentA08.putExtra("extra_multi_select_bulk_action_button", enumC680638i);
        C18Q.A0K(context, intentA08);
    }

    public static final void A02(Context context, boolean z) {
        C24750yX.A0G(context, 1);
        Intent intentA08 = AnonymousClass001.A08("FOLDER_MULTI_SELECT_MODE_TOGGLED");
        intentA08.putExtra("multi_select_toggle_state", z);
        C18Q.A0K(context, intentA08);
    }

    public static final void A03(Context context, boolean z) {
        Intent intentA08 = AnonymousClass001.A08("INBOX_MULTI_SELECT_MODE_TOGGLED");
        intentA08.putExtra("multi_select_toggle_state", z);
        C18Q.A0K(context, intentA08);
    }
}
