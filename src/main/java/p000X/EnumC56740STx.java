package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.STx, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class EnumC56740STx {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC56740STx[] A01;
    public static final EnumC56740STx A02;
    public static final EnumC56740STx A03;

    static {
        EnumC56740STx enumC56740STx = new EnumC56740STx("TRIBUTE", 0);
        A03 = enumC56740STx;
        EnumC56740STx enumC56740STx2 = new EnumC56740STx("PINNED_POST", 1);
        A02 = enumC56740STx2;
        EnumC56740STx[] enumC56740STxArr = {enumC56740STx, enumC56740STx2};
        A01 = enumC56740STxArr;
        A00 = AbstractC269016z.A00(enumC56740STxArr);
    }

    public EnumC56740STx(String str, int i) {
    }

    public static EnumC56740STx valueOf(String str) {
        return (EnumC56740STx) Enum.valueOf(EnumC56740STx.class, str);
    }

    public static EnumC56740STx[] values() {
        return (EnumC56740STx[]) A01.clone();
    }
}
