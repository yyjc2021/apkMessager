package p000X;

import android.content.Context;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;

/* renamed from: X.1G0, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C1G0 {
    public static final C061504w A00;
    public static final C061504w A01;
    public static final C061704y A02;
    public static final C061704y A03;

    static {
        new C061204t("-sYXRdwJA3hvue3mKpYrOZ9zSPC7b4mbgzJmdZEDO5w");
        HashSet hashSet = new HashSet();
        hashSet.add(AbstractC061304u.A0j);
        hashSet.add(AbstractC061304u.A13);
        hashSet.add(AbstractC061304u.A1e);
        hashSet.add(AbstractC061304u.A2A);
        C061504w c061504wA02 = AbstractC061404v.A02(Collections.unmodifiableSet(hashSet));
        A01 = c061504wA02;
        HashMap map = new HashMap();
        map.put(AbstractC061304u.A0q, "com.facebook.study");
        map.put(AbstractC061304u.A0B, "com.facebook.viewpoints");
        C061504w c061504wA01 = AbstractC061404v.A01(Collections.unmodifiableMap(map));
        A00 = c061504wA01;
        C061604x c061604x = new C061604x();
        c061604x.A01 = c061504wA02;
        A03 = c061604x.A00();
        C061604x c061604x2 = new C061604x();
        c061604x2.A01 = c061504wA01;
        A02 = c061604x2.A00();
    }

    public static void A00(Context context) throws C0FX {
        C061504w c061504w = A01;
        if (context == null || !C061504w.A01(context, C0H5.A00(context, C0n7.A00().A00), c061504w)) {
            C061504w c061504w2 = A00;
            if (context == null || !C061504w.A01(context, C0H5.A00(context, C0n7.A00().A00), c061504w2)) {
                C061704y.A00(context, null, null, A03);
                C061704y.A00(context, null, null, A02);
            }
        }
    }
}
