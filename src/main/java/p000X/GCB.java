package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.user.model.UserKey;

/* loaded from: classes7.dex */
public final class GCB {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ EI1 A01;

    public GCB(FbUserSession fbUserSession, EI1 ei1) {
        this.A01 = ei1;
        this.A00 = fbUserSession;
    }

    public void A00(View view, UserKey userKey, String str) {
        EI1 ei1 = this.A01;
        FbUserSession fbUserSession = this.A00;
        AbstractC272018e.A05(100131);
        Context context = view.getContext();
        C24750yX.A0F(context);
        FFv fFvA01 = C34395GLy.A01(context);
        MenuItemC42184Jz3 menuItemC42184Jz3A0M = fFvA01.A0M(fFvA01, C18O.A0f(ei1.A0K, str, 2132027399), R.id._name_removed__res_0x7f0b12e0, 0);
        fFvA01.A0O(menuItemC42184Jz3A0M);
        menuItemC42184Jz3A0M.A02(AbstractC165617oR.A0D(ei1.A0L).A04(EnumC34131dQ.A6A));
        fFvA01.A0R(new C34838GgF(fbUserSession, ei1, userKey, str));
        C34395GLy.A00(context, fFvA01).show();
    }

    public void A01(UserKey userKey) {
        EI1 ei1 = this.A01;
        if (ei1.A06 != null) {
            ei1.A03();
            FwU fwU = ei1.A06;
            if (fwU != null) {
                EGJ egj = fwU.A00;
                if (egj.A0c != null) {
                    ECG.A0V(egj).A00("seensheet_click_user_info");
                    egj.A0c.A0B(userKey);
                }
            }
        }
    }
}
