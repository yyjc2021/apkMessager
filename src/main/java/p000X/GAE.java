package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.links.api.VideoChatLink;

/* loaded from: classes7.dex */
public final class GAE {
    public final C273418w A00;
    public final Context A01;
    public final FbUserSession A02;

    public GAE(FbUserSession fbUserSession, Context context) {
        C18P.A1I(fbUserSession, context);
        this.A02 = fbUserSession;
        this.A01 = context;
        this.A00 = AbstractC29061Hl.A00(context, fbUserSession, 66479);
    }

    public final Integer A00() {
        VideoChatLink videoChatLink;
        C0M4 c0m4 = this.A00.A00;
        VideoChatLink videoChatLink2 = ((C40611px) c0m4.get()).A01;
        if (videoChatLink2 != null && videoChatLink2.A0c && C18N.A1X(C1CO.A08(), 2342156042873412015L) && (videoChatLink = ((C40611px) c0m4.get()).A01) != null && videoChatLink.A0d && C1CO.A0C(2342156042873412015L)) {
            return C0RG.A00;
        }
        VideoChatLink videoChatLink3 = ((C40611px) c0m4.get()).A01;
        if (videoChatLink3 != null && videoChatLink3.A0c && C18N.A1X(C1CO.A08(), 2342156042873412015L)) {
            return C0RG.A01;
        }
        VideoChatLink videoChatLink4 = ((C40611px) c0m4.get()).A01;
        if (videoChatLink4 != null && videoChatLink4.A0d && C18N.A1X(C1CO.A08(), 2342156042873412015L)) {
            return C0RG.A0C;
        }
        return null;
    }
}
