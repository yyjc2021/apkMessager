package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threads.ThreadSummary;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class T9y {
    public final TLO A00;

    public T9y(Context context, C0X0 c0x0, FbUserSession fbUserSession, CallerContext callerContext, InterfaceC875145m interfaceC875145m, ThreadSummary threadSummary, String str) {
        if (!str.equals("ActionItems")) {
            throw C18P.A0h(str);
        }
        TLO tlo = new TLO();
        tlo.A05 = C1Y9.A02;
        tlo.A00 = -1;
        tlo.A0A = C1YE.A01;
        tlo.A01 = context;
        tlo.A06 = interfaceC875145m;
        tlo.A02 = c0x0;
        tlo.A09 = threadSummary;
        tlo.A04 = callerContext;
        tlo.A03 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = tlo;
    }
}
