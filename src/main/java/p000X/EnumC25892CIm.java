package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CIm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25892CIm {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25892CIm[] A01;
    public static final EnumC25892CIm A02;
    public static final EnumC25892CIm A03;

    static {
        EnumC25892CIm enumC25892CIm = new EnumC25892CIm("SUCCESS", 0);
        A03 = enumC25892CIm;
        EnumC25892CIm enumC25892CIm2 = new EnumC25892CIm("FAIL", 1);
        A02 = enumC25892CIm2;
        EnumC25892CIm[] enumC25892CImArr = {enumC25892CIm, enumC25892CIm2};
        A01 = enumC25892CImArr;
        A00 = AbstractC269016z.A00(enumC25892CImArr);
    }

    public EnumC25892CIm(String str, int i) {
    }

    public static EnumC25892CIm valueOf(String str) {
        return (EnumC25892CIm) Enum.valueOf(EnumC25892CIm.class, str);
    }

    public static EnumC25892CIm[] values() {
        return (EnumC25892CIm[]) A01.clone();
    }
}
