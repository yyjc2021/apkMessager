package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.reliability.UserFlowLogger;
import java.util.concurrent.TimeUnit;

/* renamed from: X.NFw */
/* loaded from: classes9.dex */
public final class C48669NFw {
    public static final long A02 = TimeUnit.MINUTES.toMillis(10);
    public long A00;
    public final C273418w A01 = AbstractC22354AkF.A0B();

    public final void A00(FbUserSession fbUserSession, Integer num, Integer num2) {
        AbstractC93764aE.A13(fbUserSession, num, num2);
        AbstractC93744aC.A0O(this.A01).flowAnnotate(this.A00, "regular", num2.intValue() != 0 ? "manual" : "sms_retriever");
        A01(num);
    }

    public final void A01(Integer num) {
        String str;
        C24750yX.A0G(num, 1);
        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(this.A01);
        long j = this.A00;
        switch (num.intValue()) {
            case 0:
                str = "login_password_error";
                break;
            case 1:
                str = "server_cpl_info";
                break;
            case 2:
                str = "cpl_eligible";
                break;
            case 3:
                str = "display_oauth_dialog";
                break;
            case 4:
                str = "display_non_gmail_oauth_dialog";
                break;
            case 5:
                str = "transition_to_code_entry";
                break;
            case 6:
                str = "viewed_code_entry";
                break;
            case 7:
                str = "back_button_pressed";
                break;
            case 8:
                str = "close_icon_clicked";
                break;
            case 9:
                str = "code_confirm_failure";
                break;
            case 10:
                str = "code_confirm_success";
                break;
            default:
                str = "code_submitted";
                break;
        }
        userFlowLoggerA0O.flowMarkPoint(j, str);
    }
}
