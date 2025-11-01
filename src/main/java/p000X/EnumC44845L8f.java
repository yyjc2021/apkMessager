package p000X;

import java.util.HashMap;

/* renamed from: X.L8f, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public enum EnumC44845L8f {
    DHKEM_P256_SHA256(0, 16, 32, 65, 65, 32),
    DHKEM_P384_SHA384(1, 17, 48, 97, 97, 48),
    DHKEM_P512_SHA512(2, 18, 64, 133, 133, 66),
    DHKEM_X25519_SHA256(3, 32, 32, 32, 32, 32),
    /* JADX INFO: Fake field, exist only in values array */
    DHKEM_X488_SHA512(4, 33, 64, 56, 56, 56);

    public static final HashMap A00 = AnonymousClass001.A0w();
    public final int mNEnc;
    public final int mNPk;
    public final int mNSecret;
    public final int mNSk;
    public final String mName;
    public final int mValue;

    static {
        for (EnumC44845L8f enumC44845L8f : values()) {
            A00.put(Integer.valueOf(enumC44845L8f.mValue), enumC44845L8f);
        }
    }

    EnumC44845L8f(int i, int i2, int i3, int i4, int i5, int i6) {
        this.mName = str;
        this.mValue = i2;
        this.mNSecret = i3;
        this.mNEnc = i4;
        this.mNPk = i5;
        this.mNSk = i6;
    }
}
