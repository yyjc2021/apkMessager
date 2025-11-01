package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Iterator;

/* renamed from: X.O4x */
/* loaded from: classes9.dex */
public final class C49938O4x implements C4LW {

    /* renamed from: $t */
    public final int f3005$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final boolean A05;

    public C49938O4x(Object obj, Object obj2, Object obj3, Object obj4, String str, int i, boolean z) {
        this.f3005$t = i;
        this.A03 = obj4;
        this.A01 = obj2;
        this.A05 = z;
        this.A04 = str;
        this.A00 = obj;
        this.A02 = obj3;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        if (this.f3005$t != 0) {
            C24750yX.A0G(th, 0);
            C78343kV.A03.A02("RtcGroupCallLauncherImpl", "Error creating group thread for pending thread: %s", th, (ThreadKey) this.A02);
            return;
        }
        C18960nH.A0N(RunnableC44848L8i.__redex_internal_original_name, "RegisterPushToken %s failed %s with view context override is %b", this.A04, th.getMessage(), Boolean.valueOf(this.A05));
        RunnableC44848L8i runnableC44848L8i = (RunnableC44848L8i) this.A00;
        runnableC44848L8i.A00.CAi(runnableC44848L8i.A07((FbUserSession) this.A02, (EnumC32161Yh) this.A03, (C5HH) runnableC44848L8i.A04.get(), RunnableC44848L8i.__redex_internal_original_name, th));
        String message = th.getMessage() == null ? "" : th.getMessage();
        C5JJ c5jj = (C5JJ) runnableC44848L8i.A01.get();
        C24750yX.A0G(message, 1);
        C46392LzL c46392LzL = C46392LzL.A00;
        C0K4 c0k4 = C5JJ.A02;
        C0K4 c0k42 = c5jj.A01;
        QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) c0k42.getValue();
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerAnnotate(875314571, "error", message);
        }
        QuickPerformanceLogger quickPerformanceLogger2 = (QuickPerformanceLogger) c0k42.getValue();
        if (quickPerformanceLogger2 != null) {
            quickPerformanceLogger2.markerEnd(875314571, ((AbstractC46396LzQ) c46392LzL).A00);
        }
        Iterator it = c5jj.A00.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("onFBNSRegistrationFailure");
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        if (this.f3005$t != 0) {
            ThreadSummary threadSummary = (ThreadSummary) obj;
            if (threadSummary == null) {
                C78343kV.A03.A09("RtcGroupCallLauncherImpl", "A successful group creation operation shouldn't return a null result", C18N.A1Z());
                return;
            }
            C34209GCn c34209GCn = (C34209GCn) this.A03;
            FbUserSession fbUserSession = (FbUserSession) this.A01;
            ThreadKey threadKey = threadSummary.A0i;
            C24750yX.A0C(threadKey);
            c34209GCn.A01((Context) this.A00, fbUserSession, threadKey, threadSummary, null, this.A04, null, this.A05);
            return;
        }
        RunnableC44848L8i runnableC44848L8i = (RunnableC44848L8i) this.A00;
        FbUserSession fbUserSession2 = (FbUserSession) this.A02;
        C5HH c5hh = (C5HH) runnableC44848L8i.A04.get();
        EnumC32161Yh enumC32161Yh = (EnumC32161Yh) this.A03;
        C0CO.A02((OperationResult) obj);
        runnableC44848L8i.A00.CAi(!AbstractC44847L8h.A04(fbUserSession2, r4, (InterfaceC50466OUd) this.A01, enumC32161Yh, c5hh, RunnableC44848L8i.__redex_internal_original_name));
        C5JJ c5jj = (C5JJ) runnableC44848L8i.A01.get();
        C46393LzM c46393LzM = C46393LzM.A00;
        QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) c5jj.A01.getValue();
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerEnd(875314571, ((AbstractC46396LzQ) c46393LzM).A00);
        }
        Iterator it = c5jj.A00.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("onFBNSRegistrationSuccess");
        }
    }
}
