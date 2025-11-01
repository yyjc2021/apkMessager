package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CJe, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25906CJe {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25906CJe[] A01;
    public static final EnumC25906CJe A02;
    public static final EnumC25906CJe A03;
    public static final EnumC25906CJe A04;

    static {
        EnumC25906CJe enumC25906CJe = new EnumC25906CJe("VIDEO", 0);
        A04 = enumC25906CJe;
        EnumC25906CJe enumC25906CJe2 = new EnumC25906CJe("AUDIO", 1);
        A02 = enumC25906CJe2;
        EnumC25906CJe enumC25906CJe3 = new EnumC25906CJe("LINK", 2);
        A03 = enumC25906CJe3;
        EnumC25906CJe[] enumC25906CJeArr = {enumC25906CJe, enumC25906CJe2, enumC25906CJe3};
        A01 = enumC25906CJeArr;
        A00 = AbstractC269016z.A00(enumC25906CJeArr);
    }

    public EnumC25906CJe(String str, int i) {
    }

    public static EnumC25906CJe valueOf(String str) {
        return (EnumC25906CJe) Enum.valueOf(EnumC25906CJe.class, str);
    }

    public static EnumC25906CJe[] values() {
        return (EnumC25906CJe[]) A01.clone();
    }
}
