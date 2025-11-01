package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Preconditions;

/* renamed from: X.2M7, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C2M7 {
    public static ThreadKey A00(EnumC28011By enumC28011By, Integer num, String str) {
        if (num == null) {
            Preconditions.checkNotNull(num);
            throw C0RU.createAndThrow();
        }
        C2M9 c2m9A00 = ((C2M8) C272118f.A01(68565)).A00(num.intValue());
        int iOrdinal = c2m9A00.ordinal();
        if (iOrdinal == 12) {
            EnumC28011By enumC28011By2 = EnumC28011By.A0N;
            long j = Long.parseLong(str);
            return enumC28011By == enumC28011By2 ? ThreadKey.A0C(j) : ThreadKey.A02(j);
        }
        if (iOrdinal != 13) {
            if (iOrdinal == 16) {
                return ThreadKey.A05(Long.parseLong(str));
            }
            throw C18P.A0d(c2m9A00, "Unsupported threadKey type: ", AnonymousClass001.A0k());
        }
        EnumC28011By enumC28011By3 = EnumC28011By.A0N;
        long j2 = Long.parseLong(str);
        return enumC28011By == enumC28011By3 ? ThreadKey.A0B(j2) : ThreadKey.A01(j2);
    }

    public static ThreadKey A01(Long l, Long l2, Long l3, int i, long j) {
        C2M9 c2m9A00 = ((C2M8) C272118f.A01(68565)).A00(i);
        if (l != null) {
            if (c2m9A00 == C2M9.A0M) {
                return ThreadKey.A0N(l.longValue(), j);
            }
            if (c2m9A00 == C2M9.A04) {
                return ThreadKey.A0L(l.longValue(), j);
            }
            if (c2m9A00 == C2M9.A0D) {
                return (l2 == null || !l2.equals(l)) ? ThreadKey.A0A(l.longValue()) : ThreadKey.A0H(l.longValue());
            }
            C2M9 c2m9 = C2M9.A0H;
            if (c2m9A00 == c2m9) {
                return ThreadKey.A0P(c2m9, l.longValue());
            }
            if (c2m9A00 == C2M9.A0C) {
                return ThreadKey.A09(l.longValue());
            }
            if (c2m9A00 == C2M9.A09) {
                return ThreadKey.A05(l.longValue());
            }
            C2M9 c2m92 = C2M9.A0A;
            if (c2m9A00 == c2m92) {
                return ThreadKey.A0P(c2m92, l.longValue());
            }
            C2M9 c2m93 = C2M9.A0S;
            if (c2m9A00 == c2m93) {
                return ThreadKey.A0P(c2m93, l.longValue());
            }
            if (c2m9A00 == C2M9.A05) {
                return ThreadKey.A07(l.longValue());
            }
            if (c2m9A00 == C2M9.A03) {
                return ThreadKey.A0K(l.longValue(), j);
            }
            C2M9 c2m94 = C2M9.A0E;
            if (c2m9A00 == c2m94) {
                return ThreadKey.A0P(c2m94, l.longValue());
            }
            if (c2m9A00 == C2M9.A0Q) {
                return ThreadKey.A0O(l.longValue(), j);
            }
            C2M9 c2m95 = C2M9.A08;
            if (c2m9A00 == c2m95) {
                return ThreadKey.A0P(c2m95, l.longValue());
            }
        }
        if (l3 != null) {
            if (c2m9A00 == C2M9.A02) {
                return ThreadKey.A02(l3.longValue());
            }
            if (c2m9A00 == C2M9.A01) {
                return ThreadKey.A01(l3.longValue());
            }
            if (c2m9A00 == C2M9.A0G) {
                return ThreadKey.A0C(l3.longValue());
            }
            if (c2m9A00 == C2M9.A0F) {
                return ThreadKey.A0B(l3.longValue());
            }
        }
        throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z("The type unsupported is ", String.valueOf(c2m9A00)));
    }
}
