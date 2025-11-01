package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbavatar.config.AvatarConfigRepository;

/* loaded from: classes6.dex */
public final class D1B {
    public static final void A00(FbUserSession fbUserSession, Boolean bool, Integer num, Long l, boolean z) {
        if (C18N.A1X(C1CO.A0A(fbUserSession), 36319798233677488L)) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1791));
            if (c62112rgA0A.isSampled()) {
                AvatarConfigRepository avatarConfigRepository = (AvatarConfigRepository) C1C7.A02(null, fbUserSession, 67685);
                AbstractC93734aB.A1M(c62112rgA0A, "");
                c62112rgA0A.A7f("has_avatar", String.valueOf(AnonymousClass001.A1S(avatarConfigRepository.A00)));
                c62112rgA0A.A7f("is_sender", String.valueOf(bool));
                c62112rgA0A.A7f("ig_user_id", null);
                c62112rgA0A.A7f("sticker_template_id", null);
                c62112rgA0A.A7f("avatar_id", null);
                c62112rgA0A.A7f("revision_id", String.valueOf(l));
                c62112rgA0A.A7f("style_id", num != null ? AbstractC141356jR.A00(num) : null);
                c62112rgA0A.A5N("is_sticker_mustache_convergence", Boolean.valueOf(z));
                c62112rgA0A.Beo();
            }
        }
    }
}
