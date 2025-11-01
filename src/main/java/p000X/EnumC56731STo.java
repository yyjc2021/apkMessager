package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.STo, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class EnumC56731STo {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC56731STo[] A01;
    public static final EnumC56731STo A02;

    static {
        EnumC56731STo enumC56731STo = new EnumC56731STo("AI_CAPTION", 0);
        A02 = enumC56731STo;
        EnumC56731STo[] enumC56731SToArr = {enumC56731STo, new EnumC56731STo("AI_REWRITE", 1)};
        A01 = enumC56731SToArr;
        A00 = AbstractC269016z.A00(enumC56731SToArr);
    }

    public EnumC56731STo(String str, int i) {
    }

    public static EnumC56731STo valueOf(String str) {
        return (EnumC56731STo) Enum.valueOf(EnumC56731STo.class, str);
    }

    public static EnumC56731STo[] values() {
        return (EnumC56731STo[]) A01.clone();
    }
}
