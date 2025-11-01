package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5Ur */
/* loaded from: classes4.dex */
public final class C113635Ur {
    public final C273418w A00;
    public final C273418w A01;
    public final Context A02;
    public final C1Ae A03;

    public C113635Ur(C1Ae c1Ae) {
        this.A03 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        Context context = (Context) AbstractC272018e.A09(interfaceC76673fl, 66026);
        this.A02 = context;
        this.A00 = C27791Ba.A00(context, 131196);
        this.A01 = C273318u.A03(interfaceC76673fl, 100163);
    }

    public static final boolean A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343243722925838L);
    }

    @NeverInline
    public static final boolean A01(FbUserSession fbUserSession) {
        return C18N.A1X(C1CO.A05(fbUserSession), 72343793478674626L);
    }

    public final boolean A02(ThreadSummary threadSummary) {
        return !((C113355Tl) C273418w.A0D(this.A01)).A09(threadSummary) && C18N.A1X(C1CO.A08(), 36323414595752139L);
    }
}
