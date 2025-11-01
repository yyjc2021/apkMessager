package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import redex.C$StoreFenceHelper;

/* renamed from: X.CiV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26722CiV {
    public final C26164CVb A00;

    public C26722CiV(FbUserSession fbUserSession, HighlightsFeedContent highlightsFeedContent, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C26164CVb c26164CVb = new C26164CVb();
        c26164CVb.A01 = C1Y9.A02;
        c26164CVb.A04 = C1YE.A01;
        c26164CVb.A00 = fbUserSession;
        c26164CVb.A02 = highlightsFeedContent;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c26164CVb;
    }
}
