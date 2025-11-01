package p000X;

import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import java.util.Iterator;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.4sq */
/* loaded from: classes4.dex */
public abstract class AbstractC103564sq {
    public static volatile boolean A00;

    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A00(Uri uri, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        String lastPathSegment;
        int iLastIndexOf;
        StringBuilder sb = new StringBuilder();
        if (uri == null) {
            uri = Uri.EMPTY;
        } else if ("127.0.0.1".equals(uri.getHost())) {
            uri = Uri.parse(uri.getQueryParameter("remote-uri"));
        }
        if (z7 && ((z8 || !TextUtils.isEmpty(str)) && !TextUtils.isEmpty(str2))) {
            sb.append(str2);
            if (z2 && !z4) {
                sb.append("_t");
            }
            sb.append(".");
            sb.append(str);
            sb.append(".");
            String lastPathSegment2 = uri.getLastPathSegment();
            if (lastPathSegment2 == null) {
                lastPathSegment2 = "";
            } else {
                int iLastIndexOf2 = lastPathSegment2.lastIndexOf(46);
                if (iLastIndexOf2 != -1 && iLastIndexOf2 < lastPathSegment2.length() - 1) {
                    lastPathSegment2 = AnonymousClass001.A0d(lastPathSegment2, iLastIndexOf2);
                }
            }
            return AnonymousClass001.A0e(C0DI.A01(lastPathSegment2), sb);
        }
        if (str == null && z) {
            str = Integer.toHexString(uri.hashCode());
        }
        if (str2 != null) {
            sb.append(str2);
        }
        if (z2 && !z4) {
            sb.append("_t");
        }
        sb.append(".");
        sb.append(str);
        sb.append(".");
        if (!z3 || uri.getLastPathSegment() == null) {
            if (!z6 || uri.getLastPathSegment() == null) {
                lastPathSegment = uri.getLastPathSegment();
            } else {
                lastPathSegment = uri.getLastPathSegment();
                iLastIndexOf = lastPathSegment.lastIndexOf(46);
                if (iLastIndexOf != -1 && iLastIndexOf < lastPathSegment.length() - 1) {
                }
            }
            sb.append(lastPathSegment);
            String string = sb.toString();
            return !z5 ? C0DI.A01(string) : string;
        }
        lastPathSegment = uri.getLastPathSegment();
        iLastIndexOf = uri.getLastPathSegment().lastIndexOf(47);
        lastPathSegment = lastPathSegment.substring(iLastIndexOf + 1);
        sb.append(lastPathSegment);
        String string2 = sb.toString();
        if (!z5) {
        }
    }

    public static void A01(int i, String str, String str2) {
        A02(str, str2, new Object[i]);
    }

    public static void A02(String str, String str2, Object... objArr) {
        if (A00) {
            Log.w(str, String.format(str2, objArr));
        }
    }

    public static void A03(String str, String str2, Object... objArr) {
        Log.w(str, String.format(str2, objArr));
    }

    public static void A04(String str, AtomicReference atomicReference) {
        LruCache lruCache = (LruCache) atomicReference.get();
        A02("Util", "Trying to resize cache for %s: old=%d, new=%d, SDK=%d", str, Integer.valueOf(lruCache.maxSize()), 10, Integer.valueOf(Build.VERSION.SDK_INT));
        if (lruCache.maxSize() != 10) {
            A02("Util", "Resizing cache for %s: old=%d, new=%d, %d existing items", str, Integer.valueOf(lruCache.maxSize()), 10, Integer.valueOf(lruCache.size()));
            lruCache.resize(10);
        }
    }

    public static boolean A05(TreeMap treeMap, int i, long j, long j2) {
        Long lValueOf = Long.valueOf(j);
        Object objFloorKey = treeMap.floorKey(lValueOf);
        if (objFloorKey != null && AnonymousClass001.A01(treeMap.get(objFloorKey)) >= i) {
            return true;
        }
        Iterator it = treeMap.subMap(lValueOf, false, Long.valueOf(j2), true).values().iterator();
        while (it.hasNext()) {
            if (C18P.A08(it) >= i) {
                return true;
            }
        }
        return false;
    }
}
