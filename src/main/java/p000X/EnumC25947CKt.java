package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CKt, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25947CKt {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25947CKt[] A01;
    public static final EnumC25947CKt A02;
    public static final EnumC25947CKt A03;
    public final int labelId;

    static {
        EnumC25947CKt enumC25947CKt = new EnumC25947CKt("LARGEST", 0, 2132025385);
        A02 = enumC25947CKt;
        EnumC25947CKt enumC25947CKt2 = new EnumC25947CKt("NEWEST", 1, 2132025386);
        A03 = enumC25947CKt2;
        EnumC25947CKt[] enumC25947CKtArr = {enumC25947CKt, enumC25947CKt2, new EnumC25947CKt("OLDEST", 2, 2132025387)};
        A01 = enumC25947CKtArr;
        A00 = AbstractC269016z.A00(enumC25947CKtArr);
    }

    public EnumC25947CKt(String str, int i, int i2) {
        this.labelId = i2;
    }

    public static EnumC25947CKt valueOf(String str) {
        return (EnumC25947CKt) Enum.valueOf(EnumC25947CKt.class, str);
    }

    public static EnumC25947CKt[] values() {
        return (EnumC25947CKt[]) A01.clone();
    }
}
