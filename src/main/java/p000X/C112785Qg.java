package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msyssdk.sdk.ThreadIdentifier;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5Qg */
/* loaded from: classes4.dex */
public final class C112785Qg {
    public final C273418w A00 = C273318u.A00(66148);

    @NeverInline
    public static String A00(C273418w c273418w, ThreadKey threadKey) {
        return ((C112785Qg) c273418w.A00.get()).A01(threadKey);
    }

    public final String A01(ThreadKey threadKey) {
        String sDKThreadIdentifierString;
        C24750yX.A0G(threadKey, 0);
        C2M9 c2m9 = threadKey.A06;
        if (c2m9 != null) {
            switch (c2m9.ordinal()) {
                case 0:
                case 1:
                case 2:
                case 4:
                case 5:
                case 7:
                case 8:
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 23:
                case 24:
                case 25:
                case 26:
                    this.A00.A00.get();
                    sDKThreadIdentifierString = ThreadIdentifier.getSDKThreadIdentifierString(0, 0, String.valueOf(threadKey.A0x()));
                    break;
                case 12:
                case 13:
                case 22:
                case 27:
                    this.A00.A00.get();
                    sDKThreadIdentifierString = ThreadIdentifier.getSDKThreadIdentifierString(4096, 1, String.valueOf(threadKey.A0x()));
                    break;
                case 14:
                case 15:
                    C273418w.A0G(this.A00);
                    sDKThreadIdentifierString = ThreadIdentifier.getSDKThreadIdentifierString(4096, 0, AbstractC93744aC.A0n(threadKey));
                    break;
            }
            if (sDKThreadIdentifierString != null) {
                return sDKThreadIdentifierString;
            }
            throw AnonymousClass001.A0O();
        }
        throw AnonymousClass002.A05(c2m9, "This threadKey does not support SDK threadIdentifier: ", AnonymousClass001.A0k());
    }
}
