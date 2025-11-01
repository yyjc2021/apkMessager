package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IwC, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39867IwC {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39867IwC[] A01;
    public static final EnumC39867IwC A02;
    public static final EnumC39867IwC A03;
    public final EnumC41571rt iconColor;

    static {
        EnumC39867IwC enumC39867IwC = new EnumC39867IwC(EnumC41571rt.A1U, "DEFAULT", 0);
        A02 = enumC39867IwC;
        EnumC39867IwC enumC39867IwC2 = new EnumC39867IwC(EnumC41571rt.A0z, "ERROR", 1);
        A03 = enumC39867IwC2;
        EnumC39867IwC[] enumC39867IwCArr = {enumC39867IwC, enumC39867IwC2};
        A01 = enumC39867IwCArr;
        A00 = AbstractC269016z.A00(enumC39867IwCArr);
    }

    public EnumC39867IwC(EnumC41571rt enumC41571rt, String str, int i) {
        this.iconColor = enumC41571rt;
    }

    public static EnumC39867IwC valueOf(String str) {
        return (EnumC39867IwC) Enum.valueOf(EnumC39867IwC.class, str);
    }

    public static EnumC39867IwC[] values() {
        return (EnumC39867IwC[]) A01.clone();
    }
}
