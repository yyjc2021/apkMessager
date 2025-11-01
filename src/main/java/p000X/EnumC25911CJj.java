package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CJj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25911CJj {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25911CJj[] A01;
    public static final EnumC25911CJj A02;
    public static final EnumC25911CJj A03;
    public static final EnumC25911CJj A04;
    public static final EnumC25911CJj A05;

    static {
        EnumC25911CJj enumC25911CJj = new EnumC25911CJj("NOT_LOADING", 0);
        A05 = enumC25911CJj;
        EnumC25911CJj enumC25911CJj2 = new EnumC25911CJj("LOADING_STEP_1", 1);
        A02 = enumC25911CJj2;
        EnumC25911CJj enumC25911CJj3 = new EnumC25911CJj("LOADING_STEP_2", 2);
        A03 = enumC25911CJj3;
        EnumC25911CJj enumC25911CJj4 = new EnumC25911CJj("LOADING_STEP_3", 3);
        A04 = enumC25911CJj4;
        EnumC25911CJj[] enumC25911CJjArr = {enumC25911CJj, enumC25911CJj2, enumC25911CJj3, enumC25911CJj4};
        A01 = enumC25911CJjArr;
        A00 = AbstractC269016z.A00(enumC25911CJjArr);
    }

    public EnumC25911CJj(String str, int i) {
    }

    public static EnumC25911CJj valueOf(String str) {
        return (EnumC25911CJj) Enum.valueOf(EnumC25911CJj.class, str);
    }

    public static EnumC25911CJj[] values() {
        return (EnumC25911CJj[]) A01.clone();
    }
}
