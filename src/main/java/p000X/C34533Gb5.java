package p000X;

import android.view.MenuItem;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;

/* renamed from: X.Gb5, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34533Gb5 implements InterfaceC44202Ksk {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ EYC A01;
    public final /* synthetic */ C7YI A02;

    public C34533Gb5(FbUserSession fbUserSession, EYC eyc, C7YI c7yi) {
        this.A02 = c7yi;
        this.A01 = eyc;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC44202Ksk
    public final boolean onMenuItemClick(MenuItem menuItem) {
        C7YI c7yi = this.A02;
        EYC eyc = this.A01;
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0I(menuItem, eyc);
        C134896Ul c134896Ul = c7yi.A01;
        User user = eyc.A06;
        C24750yX.A0C(user);
        return C134896Ul.A02(menuItem, fbUserSession, c134896Ul, user);
    }
}
