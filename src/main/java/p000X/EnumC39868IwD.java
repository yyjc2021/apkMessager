package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IwD, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39868IwD {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39868IwD[] A01;
    public static final EnumC39868IwD A02;
    public static final EnumC39868IwD A03;
    public final EnumC41571rt backgroundColor;

    static {
        EnumC39868IwD enumC39868IwD = new EnumC39868IwD(EnumC41571rt.A0f, "ON_SURFACE", 0);
        A03 = enumC39868IwD;
        EnumC39868IwD enumC39868IwD2 = new EnumC39868IwD(EnumC41571rt.A0h, "ON_MEDIA", 1);
        A02 = enumC39868IwD2;
        EnumC39868IwD[] enumC39868IwDArr = {enumC39868IwD, enumC39868IwD2, new EnumC39868IwD(EnumC41571rt.A0g, "ON_COLOR", 2)};
        A01 = enumC39868IwDArr;
        A00 = AbstractC269016z.A00(enumC39868IwDArr);
    }

    public EnumC39868IwD(EnumC41571rt enumC41571rt, String str, int i) {
        this.backgroundColor = enumC41571rt;
    }

    public static EnumC39868IwD valueOf(String str) {
        return (EnumC39868IwD) Enum.valueOf(EnumC39868IwD.class, str);
    }

    public static EnumC39868IwD[] values() {
        return (EnumC39868IwD[]) A01.clone();
    }
}
