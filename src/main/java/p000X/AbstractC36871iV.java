package p000X;

import android.os.Parcelable;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.zero.common.ZeroToken;

/* renamed from: X.1iV */
/* loaded from: classes2.dex */
public abstract class AbstractC36871iV {
    public static Boolean A00() {
        C272118f.A01(65663);
        C36881iW c36881iW = (C36881iW) AbstractC272018e.A08(null, null, 65997);
        boolean z = false;
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac5(2342168734501722858L, false)) {
            return Boolean.FALSE;
        }
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c36881iW.A01.get();
        C28051Cd c28051Cd = (C28051Cd) C36881iW.A01(C36881iW.A02()).A06("campaign");
        C24750yX.A0G(c28051Cd, 1);
        String strA3Y = ((C19F) fbSharedPreferences).A3Y(c28051Cd, "");
        String strA0I = c36881iW.A0I(C36881iW.A02(), "");
        Parcelable.Creator creator = ZeroToken.CREATOR;
        if (!AbstractC29281Ij.A0A(strA3Y) && !strA3Y.equals(ConstantsKt.CAMERA_ID_FRONT) && !strA3Y.equals("-1") && "enabled".equals(strA0I)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
