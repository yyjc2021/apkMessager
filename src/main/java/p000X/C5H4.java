package p000X;

import android.accounts.Account;
import android.content.AbstractThreadedSyncAdapter;
import android.content.ContentProviderClient;
import android.content.SyncResult;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;

/* renamed from: X.5H4, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5H4 extends AbstractThreadedSyncAdapter {
    public FbUserSession A00;

    @Override // android.content.AbstractThreadedSyncAdapter
    public void onPerformSync(Account account, Bundle bundle, String str, ContentProviderClient contentProviderClient, SyncResult syncResult) {
        C273418w c273418wA00 = C273318u.A00(83274);
        FbUserSession fbUserSession = this.A00;
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 82290);
        C18N.A1I(C18P.A0W().edit(), C1DM.A1k, true);
        if (((L77) C272118f.A01(65777)).A09(new String[]{"android.permission.READ_CONTACTS", AnonymousClass000.A00(25)})) {
            C272118f.A01(68747);
            if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36323517674836251L)) {
                C1IT c1it = (C1IT) C272118f.A01(67028);
                C1I7 c1i7A0M = C18P.A0M();
                c1i7A0M.A01 = new RunnableC28820DhJ(c273418wA00, c273418wA02, this);
                c1i7A0M.A03("MsgrNativeContactSync");
                c1i7A0M.A02(ServerW3CShippingAddressConstants.DEFAULT);
                c1it.A03(c1i7A0M.A01(), "None");
            }
        }
    }
}
