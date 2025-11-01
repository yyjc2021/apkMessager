package p000X;

import android.accounts.Account;
import android.content.Context;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.inject.FbInjector;
import com.facebook.user.model.User;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.1DH */
/* loaded from: classes2.dex */
public final class C1DH {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final Context A04;

    public C1DH() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A04 = contextA00;
        this.A02 = C273518x.A00(131141);
        this.A03 = C273518x.A00(131484);
        this.A01 = C273318u.A00(131483);
        this.A00 = C273318u.A00(82117);
    }

    private final String A00() {
        C0M4 c0m4 = this.A02.A00;
        if (c0m4.get() == C02P.A0D) {
            return "com.facebook.auth.login";
        }
        if (c0m4.get() == C02P.A0Q) {
            return AnonymousClass000.A00(14);
        }
        throw AnonymousClass001.A0T("Unsupported product");
    }

    public static final void A01(AnonymousClass497 anonymousClass497, C1DH c1dh) {
        String str;
        String str2;
        if (anonymousClass497.BYw()) {
            ViewerContext viewerContextAx1 = anonymousClass497.Ax1();
            User userAwz = anonymousClass497.Awz();
            if (C24750yX.areEqual(viewerContextAx1, ViewerContext.A01) || userAwz == null) {
                C18960nH.A0E("LoggedInUserSessionManager", "Could not set SSO data, due to no user object or viewer context");
                return;
            }
            String strBLl = anonymousClass497.BLl();
            if ((strBLl == null || strBLl.equals(userAwz.A17)) && !userAwz.A0D() && anonymousClass497.B4H() == null && !"call_guest".equals(userAwz.A1Z)) {
                Context context = c1dh.A04;
                Account accountA00 = AbstractC156027To.A00(context, c1dh.A00());
                C16390h0 c16390h0A0N = C18P.A0N(context);
                if (accountA00 == null) {
                    if (!c16390h0A0N.A6g) {
                        return;
                    }
                    C0M4 c0m4 = c1dh.A02.A00;
                    if (c0m4.get() == C02P.A0D) {
                        str2 = "Facebook";
                    } else {
                        if (c0m4.get() != C02P.A0Q) {
                            throw AnonymousClass001.A0T("Unsupported product");
                        }
                        str2 = "Messenger";
                    }
                    accountA00 = new Account(str2, c1dh.A00());
                }
                C48660NEz c48660NEz = new C48660NEz();
                try {
                    str = viewerContextAx1.mUsername;
                } catch (Exception unused) {
                    str = null;
                }
                c48660NEz.A00 = true;
                C48660NEz.A00(c48660NEz, "userId", viewerContextAx1.mUserId);
                C48660NEz.A00(c48660NEz, "accessToken", viewerContextAx1.mAuthToken);
                C48660NEz.A00(c48660NEz, "userName", str);
                C0M4 c0m42 = c1dh.A03.A00;
                c0m42.get();
                C28051Cd c28051Cd = C1DI.A04;
                String str3 = userAwz.A0a.displayName;
                if (str3 != null) {
                    C48660NEz.A00(c48660NEz, "name", str3);
                }
                C0M4 c0m43 = c1dh.A02.A00;
                Object obj = c0m43.get();
                C02P c02p = C02P.A0Q;
                if (obj == c02p && (!((C4MQ) C273418w.A0D(((C47651Mlw) C273418w.A0D(c1dh.A01)).A00)).Ac4(2324152768331863376L))) {
                    String strA06 = userAwz.A06();
                    if (strA06 != null) {
                        C48660NEz.A00(c48660NEz, AbstractC76793hO.A00(625), strA06);
                    }
                    String strValueOf = String.valueOf(userAwz.A2E);
                    if (strValueOf != null) {
                        C48660NEz.A00(c48660NEz, AbstractC10760Rg.A0Z("customKey", "is_partial_account"), strValueOf);
                    }
                }
                if (c0m43.get() == c02p && (!((C4MQ) C273418w.A0D(((C47651Mlw) C273418w.A0D(c1dh.A01)).A00)).Ac4(2324152768331797839L))) {
                    Iterator itA10 = AnonymousClass001.A10(((C118755iZ) C273418w.A0D(c1dh.A00)).A00());
                    while (itA10.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                        String strA0j = AnonymousClass001.A0j(entryA13);
                        String strA0i = AnonymousClass001.A0i(entryA13);
                        if (strA0i != null) {
                            C48660NEz.A00(c48660NEz, AbstractC10760Rg.A0Z("customKey", strA0j), strA0i);
                        }
                    }
                }
                c48660NEz.A01(accountA00, context);
                ((C1DI) c0m42.get()).A00();
            }
        }
    }

    public static final boolean A02(C1DH c1dh) {
        C0M4 c0m4 = c1dh.A02.A00;
        return c0m4.get() == C02P.A0D || c0m4.get() == C02P.A0Q;
    }
}
