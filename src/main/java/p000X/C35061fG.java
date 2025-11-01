package p000X;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: X.1fG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C35061fG {
    public final Map A00 = Collections.synchronizedMap(new WeakHashMap());
    public final Map A01 = Collections.synchronizedMap(new WeakHashMap());

    public static final void A00(Status status, C35061fG c35061fG, boolean z) {
        HashMap map;
        HashMap map2;
        Map map3 = c35061fG.A00;
        synchronized (map3) {
            map = new HashMap(map3);
        }
        Map map4 = c35061fG.A01;
        synchronized (map4) {
            map2 = new HashMap(map4);
        }
        Iterator itA10 = AnonymousClass001.A10(map);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            if (z || AnonymousClass001.A1U(entryA13.getValue())) {
                ((BasePendingResult) entryA13.getKey()).A0A(status);
            }
        }
        Iterator itA102 = AnonymousClass001.A10(map2);
        while (itA102.hasNext()) {
            Map.Entry entryA132 = AnonymousClass001.A13(itA102);
            if (z || AnonymousClass001.A1U(entryA132.getValue())) {
                ((AnonymousClass415) entryA132.getKey()).A04(new C682739i(status));
            }
        }
    }
}
