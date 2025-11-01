package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* renamed from: X.CvB */
/* loaded from: classes6.dex */
public final class C27442CvB {
    public final C273418w A00 = AbstractC22354AkF.A0E();

    public final boolean A00(FbUserSession fbUserSession) {
        if (!AbstractC22357AkI.A0V(this.A00).A0L(fbUserSession)) {
            return false;
        }
        try {
            Context contextA00 = FbInjector.A00();
            C26737Cik c26737Cik = (C26737Cik) AbstractC272018e.A05(82169);
            C24750yX.A0F(contextA00);
            C24750yX.A0G(contextA00, 0);
            return c26737Cik.A00.A04(contextA00) == 0;
        } catch (Exception e) {
            C18960nH.A0Q("EbGDriveGatingUtil", e, "Failed to check Google Play Services availability");
            return false;
        }
    }
}
