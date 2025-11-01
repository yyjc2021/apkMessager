package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.HashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* renamed from: X.1E2 */
/* loaded from: classes2.dex */
public final class C1E2 {
    public static final Set A01 = new HashSet();
    public final C273418w A00 = C273518x.A00(65663);

    /* JADX WARN: Removed duplicated region for block: B:57:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A00() {
        List listA0t;
        long jA0C;
        long jA0C2;
        long jCurrentTimeMillis;
        boolean z;
        C0M4 c0m4 = this.A00.A00;
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m4.get();
        C28051Cd c28051Cd = C1E9.A0O;
        boolean zAc7 = fbSharedPreferences.Ac7(c28051Cd, false);
        C28051Cd c28051Cd2 = C1E9.A0P;
        C24750yX.A0G(c28051Cd2, 0);
        String strBGH = ((FbSharedPreferences) c0m4.get()).BGH(c28051Cd2);
        if (strBGH == null) {
            strBGH = "";
        }
        List listA04 = new C03L(":").A04(strBGH, 0);
        if (listA04.isEmpty()) {
            listA0t = C17700kr.A00;
        } else {
            ListIterator listIterator = listA04.listIterator(listA04.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    listA0t = C18P.A0t(listA04, listIterator);
                    break;
                }
            }
            listA0t = C17700kr.A00;
        }
        String[] strArr = (String[]) listA0t.toArray(new String[0]);
        if (strArr.length == 2) {
            try {
                jA0C = C18N.A0C(strArr, 0);
                jA0C2 = C18N.A0C(strArr, 1);
                jCurrentTimeMillis = System.currentTimeMillis();
            } catch (NumberFormatException unused) {
            }
            if (jCurrentTimeMillis < jA0C || jCurrentTimeMillis - jA0C >= jA0C2) {
                z = true;
                C18P.A14(c0m4, c28051Cd, false);
            } else {
                z = false;
            }
        }
        if (zAc7 && !z) {
            A01.add(c28051Cd);
        } else if (!A01.contains(c28051Cd)) {
            return false;
        }
        return true;
    }

    public final boolean A01() {
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) this.A00.A00.get();
        C28051Cd c28051Cd = C1E9.A0R;
        boolean zAc7 = fbSharedPreferences.Ac7(c28051Cd, false);
        Set set = A01;
        if (zAc7) {
            set.add(c28051Cd);
            return zAc7;
        }
        if (set.contains(c28051Cd)) {
            return true;
        }
        return zAc7;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A02() {
        boolean z;
        String strBGH;
        C0M4 c0m4 = this.A00.A00;
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m4.get();
        if (fbSharedPreferences == null) {
            throw AnonymousClass001.A0O();
        }
        String strBGH2 = fbSharedPreferences.BGH(C1E9.A0f);
        if (strBGH2 == null || "sandbox".equals(strBGH2)) {
            z = true;
        } else {
            z = false;
            if ("default".equals(strBGH2)) {
            }
        }
        return (!z || (strBGH = ((FbSharedPreferences) c0m4.get()).BGH(C1E9.A0e)) == null || strBGH.length() == 0 || "facebook.com".equals(strBGH)) ? false : true;
    }
}
