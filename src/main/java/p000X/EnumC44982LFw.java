package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.LFw, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class EnumC44982LFw {
    public static final EnumC44982LFw[] A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC44982LFw[] A02;
    public static final EnumC44982LFw A03;
    public static final EnumC44982LFw A04;
    public static final EnumC44982LFw A05;
    public static final EnumC44982LFw A06;
    public static final EnumC44982LFw A07;
    public static final EnumC44982LFw A08;
    public static final EnumC44982LFw A09;
    public static final EnumC44982LFw A0A;
    public final boolean fullScreenStyle;
    public final String value;
    public final boolean wrapsContent;

    static {
        EnumC44982LFw enumC44982LFw = new EnumC44982LFw("FULL_SHEET", "full_sheet", 0, false, false);
        A08 = enumC44982LFw;
        EnumC44982LFw enumC44982LFw2 = new EnumC44982LFw("HALF_SHEET", "half_sheet", 1, false, false);
        A09 = enumC44982LFw2;
        EnumC44982LFw enumC44982LFw3 = new EnumC44982LFw("AUTO_SHEET", "auto_sheet", 2, false, false);
        A03 = enumC44982LFw3;
        EnumC44982LFw enumC44982LFw4 = new EnumC44982LFw("EXPANDABLE_AUTO_SHEET", "expandable_auto_sheet", 3, false, false);
        A04 = enumC44982LFw4;
        EnumC44982LFw enumC44982LFw5 = new EnumC44982LFw("FULL_SCREEN", "full_screen", 4, false, true);
        A06 = enumC44982LFw5;
        EnumC44982LFw enumC44982LFw6 = new EnumC44982LFw("FULL_SCREEN_STYLE_SHEET", "full_screen_style_sheet", 5, false, true);
        A07 = enumC44982LFw6;
        EnumC44982LFw enumC44982LFw7 = new EnumC44982LFw("FLEXIBLE_SHEET", "flexible_sheet", 6, true, false);
        A05 = enumC44982LFw7;
        EnumC44982LFw enumC44982LFw8 = new EnumC44982LFw("HALF_SHEET_WITH_UNDERLAY", "half_sheet_with_underlay", 7, false, false);
        A0A = enumC44982LFw8;
        EnumC44982LFw[] enumC44982LFwArr = {enumC44982LFw, enumC44982LFw2, enumC44982LFw3, enumC44982LFw4, enumC44982LFw5, enumC44982LFw6, enumC44982LFw7, enumC44982LFw8, new EnumC44982LFw("WRAP_CONTENT_SHEET", "wrap_content_sheet", 8, true, false)};
        A02 = enumC44982LFwArr;
        C268916y c268916yA00 = AbstractC269016z.A00(enumC44982LFwArr);
        A01 = c268916yA00;
        A00 = (EnumC44982LFw[]) c268916yA00.toArray(new EnumC44982LFw[0]);
    }

    public EnumC44982LFw(String str, String str2, int i, boolean z, boolean z2) {
        this.value = str2;
        this.wrapsContent = z;
        this.fullScreenStyle = z2;
    }

    public static EnumC44982LFw valueOf(String str) {
        return (EnumC44982LFw) Enum.valueOf(EnumC44982LFw.class, str);
    }

    public static EnumC44982LFw[] values() {
        return (EnumC44982LFw[]) A02.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
