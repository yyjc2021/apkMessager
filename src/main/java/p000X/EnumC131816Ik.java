package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.6Ik, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC131816Ik {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC131816Ik[] A01;
    public static final EnumC131816Ik A02;
    public static final EnumC131816Ik A03;
    public static final EnumC131816Ik A04;

    static {
        EnumC131816Ik enumC131816Ik = new EnumC131816Ik("START", 0);
        A04 = enumC131816Ik;
        EnumC131816Ik enumC131816Ik2 = new EnumC131816Ik("END", 1);
        A03 = enumC131816Ik2;
        EnumC131816Ik enumC131816Ik3 = new EnumC131816Ik("CENTER", 2);
        A02 = enumC131816Ik3;
        EnumC131816Ik[] enumC131816IkArr = {enumC131816Ik, enumC131816Ik2, enumC131816Ik3};
        A01 = enumC131816IkArr;
        A00 = AbstractC269016z.A00(enumC131816IkArr);
    }

    public EnumC131816Ik(String str, int i) {
    }

    public static EnumC131816Ik valueOf(String str) {
        return (EnumC131816Ik) Enum.valueOf(EnumC131816Ik.class, str);
    }

    public static EnumC131816Ik[] values() {
        return (EnumC131816Ik[]) A01.clone();
    }
}
