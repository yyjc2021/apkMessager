package p000X;

import android.net.Uri;
import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes9.dex */
public final class NDP {
    public String A00;
    public List A01;
    public final Set A02 = AnonymousClass001.A0x();
    public static final Set A04 = AnonymousClass001.A0y(new String[]{"l.facebook.com", "l.alpha.facebook.com", "lm.alpha.facebook.com", "l.instagram.com"});
    public static final List A03 = Arrays.asList("utm_source", "utm_medium", "utm_campaign", "utm_term", "utm_content", "tw_source", "tw_campaign", "tw_term", "tw_content", "tw_adid", "fbadid", "utm_id", "fbclid");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    public NDP(Uri uri) {
        String authority;
        ?? A0t;
        String queryParameter;
        Uri uriA04 = null;
        this.A00 = null;
        this.A01 = AnonymousClass001.A0t();
        if (uri == null || (authority = uri.getAuthority()) == null) {
            return;
        }
        boolean zContains = A04.contains(authority);
        String queryParameter2 = uri.getQueryParameter("u");
        if (queryParameter2 != null) {
            try {
                uriA04 = C0C4.A04(queryParameter2);
            } catch (SecurityException e) {
                NBY.A00("InitialStickyUTM", "URL parsing throw security exception: %s", e);
            }
        }
        String authority2 = null;
        if (!zContains) {
            authority2 = uri.getAuthority();
        } else if (uriA04 != null) {
            authority2 = uriA04.getAuthority();
        }
        this.A00 = authority2;
        if (uri.isHierarchical()) {
            A0t = AnonymousClass001.A0t();
            Iterator it = A03.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                String queryParameter3 = uri.getQueryParameter(strA0h);
                if (queryParameter3 != null) {
                    A0t.add(AbstractC36435HSq.A0e(strA0h, queryParameter3));
                }
                if (zContains && uriA04 != null && (queryParameter = uriA04.getQueryParameter(strA0h)) != null) {
                    A0t.add(AbstractC36435HSq.A0e(strA0h, queryParameter));
                }
            }
        } else {
            A0t = Collections.emptyList();
        }
        this.A01 = A0t;
        Iterator it2 = A0t.iterator();
        while (it2.hasNext()) {
            this.A02.add(((Pair) it2.next()).first);
        }
    }
}
