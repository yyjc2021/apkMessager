package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.6rN */
/* loaded from: classes4.dex */
public final class C145856rN implements InterfaceC22080AfG {
    public final C273418w A00 = C273318u.A00(68696);

    @Override // p000X.InterfaceC22080AfG
    public InterfaceC78183kB BJA(FbUserSession fbUserSession, EnumC51172Oe enumC51172Oe, String str, List list, int i) {
        C6DD c6dd;
        ImmutableList.Builder builder = new ImmutableList.Builder();
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C5W0 c5w0 = (C5W0) it.next();
            UserKey userKey = c5w0.A03;
            if (userKey != null) {
                this.A00.A00.get();
                String str2 = c5w0.A09;
                if (str2 == null) {
                    throw AnonymousClass001.A0O();
                }
                try {
                    Uri uriA04 = C0C4.A04(str2);
                    if (uriA04 != null && ((c6dd = (C6DD) c5w0.A02().A00(C6DD.A01)) == null || c6dd.A00 != 2 || (i != 2 && i != 8 && i != 11 && i != 16))) {
                        builder.add((Object) userKey);
                        map.put(userKey.f3830id, uriA04);
                    }
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
            }
        }
        HashSet hashSet = new HashSet();
        ImmutableList immutableListM410of = ImmutableList.m410of();
        ImmutableList.m410of();
        if (!hashSet.contains("tileBadge")) {
            HashSet hashSet2 = new HashSet(hashSet);
            hashSet = hashSet2;
            hashSet2.add("tileBadge");
        }
        ImmutableList immutableListBuild = builder.build();
        if (immutableListBuild != null) {
            return new C145916rT(new C145886rQ(new C145876rP(map), enumC51172Oe, immutableListM410of, immutableListBuild, "", hashSet, map.size(), false), C145896rR.A00);
        }
        C2N6.A07(immutableListBuild, "usersForTiles");
        throw C0RU.createAndThrow();
    }
}
