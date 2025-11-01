package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MH6 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MH6[] A01;
    public static final MH6 A02;
    public static final MH6 A03;
    public final String value;

    static {
        MH6 mh6 = new MH6("EncryptNewData", 0, "encrypt");
        A03 = mh6;
        MH6 mh62 = new MH6("DecryptExistingData", 1, "decrypt");
        A02 = mh62;
        MH6[] mh6Arr = {mh6, mh62};
        A01 = mh6Arr;
        A00 = AbstractC269016z.A00(mh6Arr);
    }

    public MH6(String str, int i, String str2) {
        this.value = str2;
    }

    public static MH6 valueOf(String str) {
        return (MH6) Enum.valueOf(MH6.class, str);
    }

    public static MH6[] values() {
        return (MH6[]) A01.clone();
    }
}
