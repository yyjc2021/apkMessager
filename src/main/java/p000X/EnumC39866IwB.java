package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IwB, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39866IwB {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39866IwB[] A01;
    public static final EnumC39866IwB A02;
    public static final EnumC39866IwB A03;
    public final EnumC41571rt usageColor;

    static {
        EnumC39866IwB enumC39866IwB = new EnumC39866IwB(EnumC41571rt.A20, "DEFAULT", 0);
        A02 = enumC39866IwB;
        EnumC39866IwB enumC39866IwB2 = new EnumC39866IwB(EnumC41571rt.A22, "MEDIA", 1);
        A03 = enumC39866IwB2;
        EnumC39866IwB[] enumC39866IwBArr = {enumC39866IwB, enumC39866IwB2};
        A01 = enumC39866IwBArr;
        A00 = AbstractC269016z.A00(enumC39866IwBArr);
    }

    public EnumC39866IwB(EnumC41571rt enumC41571rt, String str, int i) {
        this.usageColor = enumC41571rt;
    }

    public static EnumC39866IwB valueOf(String str) {
        return (EnumC39866IwB) Enum.valueOf(EnumC39866IwB.class, str);
    }

    public static EnumC39866IwB[] values() {
        return (EnumC39866IwB[]) A01.clone();
    }
}
