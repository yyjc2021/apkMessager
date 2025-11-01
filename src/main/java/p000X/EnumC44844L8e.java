package p000X;

import java.util.HashMap;

/* renamed from: X.L8e, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public enum EnumC44844L8e {
    A02("SHA256", 32, "HKDF-SHA256"),
    A03("SHA384", 48, "HKDF-SHA384"),
    /* JADX INFO: Fake field, exist only in values array */
    EF38("SHA512", 64, "HKDF-SHA512");

    public static final HashMap A00 = AnonymousClass001.A0w();
    public final String mName;
    public final int mNh;
    public final int mValue;

    static {
        for (EnumC44844L8e enumC44844L8e : values()) {
            A00.put(Integer.valueOf(enumC44844L8e.mValue), enumC44844L8e);
        }
    }

    EnumC44844L8e(String str, int i, String str2) {
        this.mName = str2;
        this.mValue = i;
        this.mNh = i;
    }
}
