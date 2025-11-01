package p000X;

import java.util.Map;

/* renamed from: X.Hbd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36690Hbd {
    public static Object A00(C36624HaZ c36624HaZ, Map map) {
        if (!map.containsKey("initial_lispy")) {
            return map.get("initial");
        }
        try {
            return AbstractC36681HbU.A00(c36624HaZ, C44871L9k.A01, new HY9(null, (String) map.get("initial_lispy"), c36624HaZ.A0D, -1));
        } catch (C43276Kc6 e) {
            AbstractC36971HgL.A00(null, "StateModule", "Exception gettin initial_lispy value", e);
            return null;
        }
    }
}
