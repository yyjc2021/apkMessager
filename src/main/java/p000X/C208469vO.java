package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbavatar.config.AvatarConfigRepository;

/* renamed from: X.9vO */
/* loaded from: classes5.dex */
public final class C208469vO {
    public final boolean A00(Context context, FbUserSession fbUserSession) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, context);
        AbstractC272018e.A05(68513);
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 67685);
        C271918d c271918d = new C271918d(context, 132832);
        if (C18N.A1X(C1CO.A03(), 72340250130846355L) || C6XW.A00((C6XW) c271918d.get()).A05(fbUserSession, C5U1.A00)) {
            return false;
        }
        AvatarConfigRepository avatarConfigRepository = (AvatarConfigRepository) c29931LmA0L.get();
        c271918d.get();
        C141366jS c141366jS = avatarConfigRepository.A00;
        if (c141366jS == null || c141366jS.A07 != zA0Q) {
            return false;
        }
        C141366jS c141366jS2 = ((AvatarConfigRepository) c29931LmA0L.get()).A00;
        return (c141366jS2 != null ? c141366jS2.A03 : null) == C0RG.A01 && C157607aJ.A00(fbUserSession);
    }
}
