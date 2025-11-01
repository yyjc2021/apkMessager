package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.MKy, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class EnumC46672MKy implements InterfaceC50449OTe {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC46672MKy[] A01;
    public static final EnumC46672MKy A02;
    public static final EnumC46672MKy A03;
    public final String type;

    static {
        EnumC46672MKy enumC46672MKy = new EnumC46672MKy("dismiss", 0, "dismiss");
        A02 = enumC46672MKy;
        EnumC46672MKy enumC46672MKy2 = new EnumC46672MKy("link", 1, "link");
        A03 = enumC46672MKy2;
        EnumC46672MKy[] enumC46672MKyArr = {enumC46672MKy, enumC46672MKy2, new EnumC46672MKy("contact_us", 2, "contact_us")};
        A01 = enumC46672MKyArr;
        A00 = AbstractC269016z.A00(enumC46672MKyArr);
    }

    public EnumC46672MKy(String str, int i, String str2) {
        this.type = str2;
    }

    public static EnumC46672MKy valueOf(String str) {
        return (EnumC46672MKy) Enum.valueOf(EnumC46672MKy.class, str);
    }

    public static EnumC46672MKy[] values() {
        return (EnumC46672MKy[]) A01.clone();
    }

    @Override // p000X.InterfaceC50449OTe
    public /* bridge */ /* synthetic */ Object getValue() {
        return C24750yX.A04(this.type);
    }
}
