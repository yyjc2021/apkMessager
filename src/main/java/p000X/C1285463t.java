package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.63t */
/* loaded from: classes4.dex */
public final class C1285463t {
    public final C1Ae A00;
    public final InterfaceC12750aj A01;

    @NeverInline
    public C1285463t(C1Ae c1Ae) {
        this.A00 = c1Ae;
        this.A01 = new C187298rX((Context) AbstractC93744aC.A0f(c1Ae, 66026), 12);
    }

    public final String A00(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        if (C2P5.A09(threadSummary)) {
            String str = threadSummary.A1s;
            if (str == null) {
                throw AnonymousClass001.A0P("Thread name cannot be null at this point");
            }
            return str;
        }
        C5TN c5tnA04 = ((C5TM) AbstractC93754aD.A0m(this.A00, fbUserSession, 65584)).A04(threadSummary);
        if (c5tnA04 != null) {
            return ((C125475vR) this.A01.get()).A01(c5tnA04.A02);
        }
        throw AnonymousClass001.A0P("ThreadNameViewData should not be null when ThreadSummary is not null.");
    }
}
