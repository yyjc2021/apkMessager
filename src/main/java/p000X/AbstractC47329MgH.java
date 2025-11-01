package p000X;

import com.google.common.base.Platform;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.MgH, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47329MgH {
    public static ImmutableSet A00(String str) {
        C1F6 c1f6 = new C1F6();
        if (!Platform.stringIsNullOrEmpty(str)) {
            c1f6.A07(AbstractC44812L6r.A1C(str.replaceAll("\\s+", "")));
        }
        return c1f6.build();
    }
}
