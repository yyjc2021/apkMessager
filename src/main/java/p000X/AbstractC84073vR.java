package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.3vR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC84073vR {
    public static final boolean A00(Context context, FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(context, 1);
        if (!AbstractC31971Xk.A00(context)) {
            if (!((C2AO) C272118f.A01(66068)).A09()) {
                if (!((Boolean) ((C469524r) C272118f.A01(68228)).A01.A00.get()).booleanValue()) {
                    if (((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A07, 36313952782983146L)) {
                    }
                }
            }
            return true;
        }
        return false;
    }
}
