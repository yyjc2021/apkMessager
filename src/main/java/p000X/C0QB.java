package p000X;

import java.util.Map;

/* renamed from: X.0QB, reason: invalid class name */
/* loaded from: classes.dex */
public enum C0QB {
    GET_PREF_BASED_CONFIG(0, true),
    SET_PREF_BASED_CONFIG(1, false),
    GET_APPS_STATISTICS(2, true),
    GET_ANALYTICS_CONFIG(3, true),
    SET_ANALYTICS_CONFIG(4, false),
    GET_FLYTRAP_REPORT(5, true),
    GET_PREF_IDS(6, true),
    SET_PREF_IDS(7, false),
    NOT_EXIST(Integer.MAX_VALUE, false);

    public static final Map A00 = AnonymousClass001.A0w();
    public final boolean mHasReturn;
    public final int mOperationType;

    static {
        for (C0QB c0qb : values()) {
            A00.put(Integer.valueOf(c0qb.mOperationType), c0qb);
        }
    }

    C0QB(int i, boolean z) {
        this.mOperationType = i;
        this.mHasReturn = z;
    }
}
