package p000X;

import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;

/* renamed from: X.401, reason: invalid class name */
/* loaded from: classes3.dex */
public final class AnonymousClass401 {
    public final ImmutableMap A00;

    public AnonymousClass401(ImmutableMap immutableMap) {
        this.A00 = immutableMap;
    }

    public final ImmutableSet A00(int i, long j) {
        ImmutableSet immutableSetBuild;
        ImmutableCollection immutableCollection;
        ImmutableMap immutableMap = (ImmutableMap) this.A00.get(Long.valueOf(j));
        if (immutableMap == null || (immutableCollection = (ImmutableCollection) immutableMap.get(Integer.valueOf(i))) == null) {
            immutableSetBuild = RegularImmutableSet.A05;
        } else {
            C1F6 c1f6 = new C1F6();
            C4GG c4ggA0e = C18N.A0e(immutableCollection);
            while (c4ggA0e.hasNext()) {
                c1f6.A08(((C92084Sg) c4ggA0e.next()).A01);
            }
            immutableSetBuild = c1f6.build();
        }
        C24750yX.A0C(immutableSetBuild);
        return immutableSetBuild;
    }
}
