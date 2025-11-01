package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Fd5 */
/* loaded from: classes7.dex */
public final class C32838Fd5 {
    public Context A00;

    public void A00(FbUserSession fbUserSession) throws Resources.NotFoundException {
        String string = this.A00.getResources().getString(2132023194);
        if (TextUtils.isEmpty(string)) {
            A00(fbUserSession);
            return;
        }
        Context context = this.A00;
        C37893Hzj c37893Hzj = new C37893Hzj(context);
        c37893Hzj.A0A(string);
        c37893Hzj.A08(GUS.A00(this, 11), context.getResources().getString(2132019554));
        c37893Hzj.A0C(true);
        c37893Hzj.A01();
    }
}
