package p000X;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.marketplace.meetingplan.MeetingPlanActivity;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.6WQ */
/* loaded from: classes4.dex */
public final class C6WQ extends AbstractC1518678r {
    public ThreadSummary A00;
    public final C0M4 A01 = new C271918d(163996);
    public final C0M4 A02 = new C271918d(69316);

    @Override // p000X.InterfaceC164787ml
    public int BK5() {
        return 2132025225;
    }

    @Override // p000X.InterfaceC164787ml
    public String BLV() {
        return "MEETING_PLAN";
    }

    @Override // p000X.InterfaceC164787ml
    public void Cgy(FbUserSession fbUserSession, Context context) {
        C58462jc c58462jc = super.A00;
        C58462jc c58462jc2 = super.A01;
        if (c58462jc == null || c58462jc2 == null) {
            return;
        }
        String strA05 = AbstractC42030JuA.A05(this.A00);
        if (TextUtils.isEmpty(strA05)) {
            return;
        }
        String strA0t = c58462jc.A0t(1296072073);
        FLM flmA00 = strA0t != null ? AbstractC33144Fkh.A00(strA0t) : FLM.A02;
        C0M4 c0m4 = this.A01;
        String strA03 = ((C158067bB) c0m4.get()).A03(fbUserSession, c58462jc2);
        if (TextUtils.isEmpty(strA03)) {
            return;
        }
        ((C135256Vv) this.A02.get()).A07(strA03, strA05, "MESSENGER_BANNER", null);
        C58462jc c58462jcA01 = C158067bB.A01(c58462jc2);
        Intent intentA0E = C18N.A0E(context, MeetingPlanActivity.class);
        if (c58462jcA01 != null) {
            intentA0E.putExtra(ECE.A00(287), c58462jcA01.A0m());
            intentA0E.putExtra(ECE.A00(288), c58462jcA01.A0t(-1796793131));
            intentA0E.putExtra(ECE.A00(289), c58462jcA01.A0t(105008833));
            intentA0E.putExtra(ECE.A00(290), c58462jcA01.getTimeValue(-1604915631));
        }
        intentA0E.putExtra(ECE.A00(362), ((C158067bB) c0m4.get()).A04(fbUserSession, c58462jc2));
        intentA0E.putExtra(ECE.A00(361), strA03);
        intentA0E.putExtra(AbstractC22351AkC.A00(119), strA05);
        intentA0E.putExtra("MEETING_PLAN_TYPE", flmA00.type);
        AbstractC10200Or.A09(context, intentA0E);
    }
}
