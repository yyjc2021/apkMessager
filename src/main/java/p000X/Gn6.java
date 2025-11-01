package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.repository.user.UserDataModel;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class Gn6 implements HNC {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C30445ENk A01;

    public Gn6(FbUserSession fbUserSession, C30445ENk c30445ENk) {
        this.A01 = c30445ENk;
        this.A00 = fbUserSession;
    }

    @Override // p000X.HNC
    public void Bwj(ImmutableList immutableList) {
        if (immutableList.isEmpty()) {
            C30445ENk.A01(this.A00, this.A01);
            return;
        }
        C30445ENk c30445ENk = this.A01;
        C22G c22g = (C22G) c30445ENk.A03.get();
        User user = (User) C18N.A0p(immutableList);
        c22g.A00(c30445ENk, new UserDataModel(user, user != null ? "SUCCESS" : "DATA_NOT_EXIST"));
    }
}
