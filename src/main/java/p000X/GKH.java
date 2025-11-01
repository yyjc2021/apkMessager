package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class GKH {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C273418w A03;
    public final /* synthetic */ E81 A04;
    public final /* synthetic */ MigColorScheme A05;

    public GKH(Context context, C0X0 c0x0, FbUserSession fbUserSession, C273418w c273418w, E81 e81, MigColorScheme migColorScheme) {
        this.A02 = fbUserSession;
        this.A00 = context;
        this.A04 = e81;
        this.A03 = c273418w;
        this.A01 = c0x0;
        this.A05 = migColorScheme;
    }

    public static final void A00(View.OnClickListener onClickListener, View view, GKH gkh, String str, String str2) {
        if (view.getParent() != null) {
            Context context = gkh.A00;
            ECK.A0f(context).A01(onClickListener, view, gkh.A05, null, str, str2, -1);
        }
    }

    public void A01(View view, User user) {
        DAU dau = (DAU) C273418w.A0D(this.A03);
        FbUserSession fbUserSession = this.A02;
        Context context = this.A00;
        C35253Gom c35253Gom = new C35253Gom(context, view, this, 4);
        dau.A04(context, GHO.A01, GHO.A02, fbUserSession, this.A04, null, c35253Gom, user, GHO.A00.toString(), false);
    }
}
