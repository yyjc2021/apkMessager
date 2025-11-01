package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.STt, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class EnumC56736STt {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC56736STt[] A01;
    public static final EnumC56736STt A02;
    public static final EnumC56736STt A03;

    static {
        EnumC56736STt enumC56736STt = new EnumC56736STt("Min", 0);
        A03 = enumC56736STt;
        EnumC56736STt enumC56736STt2 = new EnumC56736STt("Max", 1);
        A02 = enumC56736STt2;
        EnumC56736STt[] enumC56736STtArr = {enumC56736STt, enumC56736STt2};
        A01 = enumC56736STtArr;
        A00 = AbstractC269016z.A00(enumC56736STtArr);
    }

    public EnumC56736STt(String str, int i) {
    }

    public static EnumC56736STt valueOf(String str) {
        return (EnumC56736STt) Enum.valueOf(EnumC56736STt.class, str);
    }

    public static EnumC56736STt[] values() {
        return (EnumC56736STt[]) A01.clone();
    }
}
