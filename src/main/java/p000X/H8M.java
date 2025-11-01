package p000X;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.marketplace.meetingplan.MeetingPlanActivity;
import com.facebook.messaging.marketplace.meetingplan.deeplink.MeetingPlanIntentHandler;
import com.facebook.messaging.marketplace.meetingplan.deeplink.RemoveMeetingPlanActivity;

/* loaded from: classes7.dex */
public final class H8M implements C4LW {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ MeetingPlanIntentHandler A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public H8M(Context context, FbUserSession fbUserSession, MeetingPlanIntentHandler meetingPlanIntentHandler, String str, String str2) {
        this.A02 = meetingPlanIntentHandler;
        this.A03 = str;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A04 = str2;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        String str;
        Context context;
        Intent intentA0E;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        if (abstractC1519679d != null) {
            C58462jc c58462jc = (C58462jc) abstractC1519679d.A03;
            String str2 = this.A03;
            switch (str2.hashCode()) {
                case -1352294148:
                    str = "create";
                    break;
                case -1335458389:
                    if (str2.equals("delete")) {
                        context = this.A00;
                        String str3 = (String) C0CW.A01.A00(c58462jc).A00(new H75(5)).A00(new H75(6)).A00(new H75(7)).A00;
                        if (TextUtils.isEmpty(str3)) {
                            return;
                        }
                        intentA0E = C18N.A0E(context, RemoveMeetingPlanActivity.class);
                        intentA0E.putExtra("CURRENT_MEETING_PLAN_ID", str3);
                        AbstractC10200Or.A09(context, intentA0E);
                    }
                    return;
                case -838846263:
                    str = "update";
                    break;
                default:
                    return;
            }
            if (str2.equals(str)) {
                MeetingPlanIntentHandler meetingPlanIntentHandler = this.A02;
                FbUserSession fbUserSession = this.A01;
                context = this.A00;
                String str4 = this.A04;
                C58462jc c58462jcA01 = C158067bB.A01(c58462jc);
                C0M4 c0m4 = meetingPlanIntentHandler.A01;
                String strA03 = ((C158067bB) c0m4.get()).A03(fbUserSession, c58462jc);
                if (TextUtils.isEmpty(strA03)) {
                    return;
                }
                intentA0E = C18N.A0E(context, MeetingPlanActivity.class);
                intentA0E.putExtra("OTHER_PERSON_ID", strA03);
                intentA0E.putExtra("OTHER_PERSON_NAME", ((C158067bB) c0m4.get()).A04(fbUserSession, c58462jc));
                intentA0E.putExtra("THREAD_ID", str4);
                if (c58462jcA01 != null) {
                    String strA0m = c58462jcA01.A0m();
                    if (!TextUtils.isEmpty(strA0m)) {
                        intentA0E.putExtra("CURRENT_MEETING_PLAN_ID", strA0m);
                        intentA0E.putExtra("CURRENT_MEETING_PLAN_LOCATION", c58462jcA01.A0t(-1796793131));
                        intentA0E.putExtra("CURRENT_MEETING_PLAN_NOTES", c58462jcA01.A0t(105008833));
                        intentA0E.putExtra("CURRENT_MEETING_PLAN_TIME_IN_SECONDS", c58462jcA01.getTimeValue(-1604915631));
                    }
                }
                AbstractC10200Or.A09(context, intentA0E);
            }
        }
    }
}
