package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messenger.neue.availability.MessengerAvailabilityPreferenceActivity;
import com.facebook.quicklog.reliability.UserFlowLoggerImpl;

/* renamed from: X.D8s */
/* loaded from: classes6.dex */
public final class C27835D8s {
    public final C273418w A01 = C273518x.A00(83206);
    public final C273418w A03 = C273318u.A00(115500);
    public final C273418w A00 = C273318u.A00(100085);
    public final C273418w A04 = AbstractC22354AkF.A09();
    public final C273418w A02 = C273318u.A00(82412);

    public static final String A00(Context context, C27835D8s c27835D8s) {
        int i;
        C0M4 c0m4 = c27835D8s.A01.A00;
        C31951Xi c31951Xi = (C31951Xi) c0m4.get();
        long jAxM = C31951Xi.A00(c31951Xi).AxM(C31951Xi.A01(c31951Xi).A04, 0L);
        if (((C31951Xi) c0m4.get()).A07()) {
            i = 2132017927;
        } else {
            if (jAxM != 0) {
                return ((C27523Cwf) C273418w.A0D(c27835D8s.A02)).A00(context, jAxM);
            }
            i = 2132017926;
        }
        return C18N.A0t(context, i);
    }

    public static final void A01(Context context, C27835D8s c27835D8s) {
        C070909i c070909iA0c = AbstractC93754aD.A0c(c27835D8s.A04);
        AbstractC272018e.A0F((C4MP) C273418w.A0D(c27835D8s.A03));
        AbstractC272018e.A0D();
        Intent intentPutExtra = C18N.A0E(context, MessengerAvailabilityPreferenceActivity.class).putExtra(UserFlowLoggerImpl.SOURCE_ANNOTATION, "me_setting");
        C24750yX.A0C(intentPutExtra);
        c070909iA0c.A0B(context, intentPutExtra);
    }

    public final GLA A02(Context context) {
        String strA0t = C18N.A0t(context, 2132017931);
        String strA00 = A00(context, this);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        GRY gry = new GRY();
        gry.A02(strA0t);
        gry.A07 = strA00;
        gry.A00 = EnumC34131dQ.A04;
        gry.A06 = AbstractC10760Rg.A0b(strA0t, strA00, ' ');
        gry.A02 = new C22959AuW(17, context, fbUserSessionA08, this);
        return new GLA(gry);
    }
}
