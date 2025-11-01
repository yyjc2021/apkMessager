package p000X;

import android.net.Uri;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.4Kr */
/* loaded from: classes3.dex */
public final class C90604Kr {
    public static final HashMap A00(FbSharedPreferences fbSharedPreferences) {
        C24750yX.A0G(fbSharedPreferences, 1);
        HashMap map = new HashMap();
        HashSet hashSet = new HashSet();
        C28051Cd c28051Cd = C4EW.A04;
        for (C28051Cd c28051Cd2 : fbSharedPreferences.AvC(c28051Cd)) {
            String strA02 = c28051Cd2.A02(c28051Cd);
            C24750yX.A0C(strA02);
            if (strA02.endsWith("/ts")) {
                long jAxM = fbSharedPreferences.AxM(c28051Cd2, 0L);
                String strSubstring = strA02.substring(0, strA02.length() - "/ts".length());
                C24750yX.A0C(strSubstring);
                String strDecode = Uri.decode(strSubstring);
                if (strDecode != null) {
                    C4MI c4ew = (C4MI) map.get(strDecode);
                    if (c4ew == null) {
                        c4ew = new C4EW(fbSharedPreferences, strDecode, true);
                        map.put(strDecode, c4ew);
                    }
                    c4ew.A00 = jAxM;
                } else {
                    hashSet.add(c28051Cd2);
                }
            } else {
                if (strA02.endsWith("/val")) {
                    long jAxM2 = fbSharedPreferences.AxM(c28051Cd2, 0L);
                    String strSubstring2 = strA02.substring(0, strA02.length() - "/val".length());
                    C24750yX.A0C(strSubstring2);
                    String strDecode2 = Uri.decode(strSubstring2);
                    if (strDecode2 != null) {
                        C4EW c4ew2 = (C4EW) map.get(strDecode2);
                        if (c4ew2 == null) {
                            c4ew2 = new C4EW(fbSharedPreferences, strDecode2, true);
                            map.put(strDecode2, c4ew2);
                        }
                        if ((1 & jAxM2) != 0) {
                            ((C4MI) c4ew2).A02 = true;
                        }
                        if ((2 & jAxM2) != 0) {
                            c4ew2.A06 = true;
                        }
                        if ((4 & jAxM2) != 0) {
                            ((C4MI) c4ew2).A01 = true;
                        }
                        if ((8 & jAxM2) != 0) {
                            c4ew2.A05 = true;
                        }
                        if ((16 & jAxM2) != 0) {
                            c4ew2.A04 = true;
                        }
                        if ((32 & jAxM2) != 0) {
                            ((C4MI) c4ew2).A03 = true;
                        }
                        c4ew2.A00 = jAxM2;
                    }
                }
                hashSet.add(c28051Cd2);
            }
        }
        if (!hashSet.isEmpty()) {
            C48c c48cEdit = fbSharedPreferences.edit();
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                c48cEdit.Co4((C28051Cd) it.next());
            }
            c48cEdit.commit();
        }
        return map;
    }
}
