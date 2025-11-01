package p000X;

import com.google.common.collect.ImmutableMap;

/* renamed from: X.Fkr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33154Fkr {
    public static final FLS A00(String str) {
        ImmutableMap immutableMap = FLS.A00;
        if (immutableMap.containsKey(str)) {
            return (FLS) immutableMap.get(str);
        }
        throw AbstractC10760Rg.A04(AbstractC93724aA.A00(896), str);
    }
}
