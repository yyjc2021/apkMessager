package p000X;

import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Gzo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35720Gzo implements HQN {
    @Override // p000X.HQN
    public int AjV(FbUserSession fbUserSession) {
        return AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS;
    }

    @Override // p000X.HQN
    public long BAt(FbUserSession fbUserSession) {
        return 1000L;
    }

    @Override // p000X.HQN
    public long BAu(FbUserSession fbUserSession) {
        return 60000L;
    }
}
