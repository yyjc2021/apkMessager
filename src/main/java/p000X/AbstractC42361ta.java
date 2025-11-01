package p000X;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;

/* renamed from: X.1ta, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC42361ta {
    public AbstractC42361ta() {
        throw C0RU.createAndThrow();
    }

    public static ImmutableSet A00(String str) {
        ImmutableSet immutableSetA00 = RegularImmutableSet.A05;
        try {
            if (AbstractC29281Ij.A0A(str)) {
                return immutableSetA00;
            }
            immutableSetA00 = AbstractC42381tc.A00(AbstractC42371tb.A00(str));
            return immutableSetA00;
        } catch (Exception e) {
            C18960nH.A0B(AbstractC42361ta.class, "Error de-serializing enabled UI features - %s: %s", e.getMessage(), e);
            return immutableSetA00;
        }
    }
}
