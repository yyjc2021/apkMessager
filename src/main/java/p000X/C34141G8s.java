package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.runtimepermissions.RequestPermissionsConfig;

/* renamed from: X.G8s, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34141G8s {
    public final /* synthetic */ EWZ A00;

    public C34141G8s(EWZ ewz) {
        this.A00 = ewz;
    }

    public void A00() {
        EWZ ewz = this.A00;
        Context context = ewz.A00;
        Fragment fragment = ewz.A01;
        FbUserSession fbUserSession = ewz.A03;
        C18O.A1K(context, 0, fragment);
        C24750yX.A0G(fbUserSession, 2);
        C4MP c4mp = (C4MP) AbstractC272018e.A05(136);
        C6F3 c6f3 = new C6F3();
        c6f3.A03 = context.getResources().getString(2132026126);
        RequestPermissionsConfig requestPermissionsConfigA0V = ECJ.A0V(context.getResources(), c6f3, 2132026125, 2, false);
        AbstractC272018e.A0F(c4mp);
        try {
            C44887LAf c44887LAf = new C44887LAf(context, fragment);
            AbstractC272018e.A0D();
            c44887LAf.AHe(requestPermissionsConfigA0V, new M0k(fbUserSession, fragment, 2), AbstractC33541FrL.A00);
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }
}
