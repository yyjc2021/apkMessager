package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;

/* renamed from: X.Glp, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35175Glp implements InterfaceC36293HMu {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ GQK A01;

    public C35175Glp(FbUserSession fbUserSession, GQK gqk) {
        this.A01 = gqk;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC36293HMu
    public final void C3m(User user, String str) {
        this.A01.A03(user, str);
    }
}
