package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbavatar.config.AvatarConfigRepository;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.7VH, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7VH {
    @NeverInline
    public static Integer A00(FbUserSession fbUserSession) {
        C141366jS c141366jS;
        C24750yX.A0G(fbUserSession, 0);
        AbstractC272018e.A05(68513);
        AvatarConfigRepository avatarConfigRepository = (AvatarConfigRepository) C1C7.A05(fbUserSession, 67685);
        if (!C157607aJ.A00(fbUserSession) || (c141366jS = avatarConfigRepository.A00) == null) {
            return null;
        }
        return c141366jS.A03;
    }
}
