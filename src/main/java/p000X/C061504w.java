package p000X;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.04w */
/* loaded from: classes.dex */
public final class C061504w {
    public final Map A00;
    public final Set A01;
    public final Set A02 = new HashSet();

    public boolean A04(C0H5 c0h5, boolean z) {
        if (c0h5 != null && c0h5.A04() != null) {
            C061204t c061204tA04 = c0h5.A04();
            Iterator it = this.A01.iterator();
            while (it.hasNext()) {
                if (A02(c061204tA04, (C061204t) it.next(), z)) {
                    return true;
                }
            }
            Map map = this.A00;
            for (C061204t c061204t : map.keySet()) {
                if (A02(c061204tA04, c061204t, z)) {
                    Iterator it2 = c0h5.A03.iterator();
                    while (it2.hasNext()) {
                        if (((Set) map.get(c061204t)).contains(it2.next())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C061504w) {
                C061504w c061504w = (C061504w) obj;
                Set set = c061504w.A01;
                Set set2 = this.A01;
                boolean zEquals = set != null ? set.equals(set2) : AnonymousClass001.A1T(set2);
                Map map = c061504w.A00;
                Map map2 = this.A00;
                boolean zEquals2 = map != null ? map.equals(map2) : AnonymousClass001.A1T(map2);
                if (!zEquals || !zEquals2) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A01, this.A00});
    }

    public C061504w(Map map) {
        HashSet hashSet = new HashSet();
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Set set = (Set) entry.getValue();
            if (set == null || !set.contains("*|all_packages|*")) {
                if (!map2.containsKey(key)) {
                    map2.put(key, new HashSet());
                }
                ((Set) map2.get(key)).addAll(set);
            } else {
                hashSet.add(key);
            }
        }
        this.A01 = Collections.unmodifiableSet(hashSet);
        this.A00 = Collections.unmodifiableMap(map2);
    }

    public static boolean A00(Context context) {
        C061204t c061204tA02 = C0DR.A02(context, context.getPackageName());
        return C0Cj.A0e.contains(c061204tA02) || C0Cj.A0l.contains(c061204tA02);
    }

    @NeverInline
    public static boolean A01(Context context, C0H5 c0h5, C061504w c061504w) {
        return c061504w.A04(c0h5, C0DR.A03(context));
    }

    public static boolean A02(C061204t c061204t, C061204t c061204t2, boolean z) {
        if (!c061204t.equals(c061204t2)) {
            if (!z) {
                return false;
            }
            Set set = C0Cj.A0e;
            C24750yX.A0G(c061204t2, 0);
            Set set2 = (Set) C0Cj.A0d.get(c061204t2);
            if (set2 == null) {
                set2 = C0Cj.A0e;
            }
            if (!set2.contains(c061204t)) {
                return false;
            }
        }
        return true;
    }

    public ContentProviderClient A03(Context context, Uri uri) {
        String authority = uri.getAuthority();
        if (authority == null) {
            authority = null;
        } else {
            try {
                ProviderInfo providerInfoA01 = AbstractC08370Ex.A01(context, authority, 0);
                if (providerInfoA01 == null) {
                    throw AnonymousClass001.A0V(AbstractC10760Rg.A0Z("Unable to get providerInfo for authority ", authority));
                }
                C0H5 c0h5A02 = C0H5.A02(context, ((PackageItemInfo) providerInfoA01).packageName, true);
                if (!A01(context, c0h5A02, this)) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("The provider for uri '");
                    sbA0k.append(authority);
                    throw AnonymousClass001.A0V(AnonymousClass001.A0Z(c0h5A02, "' is not trusted: ", sbA0k));
                }
            } catch (SecurityException unused) {
                authority = null;
            }
        }
        if (authority == null) {
            return null;
        }
        ContentResolver contentResolver = context.getContentResolver();
        C09K.A00(C0RG.A00, authority, -635758405);
        return contentResolver.acquireUnstableContentProviderClient(authority);
    }
}
