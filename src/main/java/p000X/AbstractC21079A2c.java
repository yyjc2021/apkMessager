package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.Set;

/* renamed from: X.A2c */
/* loaded from: classes5.dex */
public abstract class AbstractC21079A2c {
    public static final void A00() {
        synchronized (C8FR.class) {
            if (C8FR.A02 != null) {
                C8FR.A04 = true;
                Handler handlerA09 = AnonymousClass001.A09();
                C8FR.A00 = handlerA09;
                RunnableC21495AOx runnableC21495AOx = new RunnableC21495AOx();
                C8FR.A01 = runnableC21495AOx;
                handlerA09.postDelayed(runnableC21495AOx, 1000L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(Context context, FbUserSession fbUserSession, FbSharedPreferences fbSharedPreferences) {
        EnumC174368Cd enumC174368Cd;
        C24750yX.A0G(fbUserSession, 0);
        C18P.A1J(fbSharedPreferences, context);
        if (fbSharedPreferences.Ac7(AbstractC40562JJd.A00, true)) {
            Set setA00 = QV5.A00(context.getPackageManager());
            enumC174368Cd = EnumC174368Cd.FRONT;
            if (!setA00.contains(enumC174368Cd)) {
                enumC174368Cd = EnumC174368Cd.BACK;
            }
        }
        C8CY.A00.A00(context);
        Q6K.A00(context.getApplicationContext(), null, AbstractC205059o7.A00(context, false) ? EnumC52151Pdb.CAMERA2 : EnumC52151Pdb.CAMERA1, false).DLP(null, "messenger_camera", C18O.A1W(enumC174368Cd, EnumC174368Cd.FRONT) ? 1 : 0);
    }

    public static final boolean A02(C6HV c6hv, InterfaceC165107nL interfaceC165107nL, String[] strArr) {
        AbstractC93764aE.A13(interfaceC165107nL, c6hv, strArr);
        if (C6HW.A06(c6hv)) {
            strArr = new String[]{"android.permission.CAMERA"};
        }
        return interfaceC165107nL.BRi(strArr);
    }
}
