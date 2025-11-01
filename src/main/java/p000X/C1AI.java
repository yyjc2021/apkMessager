package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.common.MobileConfigContextTracker;
import com.facebook.mobileconfig.init.MobileConfigInit;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.1AI */
/* loaded from: classes2.dex */
public abstract class C1AI {
    public static final C18t A00 = new C18t(C0RG.A01, new C62652sZ(0));
    public static final C18t A01 = new C18t(C0RG.A0C, new C62512sL(1));

    public static C1B0 A00() {
        Context contextA00 = FbInjector.A00();
        C271818c c271818cA00 = C271818c.A00(65919);
        C271818c c271818cA002 = C271818c.A00(16950);
        C1D4 c1d4 = (C1D4) AbstractC272018e.A08(null, null, 131097);
        C271818c c271818cA003 = C271818c.A00(131762);
        Set setA02 = C272118f.A02(96);
        C49Q c49q = (C49Q) C272118f.A01(131086);
        C62502sK c62502sK = new C62502sK(0);
        MobileConfigInit mobileConfigInit = (MobileConfigInit) C272118f.A01(16951);
        C24750yX.A0G(mobileConfigInit, 1);
        C3ST c3st = new C3ST();
        c3st.A00 = mobileConfigInit;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C271818c c271818cA004 = C271818c.A00(131127);
        C271818c c271818cA005 = C271818c.A00(131766);
        C271818c c271818cA006 = C271818c.A00(114759);
        new C271918d((InterfaceC76673fl) null, 66224);
        return AbstractC27641Ak.A00(contextA00, c271818cA00, c271818cA002, c271818cA003, c271818cA004, c271818cA005, c271818cA006, c62502sK, c49q, c3st, c1d4, setA02, 2);
    }

    public static void A01(int i) {
        C19U c19uA01 = C19U.A01((MobileConfigContextTracker) C272118f.A01(65801));
        String str = (String) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 66278);
        if (str == null || str.isEmpty() || str.equals(ConstantsKt.CAMERA_ID_FRONT)) {
            return;
        }
        c19uA01.A03(str, i);
    }
}
