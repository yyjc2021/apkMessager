package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CKo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25942CKo {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25942CKo[] A01;
    public static final EnumC25942CKo A02;
    public static final EnumC25942CKo A03;
    public final int value;

    static {
        EnumC25942CKo enumC25942CKo = new EnumC25942CKo("WIFI_ONLY", 0, 0);
        A03 = enumC25942CKo;
        EnumC25942CKo enumC25942CKo2 = new EnumC25942CKo("WIFI_AND_CELLULAR", 1, 1);
        A02 = enumC25942CKo2;
        EnumC25942CKo[] enumC25942CKoArr = {enumC25942CKo, enumC25942CKo2};
        A01 = enumC25942CKoArr;
        A00 = AbstractC269016z.A00(enumC25942CKoArr);
    }

    public EnumC25942CKo(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumC25942CKo valueOf(String str) {
        return (EnumC25942CKo) Enum.valueOf(EnumC25942CKo.class, str);
    }

    public static EnumC25942CKo[] values() {
        return (EnumC25942CKo[]) A01.clone();
    }
}
