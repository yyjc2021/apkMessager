package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.GJx */
/* loaded from: classes7.dex */
public final class C34362GJx {
    public static final C34281GGf A02 = C34281GGf.A00;
    public final C36128HFs A01 = (C36128HFs) AbstractC272018e.A05(99447);
    public final C273418w A00 = C273318u.A00(16772);

    public final ImmutableList A00(FbUserSession fbUserSession, Collection collection) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(A02, 2);
        HashMap mapA0w = AnonymousClass001.A0w();
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        for (Object obj : collection) {
            if (obj != null) {
                User user = (User) obj;
                C24750yX.A0G(user, 0);
                String str = user.A1V;
                C273418w.A0G(this.A00);
                G0G g0g = (G0G) linkedHashMapA10.get(str);
                if (g0g == null) {
                    g0g = new G0G();
                    g0g.A00 = str;
                    linkedHashMapA10.put(str, g0g);
                }
                g0g.A01.add((Object) user);
                mapA0w.put(user, obj);
            }
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator itA11 = AnonymousClass001.A11(linkedHashMapA10);
        while (itA11.hasNext()) {
            G0G g0g2 = (G0G) itA11.next();
            FUf fUf = new FUf();
            fUf.A01 = g0g2.A00;
            fUf.A00 = g0g2.A01.build();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t.add(fUf);
        }
        C0VB.A02(arrayListA0t, this.A01);
        ImmutableList immutableListA0d = C18N.A0d(arrayListA0t);
        C24750yX.A0C(ImmutableMap.copyOf((Map) mapA0w));
        return immutableListA0d;
    }
}
