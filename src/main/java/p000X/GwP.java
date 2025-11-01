package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class GwP implements E8R {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ DB5 A01;
    public final /* synthetic */ C134936Up A02;
    public final /* synthetic */ User A03;

    public GwP(FbUserSession fbUserSession, DB5 db5, C134936Up c134936Up, User user) {
        this.A01 = db5;
        this.A02 = c134936Up;
        this.A03 = user;
        this.A00 = fbUserSession;
    }

    @Override // p000X.E8R
    public final void onClick(View view) {
        C24750yX.A0G(view, 0);
        DB5 db5 = this.A01;
        EOX eoxA01 = ((GQ3) C273418w.A0D(db5.A0A)).A01(view, DB5.A02(db5));
        C134936Up c134936Up = this.A02;
        K2O k2o = eoxA01.A04;
        C24750yX.A0C(k2o);
        C37365Hoo c37365HooA02 = eoxA01.A02();
        User user = this.A03;
        FbUserSession fbUserSession = this.A00;
        c37365HooA02.inflate(R.menu._name_removed__res_0x7f0f0008, k2o);
        C134896Ul c134896Ul = c134936Up.A00;
        C134896Ul.A00(k2o, fbUserSession, c134896Ul, user);
        AbstractC156147Ua.A00(k2o, user);
        eoxA01.A01 = new C34535Gb7(0, fbUserSession, c134936Up, user);
        c134896Ul.A07.hideSoftInputFromWindow(view.getWindowToken(), 0);
        eoxA01.A01();
    }
}
