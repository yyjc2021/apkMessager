package p000X;

import java.util.HashMap;

/* renamed from: X.L8g, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public enum EnumC44846L8g {
    A02("AES128GCM", 16, "AES-128-GCM"),
    A03("AES256GCM", 32, "AES-256-GCM"),
    /* JADX INFO: Fake field, exist only in values array */
    EF38("CHACHA20POLY1305", 32, "ChaCha20Poly1305");

    public static final HashMap A00 = AnonymousClass001.A0w();
    public final String mName;
    public final int mNk;
    public final int mNn = 12;
    public final int mNt = 16;
    public final int mValue;

    static {
        for (EnumC44846L8g enumC44846L8g : values()) {
            A00.put(Integer.valueOf(enumC44846L8g.mValue), enumC44846L8g);
        }
    }

    EnumC44846L8g(String str, int i, String str2) {
        this.mName = str2;
        this.mValue = i;
        this.mNk = i;
    }
}
