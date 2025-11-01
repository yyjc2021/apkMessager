package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6i6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C140686i6 {
    public static final C140686i6 A00 = new C140686i6();

    public static final EnumC140696i7 A00(ThreadKey threadKey) {
        C2M9 c2m9 = threadKey.A06;
        if (c2m9 == null) {
            return null;
        }
        switch (c2m9.ordinal()) {
            case 0:
            case 12:
                return EnumC140696i7.A0D;
            case 1:
            case 13:
                return EnumC140696i7.A09;
            case 2:
                return EnumC140696i7.A08;
            case 3:
                return EnumC140696i7.A0H;
            case 4:
            case 5:
            case 6:
            case 9:
            case 10:
            case 11:
            case 14:
            case 15:
            case 17:
            case 22:
            default:
                return null;
            case 7:
                return EnumC140696i7.A0G;
            case 8:
                return EnumC140696i7.A0C;
            case 16:
                return EnumC140696i7.A03;
            case 18:
                return EnumC140696i7.A07;
            case 19:
                return EnumC140696i7.A06;
            case 20:
                return EnumC140696i7.A05;
            case 21:
                return EnumC140696i7.A01;
            case 23:
                return EnumC140696i7.A0B;
            case 24:
                return EnumC140696i7.A0A;
            case 25:
                return EnumC140696i7.A02;
        }
    }

    public static final String A01(long j) {
        return j == 10 ? "inbox_pill" : j == 4 ? "threadview_pill" : j == 3 ? "threadlist_tag" : j == 2 ? "unread_divider" : XplatRemoteAsset.UNKNOWN;
    }

    public final long A02(ThreadKey threadKey) {
        EnumC140696i7 enumC140696i7A00 = A00(threadKey);
        if (enumC140696i7A00 == null) {
            return 0L;
        }
        long j = enumC140696i7A00.mValue;
        if (Long.valueOf(j) != null) {
            return j;
        }
        return 0L;
    }
}
