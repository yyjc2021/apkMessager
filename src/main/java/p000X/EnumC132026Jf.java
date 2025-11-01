package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.6Jf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC132026Jf {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC132026Jf[] A01;
    public static final EnumC132026Jf A02;
    public static final EnumC132026Jf A03;
    public final String value;

    static {
        EnumC132026Jf enumC132026Jf = new EnumC132026Jf("OPEN", 0, "open");
        A03 = enumC132026Jf;
        EnumC132026Jf enumC132026Jf2 = new EnumC132026Jf("ADVANCED_CRYPTO_TRANSPORT", 1, "advanced_crypto_transport");
        A02 = enumC132026Jf2;
        EnumC132026Jf[] enumC132026JfArr = {enumC132026Jf, enumC132026Jf2};
        A01 = enumC132026JfArr;
        A00 = AbstractC269016z.A00(enumC132026JfArr);
    }

    public EnumC132026Jf(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumC132026Jf valueOf(String str) {
        return (EnumC132026Jf) Enum.valueOf(EnumC132026Jf.class, str);
    }

    public static EnumC132026Jf[] values() {
        return (EnumC132026Jf[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
