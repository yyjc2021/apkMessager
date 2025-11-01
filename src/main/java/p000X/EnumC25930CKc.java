package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CKc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25930CKc {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25930CKc[] A01;
    public static final EnumC25930CKc A02;
    public final int status = 0;

    static {
        EnumC25930CKc enumC25930CKc = new EnumC25930CKc();
        A02 = enumC25930CKc;
        EnumC25930CKc[] enumC25930CKcArr = {enumC25930CKc};
        A01 = enumC25930CKcArr;
        A00 = AbstractC269016z.A00(enumC25930CKcArr);
    }

    public static EnumC25930CKc valueOf(String str) {
        return (EnumC25930CKc) Enum.valueOf(EnumC25930CKc.class, str);
    }

    public static EnumC25930CKc[] values() {
        return (EnumC25930CKc[]) A01.clone();
    }
}
