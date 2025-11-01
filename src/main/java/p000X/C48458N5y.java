package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import redex.C$StoreFenceHelper;

/* renamed from: X.N5y */
/* loaded from: classes9.dex */
public final class C48458N5y {
    public static C48363N0d A00(Context context, FbUserSession fbUserSession, HighlightsFeedContent highlightsFeedContent) {
        C18Q.A0W(context, highlightsFeedContent, fbUserSession);
        C48363N0d c48363N0d = new C48363N0d();
        c48363N0d.A00 = context;
        c48363N0d.A05 = highlightsFeedContent;
        c48363N0d.A01 = fbUserSession;
        c48363N0d.A04 = C273318u.A01(context, 66265);
        c48363N0d.A03 = C273318u.A01(context, 131404);
        c48363N0d.A02 = C273518x.A00(83094);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c48363N0d;
    }
}
