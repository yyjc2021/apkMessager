package p000X;

import android.app.Application;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.AQo, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21538AQo implements Runnable {
    public static final String __redex_internal_original_name = "MessengerWebrtcUiHandler$clearUserData$1";
    public final /* synthetic */ C8BY A00;

    public RunnableC21538AQo(C8BY c8by) {
        this.A00 = c8by;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4AN c4an;
        C78343kV.A03.A05("MessengerWebrtcUiHandler", "clear user data", new Object[0]);
        C8BY c8by = this.A00;
        C8BY.A0S(c8by, "", null, 1);
        c8by.A1X.reset();
        C40531pn c40531pn = c8by.A1W;
        C40531pn.A01(c40531pn);
        c40531pn.A01 = 0;
        c40531pn.A0C = null;
        C0M4 c0m4 = c8by.A19.A00;
        ((C4N0) c0m4.get()).A04(c8by.A1V);
        C191208zJ c191208zJ = (C191208zJ) C273418w.A0D(c8by.A1B);
        FbUserSession fbUserSession = c8by.A0O;
        C24750yX.A0G(fbUserSession, 0);
        ((C40561pr) C1C7.A02(null, fbUserSession, 68177)).A02(c191208zJ.A01);
        ((C4N0) c0m4.get()).A04(c40531pn);
        C0M4 c0m42 = c8by.A0d;
        Object obj = c0m42.get();
        if ((obj instanceof C4AN) && (c4an = (C4AN) obj) != null) {
            ((C4N0) c0m4.get()).A04(c4an);
        }
        c8by.A0h((C4I1) C273418w.A0D(c8by.A18));
        C4I1 c4i1 = ((C40611px) c0m42.get()).A0M;
        C24750yX.A0C(c4i1);
        c8by.A0h(c4i1);
        Context context = c8by.A0M;
        C24750yX.A0K(context, AnonymousClass000.A00(2));
        ((Application) context).unregisterActivityLifecycleCallbacks(c8by.A0L);
    }
}
