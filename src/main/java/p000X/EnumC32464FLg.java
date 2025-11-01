package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FLg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32464FLg {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32464FLg[] A01;
    public static final EnumC32464FLg A02;
    public final EnumC1080255i badgingType;
    public final String tag = "PagesComposerShortcuts";
    public final String taskKey = "pages_composer_shortcuts";

    static {
        EnumC32464FLg enumC32464FLg = new EnumC32464FLg(EnumC1080255i.A09);
        A02 = enumC32464FLg;
        EnumC32464FLg[] enumC32464FLgArr = {enumC32464FLg};
        A01 = enumC32464FLgArr;
        A00 = AbstractC269016z.A00(enumC32464FLgArr);
    }

    public EnumC32464FLg(EnumC1080255i enumC1080255i) {
        this.badgingType = enumC1080255i;
    }

    public static EnumC32464FLg valueOf(String str) {
        return (EnumC32464FLg) Enum.valueOf(EnumC32464FLg.class, str);
    }

    public static EnumC32464FLg[] values() {
        return (EnumC32464FLg[]) A01.clone();
    }
}
