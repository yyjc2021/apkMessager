package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.D0e, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC27695D0e {
    public static final ThreadKey A00(C2TI c2ti, Long l, Long l2, long j) {
        C2M9 c2m9;
        if (c2ti != null) {
            int iOrdinal = c2ti.ordinal();
            if (iOrdinal == 31) {
                c2m9 = C2M9.A0M;
            } else if (iOrdinal == 25) {
                c2m9 = C2M9.A0D;
            } else if (iOrdinal == 37) {
                c2m9 = C2M9.A02;
            } else if (iOrdinal != 36) {
                C18960nH.A0G(C34667GdL.__redex_internal_original_name, AbstractC10760Rg.A0Z("Could not map gql thread key type of ", c2ti.name()));
                c2m9 = null;
            } else {
                c2m9 = C2M9.A01;
            }
        } else {
            c2m9 = null;
        }
        if (c2m9 == C2M9.A0M) {
            l = l2;
        }
        if (l != null) {
            return A01(c2m9, l.longValue(), j);
        }
        return null;
    }

    public static final ThreadKey A01(C2M9 c2m9, long j, long j2) {
        if (c2m9 != null) {
            int iOrdinal = c2m9.ordinal();
            if (iOrdinal == 0) {
                return ThreadKey.A0N(j, j2);
            }
            if (iOrdinal == 1) {
                return ThreadKey.A0A(j);
            }
            if (iOrdinal == 13) {
                return ThreadKey.A01(j);
            }
            if (iOrdinal == 12) {
                return ThreadKey.A02(j);
            }
        }
        C18960nH.A0G(C34667GdL.__redex_internal_original_name, AnonymousClass001.A0Z(c2m9, "Could not resolve thread key from thread type of ", AnonymousClass001.A0k()));
        return null;
    }
}
