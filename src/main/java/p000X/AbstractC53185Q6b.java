package p000X;

import com.facebook.papaya.store.PapayaStore;
import com.google.common.collect.ImmutableMap;
import java.util.Map;

/* renamed from: X.Q6b, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53185Q6b {
    public static void A00(PapayaStore papayaStore, ImmutableMap immutableMap, ImmutableMap immutableMap2, String str, long j, long j2) {
        C4GG it = immutableMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            papayaStore.registerProperty(AnonymousClass001.A07(entryA13.getKey()), (EnumC52204Pfr) entryA13.getValue(), j2, "");
        }
        papayaStore.registerRecord(j, immutableMap.keySet(), j2, "");
        papayaStore.write(j, immutableMap2, str, 0L);
    }
}
