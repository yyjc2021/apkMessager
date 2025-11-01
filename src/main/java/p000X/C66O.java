package p000X;

import android.net.Uri;
import android.util.LruCache;
import com.facebook.proxygen.TraceFieldType;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.66O */
/* loaded from: classes4.dex */
public final class C66O {
    public static final C66O A00 = new C66O();
    public static final LruCache A02 = new LruCache(100);
    public static final Set A01 = AbstractC061004r.A0G(new String[]{"rl", TraceFieldType.ContentType, "__gda__", "oh", "oe", "hdnea", "logcdn", "efg"});

    public final Uri A00(Uri uri) {
        LruCache lruCache = A02;
        Uri uriBuild = (Uri) lruCache.get(uri);
        if (uriBuild == null) {
            uriBuild = uri;
            Uri.Builder builderBuildUpon = uri.buildUpon();
            if (builderBuildUpon != null) {
                builderBuildUpon.clearQuery();
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                C24750yX.A0C(queryParameterNames);
                Iterator it = AbstractC12100Xa.A0l(queryParameterNames).iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    if (!A01.contains(strA0h)) {
                        builderBuildUpon.appendQueryParameter(strA0h, uri.getQueryParameter(strA0h));
                    }
                }
                uriBuild = builderBuildUpon.build();
                C24750yX.A0C(uriBuild);
            }
            lruCache.put(uri, uriBuild);
        }
        return uriBuild;
    }
}
