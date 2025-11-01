package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes5.dex */
public final class A1L {
    public static final A1L A00 = new A1L();

    public final void A00(Context context, Uri uri, FbUserSession fbUserSession, String str, String str2) {
        C24750yX.A0G(fbUserSession, 0);
        if (uri != null) {
            Uri uriBuild = C0C4.A04(uri.toString()).buildUpon().appendQueryParameter("bot_response_id", str).appendQueryParameter("agent_id", str2).build();
            C187228rQ c187228rQA0c = AbstractC165627oS.A0c();
            C15450fI c15450fI = new C15450fI(new C16070gR("com.facebook.orca.notify.SECURE_VIEW"));
            if (((C40691qE) C272118f.A01(16691)).A03() && C18N.A1X(C1CO.A08(), 36310632788919332L)) {
                C24750yX.A0F(uriBuild);
                ((C41719JmP) C271918d.A00(115075).get()).A00(context, new ABB(context, uriBuild, fbUserSession, c187228rQA0c, c15450fI), null, "url_interstitial");
            } else {
                C24750yX.A0F(uriBuild);
                if (c15450fI.Bd4(context, uriBuild)) {
                    return;
                }
                c187228rQA0c.A02(context, uriBuild, fbUserSession);
            }
        }
    }
}
