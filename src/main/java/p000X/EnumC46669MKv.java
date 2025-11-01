package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.MKv, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class EnumC46669MKv implements InterfaceC50449OTe {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC46669MKv[] A01;
    public static final EnumC46669MKv A02;
    public final String type = "caution";

    static {
        EnumC46669MKv enumC46669MKv = new EnumC46669MKv();
        A02 = enumC46669MKv;
        EnumC46669MKv[] enumC46669MKvArr = {enumC46669MKv};
        A01 = enumC46669MKvArr;
        A00 = AbstractC269016z.A00(enumC46669MKvArr);
    }

    public static EnumC46669MKv valueOf(String str) {
        return (EnumC46669MKv) Enum.valueOf(EnumC46669MKv.class, str);
    }

    public static EnumC46669MKv[] values() {
        return (EnumC46669MKv[]) A01.clone();
    }

    @Override // p000X.InterfaceC50449OTe
    public /* bridge */ /* synthetic */ Object getValue() {
        return C24750yX.A04(this.type);
    }
}
