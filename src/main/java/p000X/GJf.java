package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes7.dex */
public final class GJf {
    public static final GJf A00 = new GJf();

    public final void A00(Context context, Uri uri, View view, FbUserSession fbUserSession, String str) {
        String queryParameter;
        Long lA0g;
        C273418w c273418wA00 = C27791Ba.A00(context, 100956);
        if (uri == null || (queryParameter = uri.getQueryParameter(C18M.A00(57))) == null || (lA0g = AbstractC18180ln.A0g(queryParameter)) == null) {
            return;
        }
        long jLongValue = lA0g.longValue();
        ThreadKey threadKeyA06 = ThreadKey.A06(jLongValue);
        ((CXE) C1C7.A05(fbUserSession, 82793)).A00(C0RG.A00, jLongValue);
        C272118f.A01(67757);
        if (C113005Rn.A00(fbUserSession)) {
            C0M4 c0m4 = c273418wA00.A00;
            C33738Fun c33738FunA00 = ((Fh7) c0m4.get()).A00(fbUserSession);
            c33738FunA00.A00.ABM();
            ((Fh7) c0m4.get()).A02(fbUserSession, new C35046Gjd(context, uri, view, fbUserSession, c273418wA00, c33738FunA00, str), threadKeyA06);
            return;
        }
        Intent intentA0D = AbstractC93734aB.A0D(uri);
        if (str != null) {
            intentA0D.putExtra(AbstractC76793hO.A00(224), str);
        }
        intentA0D.putExtra("skip_channel_list_when_opening_channel", true);
        AbstractC10200Or.A09(context, intentA0D);
    }
}
