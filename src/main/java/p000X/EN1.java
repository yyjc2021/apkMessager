package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes7.dex */
public abstract class EN1 {
    public static final int A00(EnumC28011By enumC28011By) {
        EN5 en5 = EN5.$redex_init_class;
        switch (enumC28011By.ordinal()) {
            case 1:
                return 0;
            case 2:
                return -1;
            case 3:
                return -2;
            case 4:
                return -10;
            case 5:
                return -3;
            case 21:
                return -19;
            default:
                return -9;
        }
    }

    public static final EnumC77263iL A01(ThreadKey threadKey) {
        C2M9 c2m9;
        if (threadKey != null && (c2m9 = threadKey.A06) != null) {
            EN5 en5 = EN5.$redex_init_class;
            int iOrdinal = c2m9.ordinal();
            if (iOrdinal == 1) {
                return EnumC77263iL.A0C;
            }
            if (iOrdinal == 23) {
                return EnumC77263iL.A0E;
            }
            if (iOrdinal == 0) {
                return EnumC77263iL.A0G;
            }
            if (iOrdinal == 12 || iOrdinal == 22) {
                return EnumC77263iL.A03;
            }
        }
        return EnumC77263iL.A0L;
    }

    public static final EU1 A02(EnumC28011By enumC28011By, ThreadKey threadKey) {
        EU1 eu1 = new EU1();
        eu1.A07("id", C18O.A0g(threadKey));
        AbstractC22352AkD.A1A(A01(threadKey), eu1);
        AbstractC165607oQ.A1I(eu1, "folder", A00(enumC28011By));
        return eu1;
    }
}
