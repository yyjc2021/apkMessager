package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.7Uf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC156197Uf {
    public static final EnumC140696i7 A00(ThreadKey threadKey) {
        C2M9 c2m9 = threadKey.A06;
        if (c2m9 != null) {
            switch (c2m9.ordinal()) {
                case 0:
                    return EnumC140696i7.A0D;
                case 1:
                case 23:
                    return EnumC140696i7.A09;
                case 12:
                case 13:
                    return EnumC140696i7.A0F;
                case 16:
                    return EnumC140696i7.A04;
            }
        }
        return null;
    }
}
