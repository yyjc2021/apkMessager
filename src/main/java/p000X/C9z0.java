package p000X;

import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;

/* renamed from: X.9z0 */
/* loaded from: classes5.dex */
public final class C9z0 {
    public static Pair A00(FbUserSession fbUserSession) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        long j = ((C40531pn) ((C49W) C1C7.A04(fbUserSession, 65715))).A03;
        if (j != 0) {
            UserKey userKeyA0P = AbstractC93744aC.A0P(j);
            C4GG it = ((C4FH) C1C7.A04(fbUserSession, 65712)).AdH().iterator();
            while (it.hasNext()) {
                C8MC c8mc = (C8MC) it.next();
                String str = c8mc.A03.A03;
                boolean zEquals = str.equals(userKeyA0P.f3830id);
                String str2 = c8mc.A09;
                if (str2 == null) {
                    str2 = "";
                }
                if (zEquals) {
                    arrayListA0t.add(0, str2);
                    arrayListA0t2.add(0, str);
                } else {
                    arrayListA0t.add(str2);
                    arrayListA0t2.add(str);
                }
            }
        }
        return new Pair(ImmutableList.copyOf((Collection) arrayListA0t), ImmutableList.copyOf((Collection) arrayListA0t2));
    }
}
