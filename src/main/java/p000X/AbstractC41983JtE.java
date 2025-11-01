package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import java.io.IOException;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.JtE */
/* loaded from: classes8.dex */
public abstract class AbstractC41983JtE {
    public static Set A00(C0NH c0nh, FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        String strBGI = fbSharedPreferences.BGI(c28051Cd, "");
        if (!AbstractC29281Ij.A0A(strBGI)) {
            try {
                return Collections.synchronizedSet((Set) C37991kY.A00().A0N(new C39301Ilm(), strBGI));
            } catch (IOException e) {
                C18960nH.A0H("HeaderTransparencySharedPrefHelper", "Error de-serializing carrier id set", e);
                c0nh.DBH(AbstractC36439HSu.A0J("HeaderTransparencySharedPrefHelper-DeserializeCarrierIDSetError", e.getMessage(), e));
            }
        }
        return AnonymousClass001.A0x();
    }

    public static void A01(C0NH c0nh, FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd, Set set) {
        try {
            String strA0T = C37991kY.A00().A0T(set);
            C48c c48cEdit = fbSharedPreferences.edit();
            c48cEdit.CkF(c28051Cd, strA0T);
            c48cEdit.commit();
        } catch (IOException e) {
            C18960nH.A0H("HeaderTransparencySharedPrefHelper", "Error serializing carrier id set", e);
            c0nh.DBH(AbstractC36439HSu.A0J("HeaderTransparencySharedPrefHelper-SerializeCarrierIDSetError", e.getMessage(), e));
        }
    }

    public static boolean A02(C0NH c0nh, FbSharedPreferences fbSharedPreferences, String str, int i) {
        C28051Cd c28051Cd = JK7.A01;
        Set setA00 = A00(c0nh, fbSharedPreferences, c28051Cd);
        Integer numValueOf = Integer.valueOf(i);
        if (setA00.contains(numValueOf)) {
            return true;
        }
        String strBGI = fbSharedPreferences.BGI(JK7.A03, "");
        if (str == null) {
            str = "";
        }
        if (strBGI.contains(AbstractC10760Rg.A0k("[", str, "]")) && !setA00.contains(numValueOf)) {
            Set setA002 = A00(c0nh, fbSharedPreferences, c28051Cd);
            setA002.add(numValueOf);
            A01(c0nh, fbSharedPreferences, c28051Cd, setA002);
        }
        return A00(c0nh, fbSharedPreferences, c28051Cd).contains(numValueOf);
    }

    public static boolean A03(C0NH c0nh, FbSharedPreferences fbSharedPreferences, String str, int i, boolean z) {
        C28051Cd c28051Cd = JK7.A02;
        Set setA00 = A00(c0nh, fbSharedPreferences, c28051Cd);
        Integer numValueOf = Integer.valueOf(i);
        if (setA00.contains(numValueOf)) {
            return true;
        }
        String strBGI = fbSharedPreferences.BGI(JK7.A04, "");
        if (str == null) {
            str = "";
        }
        boolean zContains = strBGI.contains(AbstractC10760Rg.A0k("[", str, "]"));
        if (z && zContains && !setA00.contains(numValueOf)) {
            Set setA002 = A00(c0nh, fbSharedPreferences, c28051Cd);
            setA002.add(numValueOf);
            A01(c0nh, fbSharedPreferences, c28051Cd, setA002);
        }
        return A00(c0nh, fbSharedPreferences, c28051Cd).contains(numValueOf);
    }

    public static boolean A04(FbSharedPreferences fbSharedPreferences) {
        return fbSharedPreferences.Ac7(JK7.A08, false) || fbSharedPreferences.Ac7(JK7.A07, false) || fbSharedPreferences.Ac7(JK7.A09, false) || fbSharedPreferences.Ac7(JK7.A06, false);
    }
}
