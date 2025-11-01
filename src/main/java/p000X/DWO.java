package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes6.dex */
public final class DWO implements InterfaceC22036AeY {
    public FbUserSession A00;
    public C62082rd A01;

    @Override // p000X.InterfaceC22036AeY
    public void BPl(Context context, InterfaceC1519178w interfaceC1519178w) {
        C7JZ c7jz;
        String str;
        C24750yX.A0I(context, interfaceC1519178w);
        if (!(interfaceC1519178w instanceof C7JZ) || (str = (c7jz = (C7JZ) interfaceC1519178w).A01) == null) {
            return;
        }
        C2J8 c2j8A10 = AbstractC165627oS.A10();
        String str2 = c7jz.A02;
        C24750yX.A0G(str2, 0);
        C62112rg c62112rgA0A = C18O.A0A(C2J8.A00(c2j8A10), "gen_ai_studio_msgr_creation_client_event");
        if (c62112rgA0A.isSampled()) {
            AbstractC22352AkD.A1D(c62112rgA0A, "in_thread_profile_admin_text_click");
            AbstractC22363AkO.A1G(c62112rgA0A, "profile_fbid", str2);
        }
        if (this.A01.A1Q() != null) {
            AbstractC272018e.A05(69362);
            AbstractC26249CaK.A00(context, this.A00, null, str2, str);
        }
    }
}
