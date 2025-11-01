package p000X;

import java.util.EnumMap;
import java.util.Map;
import java.util.Set;

/* JADX WARN: $VALUES field not found */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* renamed from: X.9Xu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC198159Xu {
    public static final EnumC198159Xu A00 = new EnumC198159Xu();
    public final Map mFailureCounters = new EnumMap(C9YJ.class);
    public final Set mPassOnceTokens = AnonymousClass001.A0x();

    public EnumC198159Xu() {
        for (C9YJ c9yj : C9YJ.values()) {
            C18N.A1N(c9yj, this.mFailureCounters, 0);
        }
    }

    public boolean A00(C9YJ c9yj) {
        int iIntValue;
        Number number = (Number) this.mFailureCounters.get(c9yj);
        if (number == null || (iIntValue = number.intValue()) <= 0) {
            return false;
        }
        C18N.A1N(c9yj, this.mFailureCounters, iIntValue - 1);
        return true;
    }
}
