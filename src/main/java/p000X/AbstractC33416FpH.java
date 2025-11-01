package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.reportingenforcement.plugins.frx.threadsettingsrow.ThreadSettingsFeedbackAndReportingRow;
import redex.C$StoreFenceHelper;

/* renamed from: X.FpH, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33416FpH {
    public static ThreadSettingsFeedbackAndReportingRow A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C18P.A1I(context, fbUserSession);
        ThreadSettingsFeedbackAndReportingRow threadSettingsFeedbackAndReportingRow = new ThreadSettingsFeedbackAndReportingRow();
        threadSettingsFeedbackAndReportingRow.A00 = context;
        threadSettingsFeedbackAndReportingRow.A01 = fbUserSession;
        threadSettingsFeedbackAndReportingRow.A02 = threadSummary;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return threadSettingsFeedbackAndReportingRow;
    }
}
