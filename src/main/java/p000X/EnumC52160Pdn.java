package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pdn, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52160Pdn {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52160Pdn[] A01;
    public static final EnumC52160Pdn A02;
    public static final EnumC52160Pdn A03;

    static {
        EnumC52160Pdn enumC52160Pdn = new EnumC52160Pdn("TEXT_TRANSCRIPTIONS", 0);
        A03 = enumC52160Pdn;
        EnumC52160Pdn enumC52160Pdn2 = new EnumC52160Pdn("AUDIO_DESCRIPTIONS", 1);
        A02 = enumC52160Pdn2;
        EnumC52160Pdn[] enumC52160PdnArr = {enumC52160Pdn, enumC52160Pdn2};
        A01 = enumC52160PdnArr;
        A00 = AbstractC269016z.A00(enumC52160PdnArr);
    }

    public EnumC52160Pdn(String str, int i) {
    }

    public static EnumC52160Pdn valueOf(String str) {
        return (EnumC52160Pdn) Enum.valueOf(EnumC52160Pdn.class, str);
    }

    public static EnumC52160Pdn[] values() {
        return (EnumC52160Pdn[]) A01.clone();
    }
}
