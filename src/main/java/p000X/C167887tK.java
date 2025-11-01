package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.7tK */
/* loaded from: classes5.dex */
public final class C167887tK {
    public static final void A00(FbUserSession fbUserSession, Integer num) {
        String str;
        C24750yX.A0I(fbUserSession, num);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "avatar_editor_exit_nux_promo_avatar_stickers");
        if (c62112rgA0A.isSampled()) {
            switch (num.intValue()) {
                case 0:
                    str = "PRESENT";
                    break;
                case 1:
                    str = "ACTION";
                    break;
                default:
                    str = "COMPLETE";
                    break;
            }
            c62112rgA0A.A7f("stage", C24750yX.A04(str));
            c62112rgA0A.Beo();
        }
    }
}
