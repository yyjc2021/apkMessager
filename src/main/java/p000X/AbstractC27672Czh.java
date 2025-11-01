package p000X;

import android.app.Activity;
import android.content.Context;
import android.text.SpannableString;
import android.view.Window;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Czh */
/* loaded from: classes6.dex */
public abstract class AbstractC27672Czh {
    public static final C2H9 A00(C41681s6 c41681s6, MigColorScheme migColorScheme, AbstractC30254EFd abstractC30254EFd) {
        Context context = c41681s6.A0C;
        C0DK c0dkA0H = AbstractC165637oT.A0H(context);
        c0dkA0H.A03(c41681s6.A0P(2132021282));
        c0dkA0H.A03("\u00a0");
        c0dkA0H.A05(abstractC30254EFd, 33);
        SpannableString spannableStringA0C = AbstractC22359AkK.A0C(c0dkA0H, context.getResources().getString(2132021283));
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        AbstractC165627oS.A1O(c2heA05, spannableStringA0C);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2S();
        c2heA05.A0r(10.0f);
        c2heA05.A0u(10.0f);
        c2heA05.A0L();
        c2heA05.A2A("meta_verified_theme_header");
        return c2heA05.A2N();
    }

    public static final void A01(Activity activity) {
        Window window = activity.getWindow();
        if (window != null) {
            window.addFlags(56);
        }
        AbstractC42681u7.A02(null, AbstractC43031uk.A00(), new C43330KdX(activity, null, 6, 2000L), AbstractC93754aD.A10(), 2);
    }
}
