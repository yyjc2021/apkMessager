package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.contacts.server.UpdateContactIsMessengerUserParams;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.google.common.base.Platform;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Fq */
/* loaded from: classes4.dex */
public final class C110435Fq {
    public final CallerContext A00 = CallerContext.A0B("ContactUpdateHelper");
    public final C0M4 A02 = new C271918d(65947);
    public final C02P A01 = (C02P) C272118f.A01(131141);

    @NeverInline
    public C110435Fq() {
    }

    public void A00(FbUserSession fbUserSession, boolean z, String str) {
        if (this.A01 != C02P.A0Q || Platform.stringIsNullOrEmpty(str)) {
            return;
        }
        UpdateContactIsMessengerUserParams updateContactIsMessengerUserParams = new UpdateContactIsMessengerUserParams();
        updateContactIsMessengerUserParams.A00 = str;
        updateContactIsMessengerUserParams.A01 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("updateIsMessengerUserParams", updateContactIsMessengerUserParams);
        C1ER c1erA00 = C1EO.A00(bundleA0G, fbUserSession, this.A00, (BlueServiceOperationFactory) this.A02.get(), C18M.A00(603), 1997041941);
        c1erA00.A0A = true;
        C1ER.A00(c1erA00, true);
    }
}
