package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;

/* renamed from: X.8CY */
/* loaded from: classes5.dex */
public final class C8CY {
    public static final C8CY A00 = new C8CY();

    public final void A00(Context context) {
        C24750yX.A0G(context, 0);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        boolean zAc4 = mobileConfigUnsafeContext.Ac4(36317027979374579L);
        boolean zAc42 = mobileConfigUnsafeContext.Ac4(36317027979309042L);
        if (zAc4) {
            QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
            if (qPLInstance == null) {
                throw AnonymousClass001.A0T("we need qpl, test will assert on this event");
            }
            qPLInstance.markerStart(11279966);
            qPLInstance.markerEnd(11279966, (short) 2);
        }
        if (zAc42) {
            AbstractC205059o7.A00(context, true);
        }
    }
}
