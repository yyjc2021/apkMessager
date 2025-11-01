package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CIj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25889CIj {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25889CIj[] A01;
    public static final EnumC25889CIj A02;
    public static final EnumC25889CIj A03;

    static {
        EnumC25889CIj enumC25889CIj = new EnumC25889CIj("CREATE_AD", 0);
        A02 = enumC25889CIj;
        EnumC25889CIj enumC25889CIj2 = new EnumC25889CIj("MANAGE_AD", 1);
        A03 = enumC25889CIj2;
        EnumC25889CIj[] enumC25889CIjArr = {enumC25889CIj, enumC25889CIj2};
        A01 = enumC25889CIjArr;
        A00 = AbstractC269016z.A00(enumC25889CIjArr);
    }

    public EnumC25889CIj(String str, int i) {
    }

    public static EnumC25889CIj valueOf(String str) {
        return (EnumC25889CIj) Enum.valueOf(EnumC25889CIj.class, str);
    }

    public static EnumC25889CIj[] values() {
        return (EnumC25889CIj[]) A01.clone();
    }
}
