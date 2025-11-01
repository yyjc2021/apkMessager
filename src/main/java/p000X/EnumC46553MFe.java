package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.MFe, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class EnumC46553MFe {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC46553MFe[] A01;
    public static final EnumC46553MFe A02;
    public static final EnumC46553MFe A03;

    static {
        EnumC46553MFe enumC46553MFe = new EnumC46553MFe("BASIC", 0);
        A03 = enumC46553MFe;
        EnumC46553MFe enumC46553MFe2 = new EnumC46553MFe("ANIMATE", 1);
        A02 = enumC46553MFe2;
        EnumC46553MFe[] enumC46553MFeArr = {enumC46553MFe, enumC46553MFe2};
        A01 = enumC46553MFeArr;
        A00 = AbstractC269016z.A00(enumC46553MFeArr);
    }

    public EnumC46553MFe(String str, int i) {
    }

    public static EnumC46553MFe valueOf(String str) {
        return (EnumC46553MFe) Enum.valueOf(EnumC46553MFe.class, str);
    }

    public static EnumC46553MFe[] values() {
        return (EnumC46553MFe[]) A01.clone();
    }
}
