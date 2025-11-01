package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.STs, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class EnumC56735STs {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC56735STs[] A01;
    public static final EnumC56735STs A02;
    public static final EnumC56735STs A03;

    static {
        EnumC56735STs enumC56735STs = new EnumC56735STs("Vertical", 0);
        A03 = enumC56735STs;
        EnumC56735STs enumC56735STs2 = new EnumC56735STs("Horizontal", 1);
        A02 = enumC56735STs2;
        EnumC56735STs[] enumC56735STsArr = {enumC56735STs, enumC56735STs2};
        A01 = enumC56735STsArr;
        A00 = AbstractC269016z.A00(enumC56735STsArr);
    }

    public EnumC56735STs(String str, int i) {
    }

    public static EnumC56735STs valueOf(String str) {
        return (EnumC56735STs) Enum.valueOf(EnumC56735STs.class, str);
    }

    public static EnumC56735STs[] values() {
        return (EnumC56735STs[]) A01.clone();
    }
}
