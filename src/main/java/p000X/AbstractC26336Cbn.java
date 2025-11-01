package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.copylink.CopyLinkHscrollButtonImplementation;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cbn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26336Cbn {
    public static CopyLinkHscrollButtonImplementation A00(FbUserSession fbUserSession, ThreadSummary threadSummary, MigColorScheme migColorScheme, String str, String str2) {
        C18O.A1N(migColorScheme, 1, fbUserSession);
        CopyLinkHscrollButtonImplementation copyLinkHscrollButtonImplementation = new CopyLinkHscrollButtonImplementation();
        copyLinkHscrollButtonImplementation.A03 = migColorScheme;
        copyLinkHscrollButtonImplementation.A02 = threadSummary;
        copyLinkHscrollButtonImplementation.A04 = str;
        copyLinkHscrollButtonImplementation.A05 = str2;
        copyLinkHscrollButtonImplementation.A00 = fbUserSession;
        copyLinkHscrollButtonImplementation.A01 = AbstractC22354AkF.A0I();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return copyLinkHscrollButtonImplementation;
    }
}
