package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CKr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25945CKr {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25945CKr[] A01;
    public static final EnumC25945CKr A02;
    public static final EnumC25945CKr A03;
    public final U9Q iconColor;

    static {
        EnumC25945CKr enumC25945CKr = new EnumC25945CKr(EnumC45781zm.A0J, "DRAWER_ICON_PRIMARY_FILL", 0);
        A03 = enumC25945CKr;
        EnumC25945CKr enumC25945CKr2 = new EnumC25945CKr(EnumC45781zm.A0G, "DRAWER_ICON_INACTIVE_FILL", 1);
        A02 = enumC25945CKr2;
        EnumC25945CKr[] enumC25945CKrArr = {enumC25945CKr, enumC25945CKr2};
        A01 = enumC25945CKrArr;
        A00 = AbstractC269016z.A00(enumC25945CKrArr);
    }

    public EnumC25945CKr(U9Q u9q, String str, int i) {
        this.iconColor = u9q;
    }

    public static EnumC25945CKr valueOf(String str) {
        return (EnumC25945CKr) Enum.valueOf(EnumC25945CKr.class, str);
    }

    public static EnumC25945CKr[] values() {
        return (EnumC25945CKr[]) A01.clone();
    }
}
