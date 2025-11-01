package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.MFk, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class EnumC46557MFk {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC46557MFk[] A01;
    public static final EnumC46557MFk A02;
    public static final EnumC46557MFk A03;

    static {
        EnumC46557MFk enumC46557MFk = new EnumC46557MFk("SUBS", 0);
        A03 = enumC46557MFk;
        EnumC46557MFk enumC46557MFk2 = new EnumC46557MFk("INAPP", 1);
        A02 = enumC46557MFk2;
        EnumC46557MFk[] enumC46557MFkArr = {enumC46557MFk, enumC46557MFk2};
        A01 = enumC46557MFkArr;
        A00 = AbstractC269016z.A00(enumC46557MFkArr);
    }

    public EnumC46557MFk(String str, int i) {
    }

    public static EnumC46557MFk valueOf(String str) {
        return (EnumC46557MFk) Enum.valueOf(EnumC46557MFk.class, str);
    }

    public static EnumC46557MFk[] values() {
        return (EnumC46557MFk[]) A01.clone();
    }
}
