package p000X;

import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableMap;
import java.util.Map;

/* renamed from: X.G8c */
/* loaded from: classes7.dex */
public final class C34126G8c {
    public final C273418w A00 = ECG.A0L();

    public final Long A00(ImmutableMap immutableMap, long j, boolean z) {
        if (!z) {
            return Long.valueOf(j);
        }
        if (immutableMap != null && immutableMap.size() == 1 && C18N.A1X(C273418w.A09(this.A00), 36320412413673797L)) {
            return (Long) ((Map.Entry) ((ImmutableCollection) immutableMap.entrySet()).asList().get(0)).getKey();
        }
        return null;
    }
}
