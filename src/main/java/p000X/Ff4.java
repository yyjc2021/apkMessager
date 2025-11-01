package p000X;

import android.app.Activity;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* loaded from: classes7.dex */
public final class Ff4 {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    public final void A00(Activity activity, View view, Integer num, boolean z) {
        AbstractC93754aD.A1L(view, num);
        C273418w.A0G(this.A04);
        if (C18N.A1X(C1CO.A0A(this.A00), 36319441751063872L)) {
            AnonymousClass001.A09().postDelayed(new RunnableC36108HEy(activity, view, this, num, z), (long) ((MobileConfigUnsafeContext) C273418w.A09(this.A04)).AkJ(37163866681115236L));
        }
    }
}
