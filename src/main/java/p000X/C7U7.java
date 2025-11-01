package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.Objects;

/* renamed from: X.7U7, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7U7 {
    public static final GD9 A00(Context context, FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, ThreadSummary threadSummary, EnumC113315Th enumC113315Th) {
        String str;
        C18O.A1M(context, 1, enumC113315Th);
        MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(context);
        ThreadKey threadKey = threadSummary.A0i;
        C24750yX.A0C(threadKey);
        String strA0g = C18O.A0g(threadKey);
        GD9 gd9 = new GD9();
        gd9.A00(migColorSchemeA0Y);
        gd9.A08 = enumC113315Th;
        gd9.A00 = enumC113335Tj;
        gd9.A0B = strA0g;
        C2N6.A07(strA0g, "objectId");
        gd9.A04 = threadKey;
        gd9.A05 = threadSummary;
        C1072752b c1072752b = (C1072752b) C1C7.A05(fbUserSession, 49244);
        if (threadKey.A1F()) {
            C4GG it = threadSummary.A1B.iterator();
            while (it.hasNext()) {
                str = AbstractC93734aB.A0j(it).A05.A0G.f3830id;
                if (str != null && !Objects.equal(c1072752b.A01.f3830id, str)) {
                    gd9.A07 = C18N.A0a(str);
                    break;
                }
            }
            str = null;
        } else {
            str = null;
        }
        ((C135286Vy) AbstractC272018e.A07(context, 83189)).A06(fbUserSession, enumC113335Tj, threadKey, enumC113315Th, str);
        return gd9;
    }
}
