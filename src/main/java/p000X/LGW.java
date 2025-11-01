package p000X;

import android.accounts.AbstractAccountAuthenticator;
import android.accounts.Account;
import android.accounts.AccountAuthenticatorResponse;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.LruCache;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LGW extends AbstractAccountAuthenticator {
    public Context A00;
    public C1Ae A01;
    public C5H2 A02;
    public ExecutorService A03;
    public InterfaceC12750aj A04;

    @Override // android.accounts.AbstractAccountAuthenticator
    public Bundle addAccount(AccountAuthenticatorResponse accountAuthenticatorResponse, String str, String str2, String[] strArr, Bundle bundle) {
        C24750yX.A0G(accountAuthenticatorResponse, 0);
        Bundle bundleA0G = C18N.A0G();
        C5H2 c5h2 = this.A02;
        if (c5h2.A01() != null) {
            this.A03.execute(new O8O(this));
            bundleA0G.putString("errorCode", ConstantsKt.CAMERA_ID_BACK);
            bundleA0G.putString("errorMessage", this.A00.getResources().getString(2132026094));
            return bundleA0G;
        }
        if (this.A04.get() != null) {
            c5h2.A03(AbstractC165637oT.A0G(this.A00.getApplicationContext()));
            bundleA0G.putString("authAccount", "Messenger");
            bundleA0G.putString("accountType", AnonymousClass000.A00(14));
            accountAuthenticatorResponse.onResult(bundleA0G);
            return bundleA0G;
        }
        Intent intentA0C = AbstractC93734aB.A0C();
        String strA00 = AbstractC93724aA.A00(80);
        LruCache lruCache = C0C4.A00;
        AbstractC44814L6t.A11(intentA0C, strA00);
        intentA0C.putExtra("accountAuthenticatorResponse", accountAuthenticatorResponse);
        bundleA0G.putParcelable("intent", new OpaqueParcelable(intentA0C));
        return bundleA0G;
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public Bundle confirmCredentials(AccountAuthenticatorResponse accountAuthenticatorResponse, Account account, Bundle bundle) {
        return null;
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public Bundle editProperties(AccountAuthenticatorResponse accountAuthenticatorResponse, String str) {
        return null;
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public Bundle getAuthToken(AccountAuthenticatorResponse accountAuthenticatorResponse, Account account, String str, Bundle bundle) {
        String str2;
        C24750yX.A0G(accountAuthenticatorResponse, 0);
        if (account == null) {
            str2 = "getAuthToken() was called with a null account";
        } else if (str == null || str.length() == 0) {
            str2 = "getAuthToken() was called with a null authTokenType";
        } else {
            if (bundle != null) {
                C47684MmU c47684MmU = (C47684MmU) C1Y5.A00(C18M.A00(372), "All", new Object[]{this.A00});
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                MS4 ms4 = c47684MmU.A00;
                C18N.A19();
                C1YE c1ye = ms4.A02;
                c1ye.A05(AbstractC93724aA.A00(976), "getAuthToken");
                c1ye.A00();
                return null;
            }
            str2 = "getAuthToken() was called with null options";
        }
        C18960nH.A0E("MessengerAccountAuthenticator", str2);
        return null;
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public String getAuthTokenLabel(String str) {
        return null;
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public Bundle hasFeatures(AccountAuthenticatorResponse accountAuthenticatorResponse, Account account, String[] strArr) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBoolean("booleanResult", false);
        return bundleA0G;
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public Bundle updateCredentials(AccountAuthenticatorResponse accountAuthenticatorResponse, Account account, String str, Bundle bundle) {
        return null;
    }
}
