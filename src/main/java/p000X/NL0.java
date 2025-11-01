package p000X;

import android.app.Activity;
import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.dbllite.data.DblLiteCredentials;
import com.facebook.orca.R;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes9.dex */
public final class NL0 {
    public static final void A00(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(fbUserSession, 1);
        N24 n24 = (N24) AbstractC272018e.A05(115622);
        L8B l8b = (L8B) AbstractC272018e.A05(131826);
        HXU.A00(context);
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("flow", "login");
        mapA0w.put("family_device_id", n24.A01());
        mapA0w.put("offline_experiment_group", "caa_iteration_v3_perf_msg_6");
        LG4 lg4A00 = L7U.A00(LG4.A0Y, LG4.A0a, LFq.A04, EnumC44982LFw.A06, null, EnumC39955Ixc.A02, C0RG.A0C, false, false, true);
        C48198Mvn c48198Mvn = new C48198Mvn();
        c48198Mvn.A07 = lg4A00;
        Integer numValueOf = Integer.valueOf(R.anim._name_removed__res_0x7f01001c);
        Integer numValueOf2 = Integer.valueOf(R.anim._name_removed__res_0x7f01001f);
        c48198Mvn.A08 = numValueOf;
        c48198Mvn.A09 = numValueOf2;
        try {
            Integer num = C0RG.A0L;
            Integer num2 = C0RG.A01;
            L8B.A00(L8C.A0A, l8b, num, num2, num2, num2);
            HashMap mapA01 = C3K5.A01(mapA0w);
            C08540Fu c08540FuA0E = C05A.A0E();
            L7Y.A03(context, new C49946O5f(c48198Mvn), "com.bloks.www.caa.login.save-credentials", AnonymousClass001.A0t(), AnonymousClass001.A0w(), c08540FuA0E, mapA01);
        } catch (Exception e) {
            String message = e.getMessage();
            Integer num3 = C0RG.A0M;
            Integer num4 = C0RG.A01;
            L8B.A01(L8C.A0A, l8b, num3, num4, num4, num4, null, message, null);
        }
    }

    public static final boolean A01() {
        DblLiteCredentials dblLiteCredentialsA01;
        String str;
        User userAwz = ((C4BJ) C272118f.A01(66262)).Awz();
        if (userAwz != null) {
            C37981kX c37981kX = (C37981kX) C272118f.A01(16683);
            if (c37981kX == null || (dblLiteCredentialsA01 = c37981kX.A01(userAwz.A17)) == null || (str = dblLiteCredentialsA01.nonce) == null || str.length() == 0) {
                return true;
            }
        }
        return false;
    }

    public final void A02(Activity activity, Context context, FbUserSession fbUserSession, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, EnumC46604MHm enumC46604MHm) {
        Bundle bundle;
        C24750yX.A0G(fbUserSession, 5);
        EnumC46604MHm enumC46604MHm2 = EnumC46604MHm.A09;
        if (enumC46604MHm != enumC46604MHm2) {
            C34155G9s c34155G9s = (C34155G9s) C272118f.A01(98400);
            List listA02 = LBN.A02(LBN.A00(context));
            if (!((listA02 == null || listA02.isEmpty()) ? false : InterfaceC50494OVh.class.isInstance(listA02.get(AnonymousClass001.A05(listA02)))) || (bundle = ActivityOptions.makeCustomAnimation(context, R.anim._name_removed__res_0x7f010018, R.anim._name_removed__res_0x7f01001d).toBundle()) == null) {
                Intent intentA00 = c34155G9s.A00();
                intentA00.setFlags(268435456);
                AbstractC10200Or.A09(context, intentA00);
            } else {
                Intent intentA002 = c34155G9s.A00();
                intentA002.setFlags(268435456);
                AbstractC10200Or.A03(context, intentA002, bundle);
            }
        }
        ((C467123s) C272118f.A01(65782)).A00("login_complete");
        if (interfaceC44543KyP != null) {
            AbstractC44810L6p.A1G(c36624HaZ, interfaceC44543KyP);
        }
        if (enumC46604MHm != enumC46604MHm2) {
            if (activity != null) {
                activity.finish();
            }
            FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
            C28051Cd c28051Cd = AbstractC37941kT.A0D;
            if (!fbSharedPreferencesA0W.Ac7(c28051Cd, false) || activity == null) {
                return;
            }
            C18N.A1I(fbSharedPreferencesA0W.edit(), c28051Cd, false);
            if (A01()) {
                A00(fbUserSession, context);
            }
        }
    }
}
