package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;

/* loaded from: classes7.dex */
public final class GA7 {
    public final C273418w A00;
    public final Context A01;
    public final FbUserSession A02;

    public GA7(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 2);
        this.A02 = fbUserSession;
        this.A01 = context;
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 65700);
    }

    public final void A00(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        C1I7 c1i7A0M = C18P.A0M();
        C1IT c1it = (C1IT) C272118f.A01(67028);
        c1i7A0M.A01 = new HCM(threadKey, this);
        c1i7A0M.A02(ServerW3CShippingAddressConstants.DEFAULT);
        c1i7A0M.A03("UpdateThreadSessionId");
        c1it.A03(c1i7A0M.A01(), C18M.A00(770));
    }
}
