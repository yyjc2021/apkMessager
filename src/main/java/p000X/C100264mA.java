package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.4mA */
/* loaded from: classes4.dex */
public final class C100264mA {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final String A04;

    public C100264mA(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A02 = C273518x.A00(65663);
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
        this.A04 = ((FbUserSessionImpl) fbUserSession).A00;
        this.A03 = C273518x.A00(16421);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final C28061Ce A00(C100264mA c100264mA, String str) {
        String str2;
        C28081Cg c28081Cg;
        C28061Ce c28061Ce;
        switch (str.hashCode()) {
            case -779711728:
                if (str.equals("FB_LOG_OUT")) {
                    str2 = c100264mA.A04;
                    c28081Cg = C28061Ce.A01;
                    c28061Ce = AbstractC100274mB.A0A;
                    break;
                }
                throw AnonymousClass001.A0L(AbstractC10760Rg.A0a("Unknown entry point '", str, '\''));
            case 1418021614:
                if (str.equals("FB_IG_FEED_CROSS_POSTING_AFTER_POST_CHAINING_UPSELL")) {
                    str2 = c100264mA.A04;
                    c28081Cg = C28061Ce.A01;
                    c28061Ce = AbstractC100274mB.A07;
                    break;
                }
                throw AnonymousClass001.A0L(AbstractC10760Rg.A0a("Unknown entry point '", str, '\''));
            case 2044240150:
                if (str.equals("FB_PROFILE_PHOTO_CHANGE")) {
                    return AbstractC100284mC.A02.A06("ac_upsell_migrated_to_server_impression_check/").A06(AbstractC10760Rg.A0M(str, '/')).A06(c100264mA.A04);
                }
                throw AnonymousClass001.A0L(AbstractC10760Rg.A0a("Unknown entry point '", str, '\''));
            case 2092367428:
                if (str.equals("FB_IG_STORY_CROSS_POSTING_AFTER_SHARE_CHAINING_UPSELL")) {
                    str2 = c100264mA.A04;
                    c28081Cg = C28061Ce.A01;
                    c28061Ce = AbstractC100274mB.A08;
                    break;
                }
                throw AnonymousClass001.A0L(AbstractC10760Rg.A0a("Unknown entry point '", str, '\''));
            default:
                throw AnonymousClass001.A0L(AbstractC10760Rg.A0a("Unknown entry point '", str, '\''));
        }
        return c28081Cg.A03(c28061Ce, str2);
    }

    public void A01(String str) {
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("upsell_name", str);
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C7HC.class, "FXGrowthLogImpressionForACUpsell", null, null, "fbandroid", -586376498, 0, 2032537597L, 2032537597L, false, true));
        C273418w.A0J(this.A03, new C190358xp(1), ((C1OB) AbstractC29061Hl.A06(this.A01, 16586)).A06(c99824lLA02));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A02(String str) {
        C28081Cg c28081Cg;
        C28061Ce c28061Ce;
        C28061Ce c28061CeA06;
        String str2;
        C24750yX.A0G(str, 0);
        String str3 = this.A04;
        if (str3.length() != 0) {
            int iHashCode = str.hashCode();
            switch (iHashCode) {
                case -779711728:
                    if (str.equals("FB_LOG_OUT")) {
                        c28081Cg = C28061Ce.A01;
                        c28061Ce = AbstractC100274mB.A09;
                        c28061CeA06 = c28081Cg.A03(c28061Ce, str3);
                        switch (iHashCode) {
                            case -779711728:
                                str2 = "FB_LOG_OUT";
                                break;
                            case 1418021614:
                                str2 = "FB_IG_FEED_CROSS_POSTING_AFTER_POST_CHAINING_UPSELL";
                                break;
                            case 2044240150:
                                str2 = "FB_PROFILE_PHOTO_CHANGE";
                                break;
                            case 2092367428:
                                str2 = "FB_IG_STORY_CROSS_POSTING_AFTER_SHARE_CHAINING_UPSELL";
                                break;
                            default:
                                throw AnonymousClass001.A0L(AbstractC10760Rg.A0a("Unknown entry point '", str, '\''));
                        }
                        if (str.equals(str2)) {
                            return ((FbSharedPreferences) this.A02.A00.get()).Ac7(c28061CeA06, false);
                        }
                        throw AnonymousClass001.A0L(AbstractC10760Rg.A0a("Unknown entry point '", str, '\''));
                    }
                    break;
                case 1418021614:
                    if (str.equals("FB_IG_FEED_CROSS_POSTING_AFTER_POST_CHAINING_UPSELL")) {
                        c28081Cg = C28061Ce.A01;
                        c28061Ce = AbstractC100274mB.A05;
                        c28061CeA06 = c28081Cg.A03(c28061Ce, str3);
                        switch (iHashCode) {
                            case -779711728:
                                break;
                            case 1418021614:
                                break;
                            case 2044240150:
                                break;
                            case 2092367428:
                                break;
                        }
                        if (str.equals(str2)) {
                        }
                        throw AnonymousClass001.A0L(AbstractC10760Rg.A0a("Unknown entry point '", str, '\''));
                    }
                    break;
                case 2044240150:
                    if (str.equals("FB_PROFILE_PHOTO_CHANGE")) {
                        c28061CeA06 = AbstractC100284mC.A02.A06("ac_upsell_shown/").A06(AbstractC10760Rg.A0M(str, '/')).A06(str3);
                        switch (iHashCode) {
                            case -779711728:
                                break;
                            case 1418021614:
                                break;
                            case 2044240150:
                                break;
                            case 2092367428:
                                break;
                        }
                        if (str.equals(str2)) {
                        }
                        throw AnonymousClass001.A0L(AbstractC10760Rg.A0a("Unknown entry point '", str, '\''));
                    }
                    break;
                case 2092367428:
                    if (str.equals("FB_IG_STORY_CROSS_POSTING_AFTER_SHARE_CHAINING_UPSELL")) {
                        c28081Cg = C28061Ce.A01;
                        c28061Ce = AbstractC100274mB.A06;
                        c28061CeA06 = c28081Cg.A03(c28061Ce, str3);
                        switch (iHashCode) {
                            case -779711728:
                                break;
                            case 1418021614:
                                break;
                            case 2044240150:
                                break;
                            case 2092367428:
                                break;
                        }
                        if (str.equals(str2)) {
                        }
                        throw AnonymousClass001.A0L(AbstractC10760Rg.A0a("Unknown entry point '", str, '\''));
                    }
                    break;
            }
        }
        return false;
    }
}
