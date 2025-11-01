package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CJg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25908CJg {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25908CJg[] A01;
    public static final EnumC25908CJg A02;
    public static final EnumC25908CJg A03;
    public static final EnumC25908CJg A04;

    static {
        EnumC25908CJg enumC25908CJg = new EnumC25908CJg("STARTED", 0);
        A04 = enumC25908CJg;
        EnumC25908CJg enumC25908CJg2 = new EnumC25908CJg("SELECTED", 1);
        A02 = enumC25908CJg2;
        EnumC25908CJg enumC25908CJg3 = new EnumC25908CJg("SKIPPED", 2);
        A03 = enumC25908CJg3;
        EnumC25908CJg[] enumC25908CJgArr = {enumC25908CJg, enumC25908CJg2, enumC25908CJg3};
        A01 = enumC25908CJgArr;
        A00 = AbstractC269016z.A00(enumC25908CJgArr);
    }

    public EnumC25908CJg(String str, int i) {
    }

    public static EnumC25908CJg valueOf(String str) {
        return (EnumC25908CJg) Enum.valueOf(EnumC25908CJg.class, str);
    }

    public static EnumC25908CJg[] values() {
        return (EnumC25908CJg[]) A01.clone();
    }
}
