package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.7UN, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7UN {
    public static final EnumC140696i7 A00(ThreadKey threadKey) {
        C2M9 c2m9 = threadKey.A06;
        if (c2m9 == null) {
            return null;
        }
        int iOrdinal = c2m9.ordinal();
        if (iOrdinal == 0) {
            return EnumC140696i7.A0D;
        }
        if (iOrdinal == 1) {
            return EnumC140696i7.A09;
        }
        if (iOrdinal == 12) {
            return EnumC140696i7.A0F;
        }
        if (iOrdinal == 13) {
            return EnumC140696i7.A0E;
        }
        return null;
    }
}
