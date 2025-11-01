package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.nativesharesheet.NativeShareSheetHscrollButtonImplementation;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cbo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26337Cbo {
    public static NativeShareSheetHscrollButtonImplementation A00(FbUserSession fbUserSession, ThreadSummary threadSummary, MigColorScheme migColorScheme, String str, String str2) {
        C18O.A1O(migColorScheme, 1, fbUserSession);
        NativeShareSheetHscrollButtonImplementation nativeShareSheetHscrollButtonImplementation = new NativeShareSheetHscrollButtonImplementation();
        nativeShareSheetHscrollButtonImplementation.A03 = migColorScheme;
        nativeShareSheetHscrollButtonImplementation.A02 = threadSummary;
        nativeShareSheetHscrollButtonImplementation.A04 = str;
        nativeShareSheetHscrollButtonImplementation.A05 = str2;
        nativeShareSheetHscrollButtonImplementation.A00 = fbUserSession;
        nativeShareSheetHscrollButtonImplementation.A01 = AbstractC22354AkF.A0I();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return nativeShareSheetHscrollButtonImplementation;
    }
}
