package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pdx, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52167Pdx {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52167Pdx[] A01;
    public static final EnumC52167Pdx A02;
    public static final EnumC52167Pdx A03;
    public static final EnumC52167Pdx A04;

    static {
        EnumC52167Pdx enumC52167Pdx = new EnumC52167Pdx("TOO_LATE", 0);
        A03 = enumC52167Pdx;
        EnumC52167Pdx enumC52167Pdx2 = new EnumC52167Pdx("WEAK_REF_RELEASED", 1);
        A04 = enumC52167Pdx2;
        EnumC52167Pdx enumC52167Pdx3 = new EnumC52167Pdx("THREAD_NOT_ALIVE", 2);
        A02 = enumC52167Pdx3;
        EnumC52167Pdx[] enumC52167PdxArr = {enumC52167Pdx, enumC52167Pdx2, enumC52167Pdx3};
        A01 = enumC52167PdxArr;
        A00 = AbstractC269016z.A00(enumC52167PdxArr);
    }

    public EnumC52167Pdx(String str, int i) {
    }

    public static EnumC52167Pdx valueOf(String str) {
        return (EnumC52167Pdx) Enum.valueOf(EnumC52167Pdx.class, str);
    }

    public static EnumC52167Pdx[] values() {
        return (EnumC52167Pdx[]) A01.clone();
    }
}
