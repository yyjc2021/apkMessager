package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CKn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25941CKn {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25941CKn[] A01;
    public static final EnumC25941CKn A02;
    public static final EnumC25941CKn A03;
    public final String value;

    static {
        EnumC25941CKn enumC25941CKn = new EnumC25941CKn("Setup", 0, "Setup");
        A03 = enumC25941CKn;
        EnumC25941CKn enumC25941CKn2 = new EnumC25941CKn("Restore", 1, "Restore");
        A02 = enumC25941CKn2;
        EnumC25941CKn[] enumC25941CKnArr = {enumC25941CKn, enumC25941CKn2};
        A01 = enumC25941CKnArr;
        A00 = AbstractC269016z.A00(enumC25941CKnArr);
    }

    public EnumC25941CKn(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumC25941CKn valueOf(String str) {
        return (EnumC25941CKn) Enum.valueOf(EnumC25941CKn.class, str);
    }

    public static EnumC25941CKn[] values() {
        return (EnumC25941CKn[]) A01.clone();
    }
}
