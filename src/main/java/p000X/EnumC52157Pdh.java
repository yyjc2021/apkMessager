package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pdh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52157Pdh {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52157Pdh[] A01;
    public static final EnumC52157Pdh A02;
    public static final EnumC52157Pdh A03;

    static {
        EnumC52157Pdh enumC52157Pdh = new EnumC52157Pdh("DEFAULT", 0);
        A02 = enumC52157Pdh;
        EnumC52157Pdh enumC52157Pdh2 = new EnumC52157Pdh("SCENEX", 1);
        A03 = enumC52157Pdh2;
        EnumC52157Pdh[] enumC52157PdhArr = {enumC52157Pdh, enumC52157Pdh2};
        A01 = enumC52157PdhArr;
        A00 = AbstractC269016z.A00(enumC52157PdhArr);
    }

    public EnumC52157Pdh(String str, int i) {
    }

    public static EnumC52157Pdh valueOf(String str) {
        return (EnumC52157Pdh) Enum.valueOf(EnumC52157Pdh.class, str);
    }

    public static EnumC52157Pdh[] values() {
        return (EnumC52157Pdh[]) A01.clone();
    }
}
