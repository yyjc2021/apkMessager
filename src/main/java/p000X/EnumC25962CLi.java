package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CLi, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25962CLi {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25962CLi[] A01;
    public static final EnumC25962CLi A02;
    public static final EnumC25962CLi A03;
    public static final EnumC25962CLi A04;

    /* renamed from: id */
    public final long f1146id;
    public final String logTag;
    public final int titleResId;

    static {
        EnumC25962CLi enumC25962CLi = new EnumC25962CLi(0, 2132032728, "NEW", 0L, "new");
        A03 = enumC25962CLi;
        EnumC25962CLi enumC25962CLi2 = new EnumC25962CLi(1, 2132032733, "TODAY", 1L, "today");
        A04 = enumC25962CLi2;
        EnumC25962CLi enumC25962CLi3 = new EnumC25962CLi(2, 2132032722, "EARLIER", 2L, "earlier");
        A02 = enumC25962CLi3;
        EnumC25962CLi[] enumC25962CLiArr = {enumC25962CLi, enumC25962CLi2, enumC25962CLi3};
        A01 = enumC25962CLiArr;
        A00 = AbstractC269016z.A00(enumC25962CLiArr);
    }

    public EnumC25962CLi(int i, int i2, String str, long j, String str2) {
        this.f1146id = j;
        this.titleResId = i2;
        this.logTag = str2;
    }

    public static EnumC25962CLi valueOf(String str) {
        return (EnumC25962CLi) Enum.valueOf(EnumC25962CLi.class, str);
    }

    public static EnumC25962CLi[] values() {
        return (EnumC25962CLi[]) A01.clone();
    }
}
