package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;

/* renamed from: X.3MG */
/* loaded from: classes2.dex */
public final class C3MG {
    public static final String A00(EnumC28201Db enumC28201Db) {
        switch (enumC28201Db.ordinal()) {
            case 0:
                return "all";
            case 1:
            case 2:
            case 3:
            default:
                return null;
            case 4:
                return "reengagement";
            case 5:
                return "from_ads";
            case 6:
                return "priority";
            case 7:
                return "high_intent";
            case 8:
                return "unread";
            case 9:
                return "outbound";
            case 10:
                return "unanswered";
        }
    }

    public static final void A01(FbUserSession fbUserSession, String str, String str2, String str3) {
        C24750yX.A0G(fbUserSession, 0);
        AbstractC272018e.A05(68092);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "messenger_business_filter_tabs_account_switch_failure");
        String str4 = !C18N.A1X(C1CO.A08(), 36316327900425246L) ? null : C18N.A1X(C1CO.A08(), 36316327899835417L) ? "test" : "control";
        String str5 = ((FbUserSessionImpl) fbUserSession).A00;
        if (!C18P.A1O()) {
            str5 = null;
        }
        if (str4 == null || !c62112rgA0A.isSampled()) {
            return;
        }
        c62112rgA0A.A7f("entry_point", String.valueOf(str));
        c62112rgA0A.A7f("page_id", str5);
        c62112rgA0A.A7f("experiment_group", str4);
        c62112rgA0A.A7f("exception_type", str2);
        c62112rgA0A.A7f("exception_message", str3);
        c62112rgA0A.Beo();
    }

    public final void A02(FbUserSession fbUserSession, EnumC28201Db enumC28201Db, String str) {
        C62112rg c62112rgA0A = C18O.A0A(C18P.A0J(fbUserSession), "messenger_business_inbox_filter_row_click");
        String strA00 = A00(enumC28201Db);
        if (strA00 == null || !c62112rgA0A.isSampled()) {
            return;
        }
        C62112rg.A06(c62112rgA0A, "business_inbox_filter");
        C66522zg c66522zg = new C66522zg();
        c66522zg.A07("filter_type", strA00);
        C62112rg.A04(c66522zg, c62112rgA0A, str);
    }

    public final void A03(FbUserSession fbUserSession, EnumC28201Db enumC28201Db, String str, String str2, long j) {
        C24750yX.A0I(fbUserSession, str);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "messenger_business_inbox_filter_thread_impression");
        String strA00 = A00(enumC28201Db);
        if (strA00 == null || !c62112rgA0A.isSampled()) {
            return;
        }
        C62112rg.A06(c62112rgA0A, "business_inbox_filter");
        C66552zj c66552zj = new C66552zj();
        c66552zj.A07("filter_type", strA00);
        c66552zj.A07("thread_id", str2);
        c66552zj.A06("thread_position", Long.valueOf(j));
        C62112rg.A04(c66552zj, c62112rgA0A, str);
    }
}
