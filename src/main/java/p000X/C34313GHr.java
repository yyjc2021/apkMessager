package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.GHr */
/* loaded from: classes7.dex */
public final class C34313GHr {
    public final C273418w A00 = C273518x.A00(68360);

    /* JADX WARN: Removed duplicated region for block: B:51:0x0036 A[Catch: Exception -> 0x0099, TryCatch #0 {Exception -> 0x0099, blocks: (B:43:0x0023, B:45:0x0027, B:52:0x0039, B:53:0x003b, B:55:0x0046, B:56:0x004e, B:61:0x0075, B:62:0x0079, B:64:0x0080, B:65:0x0084, B:50:0x0033, B:51:0x0036), top: B:71:0x0023 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(EnumC32518FNu enumC32518FNu, ThreadKey threadKey, C34313GHr c34313GHr, String str, String str2, String str3, String str4, boolean z) {
        EnumC77263iL enumC77263iL;
        if (C18N.A1V(C1DO.A0A, C273418w.A09(c34313GHr.A00), 36324256409343442L)) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A01(), "safety_notices_logs");
            if (c62112rgA0A.isSampled()) {
                try {
                    C2M9 c2m9 = threadKey.A06;
                    if (c2m9 == null) {
                        enumC77263iL = EnumC77263iL.A0L;
                    } else {
                        int iOrdinal = c2m9.ordinal();
                        if (iOrdinal == 12) {
                            enumC77263iL = EnumC77263iL.A03;
                        } else if (iOrdinal == 0) {
                            enumC77263iL = EnumC77263iL.A0G;
                        }
                    }
                    EnumC167427sU enumC167427sUValueOf = EnumC167427sU.valueOf(enumC77263iL.toString());
                    EnumC46656MKi enumC46656MKiValueOf = str != null ? EnumC46656MKi.valueOf(AbstractC93754aD.A0t(str)) : null;
                    String strA0n = AbstractC93744aC.A0n(threadKey);
                    c62112rgA0A.A5q(enumC32518FNu, TraceFieldType.AdhocEventName);
                    c62112rgA0A.A5q(enumC167427sUValueOf, "thread_type");
                    c62112rgA0A.A5N("is_e2ee", Boolean.valueOf(z));
                    AbstractC93734aB.A1M(c62112rgA0A, str2);
                    c62112rgA0A.A7f("thread_id", strA0n);
                    c62112rgA0A.A6X("other_user", str3 != null ? C18O.A0c(str3) : null);
                    c62112rgA0A.A6X("user_id", str4 != null ? C18O.A0c(str4) : null);
                    c62112rgA0A.A7f("platform", "MESSENGER");
                    c62112rgA0A.A5q(enumC46656MKiValueOf, "problem_area");
                    c62112rgA0A.Beo();
                } catch (Exception e) {
                    C18960nH.A0H("ProactiveWarningLogger", "Unable to create log due to exception ", e);
                }
            }
        }
    }
}
