package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;

/* renamed from: X.GdU */
/* loaded from: classes7.dex */
public final class C34676GdU implements CallerContextable {
    public static final String __redex_internal_original_name = "ContactsOmnistoreIndexChangedTracker";
    public final C0M4 A01 = ECK.A0P();
    public final C0M4 A00 = C271918d.A00(16926);
    public final C0M4 A02 = C271818c.A00(16959);

    public static final C34676GdU A00() {
        return new C34676GdU();
    }

    public void A01(FbUserSession fbUserSession) {
        C1EZ c1ezA00 = C1ER.A00(C1EO.A00(C18N.A0G(), fbUserSession, CallerContext.A06(C34676GdU.class), (BlueServiceOperationFactory) this.A01.get(), C18M.A00(559), 2020185431), true);
        C1E6.A0C(this.A02, new C30635EYu(this, fbUserSession, 0), c1ezA00);
    }
}
