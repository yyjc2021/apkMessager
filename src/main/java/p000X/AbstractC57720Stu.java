package p000X;

import android.util.Log;

@Deprecated
/* renamed from: X.Stu, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57720Stu {
    public static void A00(String str, Object obj) {
        C56681SRk c56681SRk = C56681SRk.A00;
        if (c56681SRk != null) {
            c56681SRk.A0K(str, obj);
            return;
        }
        if (obj != null) {
            String strValueOf = String.valueOf(obj);
            StringBuilder sbA0l = AnonymousClass001.A0l(C18O.A04(str) + 1 + C18O.A04(strValueOf));
            sbA0l.append(str);
            str = C18P.A0n(":", strValueOf, sbA0l);
        }
        Log.e((String) AbstractC58317T9i.A0D.A00, str);
    }
}
