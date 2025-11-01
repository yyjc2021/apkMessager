package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CKh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25935CKh {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25935CKh[] A01;
    public static final EnumC25935CKh A02;
    public static final EnumC25935CKh A03;
    public final int status;

    static {
        EnumC25935CKh enumC25935CKh = new EnumC25935CKh("TIMESTAMP_UPDATED", 0, 0);
        A02 = enumC25935CKh;
        EnumC25935CKh enumC25935CKh2 = new EnumC25935CKh("VALIDATE_RECOVERY_CODE_FAILED", 1, 1);
        A03 = enumC25935CKh2;
        EnumC25935CKh[] enumC25935CKhArr = {enumC25935CKh, enumC25935CKh2};
        A01 = enumC25935CKhArr;
        A00 = AbstractC269016z.A00(enumC25935CKhArr);
    }

    public EnumC25935CKh(String str, int i, int i2) {
        this.status = i2;
    }

    public static EnumC25935CKh valueOf(String str) {
        return (EnumC25935CKh) Enum.valueOf(EnumC25935CKh.class, str);
    }

    public static EnumC25935CKh[] values() {
        return (EnumC25935CKh[]) A01.clone();
    }
}
