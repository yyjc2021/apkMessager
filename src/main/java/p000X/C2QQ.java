package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import redex.C$StoreFenceHelper;

/* renamed from: X.2QQ */
/* loaded from: classes2.dex */
public final class C2QQ {
    public static C2QR A00(Context context, C0X0 c0x0, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, C44751xt c44751xt, InterfaceC88804Cb interfaceC88804Cb, C35751gX c35751gX) {
        C24750yX.A0G(context, 1);
        C2QR c2qr = new C2QR();
        c2qr.A00 = context;
        c2qr.A0L = c44751xt;
        c2qr.A01 = c0x0;
        c2qr.A04 = interfaceC875145m;
        c2qr.A0M = interfaceC88804Cb;
        c2qr.A03 = fbUserSession;
        c2qr.A02 = lifecycleOwner;
        c2qr.A0N = c35751gX;
        c2qr.A0K = C27791Ba.A00(context, 65901);
        c2qr.A0P = (C31481Sx) AbstractC272018e.A05(68485);
        c2qr.A08 = C273318u.A01(context, 98770);
        c2qr.A07 = C273318u.A01(context, 81982);
        c2qr.A0H = C273318u.A00(68418);
        c2qr.A0E = C273518x.A00(16618);
        c2qr.A0F = C273518x.A00(16658);
        c2qr.A0G = C273518x.A00(16436);
        c2qr.A0J = C273318u.A01(context, 82912);
        c2qr.A05 = C273518x.A00(16424);
        c2qr.A09 = C273318u.A00(100586);
        c2qr.A0D = C273318u.A01(context, 82787);
        c2qr.A0I = C273318u.A00(82949);
        c2qr.A06 = C273518x.A00(99854);
        c2qr.A0A = C273318u.A00(100811);
        c2qr.A0C = C273518x.A00(99981);
        c2qr.A0B = C273318u.A00(83179);
        c2qr.A0O = (C2QS) AbstractC272018e.A05(68042);
        c2qr.A0Q = C18O.A0x("ch", AbstractC31971Xk.A00(context) ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2qr;
    }
}
