package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.29q */
/* loaded from: classes2.dex */
public abstract class AbstractC480629q {
    public static final float A00(Context context, FbUserSession fbUserSession, C35791gc c35791gc) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(c35791gc, 2);
        return AbstractC81563qU.A00(C35791gc.A04(fbUserSession) ? A05(context) ? C0RG.A0C : C0RG.A01 : C0RG.A00);
    }

    public static final float A01(Context context, FbUserSession fbUserSession, C35791gc c35791gc) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(c35791gc, 2);
        switch ((C35791gc.A04(fbUserSession) ? A05(context) ? C0RG.A0C : C0RG.A01 : C0RG.A00).intValue()) {
            case 0:
                return 6.0f;
            case 1:
                return 18.0f;
            default:
                return 12.0f;
        }
    }

    public static final C53292Zf A02(Context context) {
        return A05(context) ? C3G0.A00 : C18N.A1X(C31991Xn.A01((C31991Xn) C272118f.A01(68262)), 72340009617985402L) ? C3G0.A02 : C3G0.A01;
    }

    public static final C53292Zf A03(Context context, FbUserSession fbUserSession, C35791gc c35791gc) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(c35791gc, 2);
        if (C35791gc.A04(fbUserSession)) {
            return A05(context) ? AbstractC81493qN.A04 : ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) C272118f.A01(68262))).Ac4(72340009617985402L) ? AbstractC81493qN.A06 : AbstractC81493qN.A05;
        }
        C53292Zf c53292Zf = AbstractC53282Ze.A0A;
        C24750yX.A0F(c53292Zf);
        return c53292Zf;
    }

    public static final C53292Zf A04(Context context, FbUserSession fbUserSession, C35791gc c35791gc) {
        C24750yX.A0G(c35791gc, 2);
        return C35791gc.A04(fbUserSession) ? A05(context) ? AbstractC81493qN.A04 : ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) C272118f.A01(68262))).Ac4(72340009617985402L) ? AbstractC81493qN.A06 : AbstractC81493qN.A05 : C3FG.A00;
    }

    public static final boolean A05(Context context) {
        return (context.getResources().getConfiguration().screenLayout & 15) == 1;
    }
}
