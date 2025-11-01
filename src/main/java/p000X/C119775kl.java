package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.concurrent.Executor;

/* renamed from: X.5kl */
/* loaded from: classes4.dex */
public final class C119775kl {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public volatile boolean A04;

    public C119775kl(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = C273518x.A00(65663);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 131496);
        this.A02 = C273518x.A00(16436);
    }

    public static final void A00(C119775kl c119775kl, boolean z) {
        C0M4 c0m4 = c119775kl.A01.A00;
        C48c c48cA0U = C18P.A0U(c0m4);
        C0M4 c0m42 = c119775kl.A03.A00;
        C18N.A1I(c48cA0U, ((C29071Hm) c0m42.get()).A00("business_chat_disclosure/has_user_seen_disclosure"), z);
        if (C18N.A0R(c0m4).BRj(((C29071Hm) c0m42.get()).A00("business_chat_disclosure/has_user_continued"))) {
            C48c c48cA0U2 = C18P.A0U(c0m4);
            c48cA0U2.Co4(((C29071Hm) c0m42.get()).A00("business_chat_disclosure/has_user_continued"));
            c48cA0U2.commit();
        }
    }

    public final void A01() {
        FbUserSession fbUserSession = this.A00;
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322624321899691L) || !(this.A04 || ((FbSharedPreferences) this.A01.A00.get()).Ac7(((C29071Hm) this.A03.A00.get()).A00("business_chat_disclosure/has_user_seen_disclosure"), false))) {
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06("user_id", ((FbUserSessionImpl) fbUserSession).A02);
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C124705tz.class, null, "BusinessChatDisclosureStatus", null, "fbandroid", null, 2046214810, 0, 1151534009L, 1151534009L, false, true));
            C1OB c1obA02 = C1O9.A02(fbUserSession);
            C0M4 c0m4 = this.A02.A00;
            C1E6.A0E(new C22478AmI(this, 1), c1obA02.A07(c84793wtA0F, (Executor) c0m4.get()), (Executor) c0m4.get());
        }
    }

    public final boolean A02() {
        return this.A04 && !((FbSharedPreferences) this.A01.A00.get()).Ac7(((C29071Hm) this.A03.A00.get()).A00("business_chat_disclosure/has_user_seen_disclosure"), false);
    }
}
