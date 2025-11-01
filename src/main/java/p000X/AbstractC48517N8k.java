package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.N8k */
/* loaded from: classes9.dex */
public abstract class AbstractC48517N8k {
    public static final NL0 A00 = new NL0();

    public static final HashMap A00(Context context, FbUserSession fbUserSession, FbSharedPreferences fbSharedPreferences, String str) {
        C18O.A1L(fbUserSession, 0, fbSharedPreferences);
        C30851Pw c30851Pw = (C30851Pw) C272118f.A01(114698);
        N24 n24 = (N24) AbstractC272018e.A05(115622);
        String strA0i = C18P.A0i();
        C48c c48cEdit = fbSharedPreferences.edit();
        c48cEdit.CkF(L87.A00, strA0i);
        c48cEdit.commit();
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("show_internal_settings", false);
        mapA0w.put("family_device_id", n24.A01());
        mapA0w.put("offline_experiment_group", "caa_iteration_v3_perf_msg_6");
        mapA0w.put(AbstractC36434HSp.A00(301), AbstractC22353AkE.A0q("entry_point_app_start".equals(str)));
        mapA0w.put("waterfall_id", strA0i);
        mapA0w.put("device_id", AbstractC44810L6p.A0j(c30851Pw));
        C28051Cd c28051Cd = AbstractC37941kT.A02;
        Set setKeySet = fbSharedPreferences.AmS(c28051Cd).keySet();
        C24750yX.A0C(setKeySet);
        ArrayList arrayListA1R = AnonymousClass177.A1R(setKeySet);
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            String strA01 = ((C4JC) it.next()).A01();
            C24750yX.A0C(strA01);
            String strA012 = c28051Cd.A01();
            C24750yX.A0C(strA012);
            arrayListA1R.add(AbstractC18130li.A0D(strA012, strA01));
        }
        mapA0w.put("blocked_uid", AbstractC12100Xa.A0m(arrayListA1R));
        PackageManager packageManager = context.getPackageManager();
        C24750yX.A0C(packageManager);
        if (NBT.A00(packageManager)) {
            mapA0w.put("client_capabilities", new String[]{"android_xr"});
        }
        String strA00 = ECE.A00(492);
        if (str != null && str.equals(strA00)) {
            AbstractC93734aB.A1U(AbstractC36434HSp.A00(329), mapA0w, true);
        }
        return mapA0w;
    }
}
