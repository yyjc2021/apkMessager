package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Locale;

/* renamed from: X.GHg */
/* loaded from: classes7.dex */
public final class C34302GHg {
    public final C273418w A00 = AbstractC165607oQ.A0O();

    public static final void A00(FbUserSession fbUserSession, C34302GHg c34302GHg, String str, String str2) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "stories_interactive_feedback");
        if (c62112rgA0A.isSampled()) {
            try {
                GCA gca = (GCA) C1C7.A05(fbUserSession, 101145);
                String strA01 = gca.A01();
                String strA00 = gca.A00();
                Locale locale = Locale.getDefault();
                C24750yX.A0C(locale);
                String upperCase = str.toUpperCase(locale);
                C24750yX.A0C(upperCase);
                c62112rgA0A.A5q(EnumC30349EJg.valueOf(upperCase), "action");
                c62112rgA0A.A7f("tray_session_id", strA01);
                ECH.A1G(c62112rgA0A, "viewer_session_id", strA00, str2);
                AbstractC93734aB.A1L(c62112rgA0A, strA01);
                c62112rgA0A.Beo();
            } catch (Exception e) {
                C0NH c0nhA06 = C273418w.A06(c34302GHg.A00);
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                c0nhA06.DBI("LocationStickerInteractionLogger", message);
            }
        }
    }
}
