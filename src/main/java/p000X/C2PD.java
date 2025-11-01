package p000X;

import com.facebook.inject.FbInjector;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.2PD, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2PD {
    public final Map A00 = new ConcurrentHashMap();

    public final boolean A00(String str) {
        boolean zHasSystemFeature;
        Map map = this.A00;
        Object objValueOf = map.get(str);
        if (objValueOf == null) {
            try {
                zHasSystemFeature = (FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02).getPackageManager().hasSystemFeature(str);
            } catch (RuntimeException e) {
                C18960nH.A0L("SystemFeatures", "Runtime Exception while checking for feature %s", e, str);
                zHasSystemFeature = false;
            }
            objValueOf = Boolean.valueOf(zHasSystemFeature);
            map.put(str, objValueOf);
        }
        return ((Boolean) objValueOf).booleanValue();
    }
}
