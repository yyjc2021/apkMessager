package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;

/* renamed from: X.51c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1070551c {
    public static final C51b A00(ThreadKey threadKey) {
        C2M9 c2m9 = threadKey.A06;
        if (c2m9 != null) {
            switch (c2m9.ordinal()) {
                case 0:
                case 12:
                case 21:
                case 22:
                case 25:
                    return C51b.A07;
                case 1:
                case 7:
                case 13:
                case 15:
                case 24:
                case 27:
                    return C51b.A0F;
                case 16:
                    return C51b.A05;
                case 18:
                    return C51b.A0W;
                case 19:
                    return C51b.A0G;
                case 23:
                    return C51b.A0I;
            }
        }
        return C51b.A0T;
    }

    public static final C51b A01(ThreadSummary threadSummary) {
        EnumC28011By enumC28011By;
        EnumC28011By enumC28011By2;
        if (threadSummary != null && threadSummary.A0i.A12()) {
            return C51b.A07;
        }
        if (C2TH.A08(threadSummary)) {
            return C51b.A0W;
        }
        if (C2TH.A07(threadSummary)) {
            return C51b.A04;
        }
        if (C2TH.A06(threadSummary)) {
            return C51b.A0G;
        }
        if (C2TH.A09(threadSummary)) {
            return C51b.A0c;
        }
        if (threadSummary != null) {
            ThreadKey threadKey = threadSummary.A0i;
            boolean zA0a = ThreadKey.A0a(threadKey);
            if (zA0a && threadSummary.A2W) {
                return C51b.A05;
            }
            if (zA0a && !threadSummary.A2W) {
                return C51b.A0e;
            }
            if (threadKey.A1P()) {
                return C51b.A0I;
            }
            if (threadKey.A04 == -12) {
                return C51b.A0J;
            }
            boolean zA1K = threadKey.A1K();
            if (zA1K && threadSummary.A2W && (enumC28011By2 = threadSummary.A0c) != null && enumC28011By2 == EnumC28011By.A0F) {
                return C51b.A0H;
            }
            if (zA1K && !threadSummary.A2W && (enumC28011By = threadSummary.A0c) != null && enumC28011By == EnumC28011By.A0F) {
                return C51b.A0d;
            }
        }
        return C51b.A0F;
    }

    public static final boolean A02(C51b c51b) {
        return c51b == C51b.A06 || c51b == C51b.A0b || c51b == C51b.A0f;
    }

    public final C51b A03(User user) {
        C24750yX.A0G(user, 0);
        if (!user.A1i && !user.A2B && !user.A1e) {
            boolean zA0B = user.A0B();
            if (zA0B && user.A04) {
                return C51b.A0f;
            }
            if (zA0B) {
                return C51b.A06;
            }
            C1CR c1cr = user.A0X;
            if (c1cr != null) {
                int iOrdinal = c1cr.ordinal();
                if (iOrdinal != 2) {
                    if (iOrdinal == 4) {
                        return C51b.A0F;
                    }
                    if (iOrdinal == 0) {
                        Integer num = user.A10;
                        if (num != null) {
                            int iIntValue = num.intValue();
                            if (iIntValue == 1) {
                                return C51b.A07;
                            }
                            if (iIntValue == 2) {
                                return C51b.A0Z;
                            }
                        }
                        return C51b.A0R;
                    }
                }
            }
            return C51b.A0T;
        }
        return C51b.A0U;
    }
}
