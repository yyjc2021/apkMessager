package p000X;

import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.msys.mci.AuthData;
import com.facebook.msys.mci.RedactedString;
import java.util.Collections;
import java.util.List;

/* renamed from: X.1Nm */
/* loaded from: classes2.dex */
public final class C1Nm {
    public final C273418w A00 = C273318u.A00(68349);

    public static final AuthData A00(ViewerContext viewerContext) {
        String str;
        int i;
        C30841Pv c30841Pv = (C30841Pv) C272118f.A01(65570);
        C30851Pw c30851Pw = (C30851Pw) C272118f.A01(114698);
        RedactedString redactedString = new RedactedString(viewerContext.mAuthToken);
        boolean zBooleanValue = ((Boolean) AbstractC272018e.A05(98344)).booleanValue();
        String strA04 = c30841Pv.A04(C1QL.A2i);
        AuthData authData = AuthData.$redex_init_class;
        String str2 = C30851Pw.A00(c30851Pw).A01;
        if (strA04 == null) {
            strA04 = "";
        }
        String str3 = viewerContext.mUserId;
        String str4 = viewerContext.mUsername;
        List listSingletonList = Collections.singletonList(viewerContext.mSessionCookiesString);
        C24750yX.A0C(listSingletonList);
        if (zBooleanValue) {
            str = ((ViewerContext) AbstractC272018e.A05(98345)).mUserId;
            i = 3;
        } else {
            str = null;
            i = 0;
        }
        return new AuthData(redactedString, null, str2, strA04, str3, null, null, null, str4, listSingletonList, str, i, null);
    }
}
