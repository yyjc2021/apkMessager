package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class NCQ {
    public Context A00 = AbstractC272018e.A00();

    public static ImmutableList A00(FbUserSession fbUserSession, NCQ ncq, List list) {
        String str = ((User) AbstractC272018e.A07(ncq.A00, 69404)).A17;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            if (!str.equals(strA0h)) {
                User userA0f = ECI.A0f((C48332Ba) C1C7.A04(fbUserSession, 65744), strA0h);
                if (userA0f == null) {
                    C1CP c1cp = new C1CP();
                    c1cp.A04(strA0h);
                    userA0f = new User(c1cp);
                }
                builderA0x.add((Object) userA0f);
            }
        }
        return builderA0x.build();
    }
}
