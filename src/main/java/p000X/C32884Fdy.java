package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Fdy */
/* loaded from: classes7.dex */
public final class C32884Fdy {
    public Context A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;

    public void A00(Context context, FbUserSession fbUserSession, String str) {
        C37893Hzj c37893Hzj = new C37893Hzj(context);
        c37893Hzj.A03(2132025154);
        c37893Hzj.A02(2132025153);
        c37893Hzj.A05(new GTa(fbUserSession, this, str, 2), 2132025152);
        c37893Hzj.A04(new GTa(fbUserSession, this, str, 1), 2132025157);
        new Handler().postDelayed(new HC2(c37893Hzj, this), 500L);
    }
}
