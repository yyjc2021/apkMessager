package p000X;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.user.model.User;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.5H2, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5H2 {
    public AccountManager A00;
    public Context A01;
    public C4BJ A02;
    public C1DI A03;
    public C02P A04;
    public C273418w A05;
    public InterfaceC12750aj A06;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r10v0 X.5H2) */
    public static final synchronized void A00(C5H2 c5h2) {
        String str;
        synchronized (c5h2) {
            Account account = new Account("Messenger", "com.facebook.messenger");
            C47684MmU c47684MmU = (C47684MmU) C1Y5.A00(C18M.A00(372), "All", new Object[]{c5h2.A01});
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            try {
                MS4 ms4 = c47684MmU.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = ms4.A02;
                c1ye.A05("auth.login.accountmanager.AccountManagerUtilSpec", "getUserDataBundleForLoggedInUser");
                c1ye.A00();
                atomicIntegerA15.getAndIncrement();
                C1YE c1ye2 = ms4.A02;
                c1ye2.A05("auth.login.accountmanager.AccountManagerUtilSpec", "getVisibilityMap");
                c1ye2.A00();
            } catch (SecurityException unused) {
            }
            if (c5h2.A00.addAccountExplicitly(account, null, null, C05A.A0E())) {
                C1DI c1di = c5h2.A03;
                C28051Cd c28051Cd = C1DI.A04;
                ViewerContext viewerContext = (ViewerContext) c5h2.A06.get();
                if (viewerContext != null) {
                    Context context = c5h2.A01;
                    if (!AnonymousClass001.A1U(C273318u.A05(context, 98344)) && !viewerContext.mIsPageContext && !viewerContext.mIsRoomGuestContext) {
                        User userAwz = c5h2.A02.Awz();
                        if ((userAwz == null || (str = userAwz.A0a.displayName) == null) && (str = viewerContext.mUsername) == null) {
                            str = viewerContext.mUserId;
                        }
                        C48660NEz c48660NEz = new C48660NEz();
                        c48660NEz.A00 = true;
                        C48660NEz.A00(c48660NEz, "userId", viewerContext.mUserId);
                        C48660NEz.A00(c48660NEz, "accessToken", viewerContext.mAuthToken);
                        if (str == null) {
                            str = "";
                        }
                        C48660NEz.A00(c48660NEz, "name", str);
                        C48660NEz.A00(c48660NEz, "userName", viewerContext.mUsername);
                        c48660NEz.A01(account, context);
                        c1di.A00();
                    }
                }
            } else {
                Account[] accountsByType = c5h2.A00.getAccountsByType("com.facebook.messenger");
                C24750yX.A0C(accountsByType);
                for (Account account2 : accountsByType) {
                    account2.toString();
                }
                C18960nH.A0E("messenger_account", "Unable to create account.");
            }
        }
    }

    public final Account A01() {
        Account[] accountsByType = this.A00.getAccountsByType("com.facebook.messenger");
        C24750yX.A0C(accountsByType);
        for (Account account : accountsByType) {
            if ("Messenger".equals(account.name)) {
                return account;
            }
        }
        return null;
    }

    public final synchronized void A02() {
        AccountManager accountManager = this.A00;
        for (Account account : accountManager.getAccountsByType("com.facebook.messenger")) {
            accountManager.removeAccount(account, null, null);
        }
    }

    public final synchronized void A03(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (this.A04 != C02P.A0Q) {
            throw AnonymousClass001.A0T("This is designed to be run by Messenger only. Please make sure your app does not require MessengerPhonebookIntegrationModule");
        }
        ViewerContext viewerContext = (ViewerContext) this.A06.get();
        if (viewerContext != null) {
            Account accountA01 = A01();
            if (accountA01 != null) {
                FirstPartySsoSessionInfo firstPartySsoSessionInfoA00 = C56X.A00(accountA01, this.A01, null);
                if (!C24750yX.areEqual(viewerContext.mUserId, firstPartySsoSessionInfoA00 != null ? firstPartySsoSessionInfoA00.A08 : null)) {
                    try {
                        AccountManager accountManager = this.A00;
                        for (Account account : accountManager.getAccountsByType("com.facebook.messenger")) {
                            accountManager.removeAccount(account, new NQM(account, fbUserSession, this), null);
                        }
                    } catch (Throwable th) {
                    }
                }
            } else {
                ((AnonymousClass469) C273418w.A0D(this.A05)).execute(new RunnableC50067OBf(fbUserSession, this));
            }
        }
    }
}
