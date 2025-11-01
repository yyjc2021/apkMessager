package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.5Sn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC113165Sn {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC113165Sn[] A01;
    public static final EnumC113165Sn A02;
    public static final EnumC113165Sn A03;
    public static final EnumC113165Sn A04;
    public static final EnumC113165Sn A05;
    public final int value;

    static {
        EnumC113165Sn enumC113165Sn = new EnumC113165Sn("RESTORED", 0, 0);
        A03 = enumC113165Sn;
        EnumC113165Sn enumC113165Sn2 = new EnumC113165Sn("TAKEN_DOWN_BY_META", 1, 1);
        A05 = enumC113165Sn2;
        EnumC113165Sn enumC113165Sn3 = new EnumC113165Sn("TAKEN_DOWN_BY_ADMIN", 2, 2);
        A04 = enumC113165Sn3;
        EnumC113165Sn enumC113165Sn4 = new EnumC113165Sn("GEO_BLOCKED", 3, 3);
        A02 = enumC113165Sn4;
        EnumC113165Sn[] enumC113165SnArr = {enumC113165Sn, enumC113165Sn2, enumC113165Sn3, enumC113165Sn4, new EnumC113165Sn("MESSENGER_KID_PARENT_UNSENT", 4, 4)};
        A01 = enumC113165SnArr;
        A00 = AbstractC269016z.A00(enumC113165SnArr);
    }

    public EnumC113165Sn(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumC113165Sn valueOf(String str) {
        return (EnumC113165Sn) Enum.valueOf(EnumC113165Sn.class, str);
    }

    public static EnumC113165Sn[] values() {
        return (EnumC113165Sn[]) A01.clone();
    }
}
