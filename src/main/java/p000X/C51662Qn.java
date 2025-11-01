package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.nativepagereply.analytics.BusinessInboxMessagingUserFlowLogger;
import com.facebook.quicklog.reliability.UserFlowLogger;

/* renamed from: X.2Qn */
/* loaded from: classes2.dex */
public final class C51662Qn {
    public final C0M4 A00 = new C271818c(16545);
    public final C0M4 A02 = new C271818c(16790);
    public final C0M4 A01 = new C271818c(16791);
    public final C0M4 A03 = new C271818c(65663);
    public final C0M4 A04 = new C271918d(69162);

    public void A00(FbUserSession fbUserSession, String str) {
        C29131Ht c29131Ht = (C29131Ht) this.A00.get();
        if (c29131Ht.A00 != 0) {
            ((UserFlowLogger) c29131Ht.A03.get()).flowEndFail(c29131Ht.A00, "thread_list_load_failure", str);
            C29131Ht.A01(c29131Ht, "inbox_load_failure");
            c29131Ht.A00 = 0L;
        }
        this.A04.get();
        C3MG.A01(fbUserSession, C19F.A03(C30721Ph.A02, C18N.A0Q(this.A03)), "thread_list_load_failure", str);
    }

    public void A01(FbUserSession fbUserSession, String str) {
        ((C29131Ht) this.A00.get()).A02(str);
        BusinessInboxMessagingUserFlowLogger businessInboxMessagingUserFlowLogger = (BusinessInboxMessagingUserFlowLogger) this.A02.get();
        if (((Boolean) AbstractC272018e.A05(98344)).booleanValue() && !businessInboxMessagingUserFlowLogger.A02 && !businessInboxMessagingUserFlowLogger.A03 && businessInboxMessagingUserFlowLogger.A00 == 0) {
            BusinessInboxMessagingUserFlowLogger.A00(fbUserSession, businessInboxMessagingUserFlowLogger, "inbox_load", 531052693);
            businessInboxMessagingUserFlowLogger.A02 = true;
        }
        C51672Qp c51672Qp = (C51672Qp) this.A01.get();
        C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC187008qz.A00(), C1OD.A02, "messenger_business_app_redirect_messenger_inbox_loaded");
        if (c51672Qp.A00 != null && C51672Qp.A00(c51672Qp) && c62112rgA00.isSampled()) {
            c62112rgA00.A7f("entry_point", c51672Qp.A01);
            c62112rgA00.A7f("page_id", c51672Qp.A00);
            c62112rgA00.A6Z("extra_data", null);
            c62112rgA00.Beo();
        }
        c51672Qp.A00 = null;
        c51672Qp.A01 = null;
    }
}
