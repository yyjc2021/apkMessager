package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.omnipicker.datamodel.M4OmnipickerParam;

/* loaded from: classes7.dex */
public final class G8O {
    public final C273418w A00 = C273518x.A00(147938);

    public final boolean A00(Context context, FbUserSession fbUserSession, FLD fld, M4OmnipickerParam m4OmnipickerParam, String str) {
        C24750yX.A0G(m4OmnipickerParam, 2);
        if (fbUserSession == null || fld != FLD.A0B || m4OmnipickerParam.A0a || !m4OmnipickerParam.A0X) {
            return false;
        }
        return (str == null || str.length() == 0) && !AbstractC31971Xk.A00(context) && C18N.A1X(AbstractC165617oR.A0Q(this.A00), 72344003932072227L);
    }
}
