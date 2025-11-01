package p000X;

import java.util.HashMap;

/* renamed from: X.L8d, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public enum EnumC44843L8d {
    BASE((byte) 0, 0),
    PSK((byte) 1, 1),
    AUTH((byte) 2, 2),
    /* JADX INFO: Fake field, exist only in values array */
    AUTH_PSK((byte) 3, 3);

    public static final HashMap A00 = AnonymousClass001.A0w();
    public final String mName;
    public final byte mValue;

    static {
        for (EnumC44843L8d enumC44843L8d : values()) {
            A00.put(Byte.valueOf(enumC44843L8d.mValue), enumC44843L8d);
        }
    }

    EnumC44843L8d(byte b, int i) {
        this.mName = str;
        this.mValue = b;
    }
}
