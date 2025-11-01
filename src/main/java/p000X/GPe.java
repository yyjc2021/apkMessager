package p000X;

import android.content.Context;
import android.net.Uri;
import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class GPe {
    public static final Uri A03;
    public static final Uri A04 = AbstractC93734aB.A0G("https://www.facebook.com/help/105399436216001?ref=learn_more");
    public final C0K4 A01 = AnonymousClass016.A01(C36207HJj.A00);
    public final Context A00 = FbInjector.A00();
    public final C0K4 A02 = AnonymousClass016.A01(C36208HJk.A00);

    static {
        Uri uri = Uri.parse("fb-messenger://fxcal/settings/individual_setting?node_identifier=im_username&entrypoint=messenger_edit_username");
        C24750yX.A0C(uri);
        A03 = uri;
    }

    @NeverInline
    public GPe() {
    }

    public static final SpannableString A00(Uri uri, FbUserSession fbUserSession, GPe gPe, String str, String str2) {
        C0DK c0dkA0D = AbstractC22361AkM.A0D(gPe.A00, str);
        c0dkA0D.A03(" ");
        AbstractC165617oR.A15(c0dkA0D, str2, new C32402FFs(uri, fbUserSession, gPe), 33);
        return c0dkA0D.A00();
    }
}
