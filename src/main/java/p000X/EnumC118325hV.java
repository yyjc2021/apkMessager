package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.5hV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC118325hV {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC118325hV[] A01;
    public static final EnumC118325hV A02;
    public static final EnumC118325hV A03;
    public static final EnumC118325hV A04;

    /* renamed from: id */
    public final int f384id;

    static {
        EnumC118325hV enumC118325hV = new EnumC118325hV("TEST", 0, -1);
        A04 = enumC118325hV;
        EnumC118325hV enumC118325hV2 = new EnumC118325hV("ENCRYPTED_BACKUPS", 1, 0);
        A03 = enumC118325hV2;
        EnumC118325hV enumC118325hV3 = new EnumC118325hV("EB_MULTI_USER_OTC", 2, 1);
        A02 = enumC118325hV3;
        EnumC118325hV[] enumC118325hVArr = {enumC118325hV, enumC118325hV2, enumC118325hV3};
        A01 = enumC118325hVArr;
        A00 = AbstractC269016z.A00(enumC118325hVArr);
    }

    public EnumC118325hV(String str, int i, int i2) {
        this.f384id = i2;
    }

    public static EnumC118325hV valueOf(String str) {
        return (EnumC118325hV) Enum.valueOf(EnumC118325hV.class, str);
    }

    public static EnumC118325hV[] values() {
        return (EnumC118325hV[]) A01.clone();
    }
}
