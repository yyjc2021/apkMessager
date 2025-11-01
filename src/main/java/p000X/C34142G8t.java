package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.G8t */
/* loaded from: classes7.dex */
public final class C34142G8t {
    public final C273418w A00 = AbstractC93734aB.A0X();

    /* JADX WARN: Removed duplicated region for block: B:71:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(ThreadKey threadKey, C35511Gta c35511Gta, FL9 fl9, EnumC32452FKu enumC32452FKu, String str, boolean z) {
        int i;
        int i2;
        EnumC77263iL enumC77263iL;
        if (fl9 != FL9.A0B) {
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1509));
            if (c62112rgA0A.isSampled()) {
                int iOrdinal = enumC32452FKu.ordinal();
                int i3 = 1;
                if (iOrdinal == 0) {
                    i3 = 0;
                } else if (iOrdinal != 1) {
                    i3 = 2;
                    if (iOrdinal != 2) {
                        i3 = 999;
                    }
                }
                C62112rg.A07(c62112rgA0A, "mute_option", i3);
                switch (fl9.ordinal()) {
                    case 0:
                        i = 0;
                        break;
                    case 1:
                        i = 1;
                        break;
                    case 2:
                        i = 3;
                        break;
                    case 3:
                        i = 4;
                        break;
                    case 4:
                        i = 5;
                        break;
                    case 5:
                        i = 2;
                        break;
                    default:
                        i = 999;
                        break;
                }
                C62112rg.A07(c62112rgA0A, "entry_point", i);
                if (c35511Gta != null) {
                    switch (c35511Gta.A01.intValue()) {
                        case 0:
                            i2 = 1;
                            break;
                        case 1:
                            i2 = 2;
                            break;
                        case 2:
                            i2 = 3;
                            break;
                        case 3:
                            i2 = 4;
                            break;
                        case 4:
                            i2 = 5;
                            break;
                        case 5:
                            i2 = -1;
                            break;
                        default:
                            i2 = 999;
                            break;
                    }
                } else {
                    i2 = 0;
                }
                C62112rg.A07(c62112rgA0A, "mute_type", i2);
                ERJ erj = new ERJ();
                C2M9 c2m9 = threadKey.A06;
                if (c2m9 != null) {
                    switch (c2m9.ordinal()) {
                        case 0:
                            enumC77263iL = EnumC77263iL.A0G;
                            break;
                        case 1:
                            enumC77263iL = EnumC77263iL.A0C;
                            break;
                        case 7:
                            enumC77263iL = EnumC77263iL.A0J;
                            break;
                        case 12:
                            enumC77263iL = EnumC77263iL.A03;
                            break;
                        case 13:
                            enumC77263iL = EnumC77263iL.A02;
                            break;
                        case 23:
                            enumC77263iL = EnumC77263iL.A0E;
                            break;
                        default:
                            enumC77263iL = EnumC77263iL.A0L;
                            break;
                    }
                }
                AbstractC22352AkD.A1A(enumC77263iL, erj);
                c62112rgA0A.A7h(erj, "thread");
                c62112rgA0A.A7f(TraceFieldType.RequestID, str);
                c62112rgA0A.A5N("is_archived", Boolean.valueOf(z));
                c62112rgA0A.Beo();
            }
        }
    }
}
