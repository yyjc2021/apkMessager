package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CLc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25956CLc {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25956CLc[] A01;
    public static final EnumC25956CLc A02;
    public static final EnumC25956CLc A03;
    public static final EnumC25956CLc A04;
    public static final EnumC25956CLc A05;
    public final int buttonId;
    public final int stringResId;

    static {
        EnumC25956CLc enumC25956CLc = new EnumC25956CLc("SELECT_ITEMS", 0, 2, 2132032776);
        A05 = enumC25956CLc;
        EnumC25956CLc enumC25956CLc2 = new EnumC25956CLc("RENAME_ALBUM", 1, 0, 2132021903);
        A03 = enumC25956CLc2;
        EnumC25956CLc enumC25956CLc3 = new EnumC25956CLc("REPORT_ALBUM", 2, 3, 2132031622);
        A04 = enumC25956CLc3;
        EnumC25956CLc enumC25956CLc4 = new EnumC25956CLc("DELETE_ALBUM", 3, 1, 2132021516);
        A02 = enumC25956CLc4;
        EnumC25956CLc[] enumC25956CLcArr = {enumC25956CLc, enumC25956CLc2, enumC25956CLc3, enumC25956CLc4, new EnumC25956CLc("VIEW_TIMELINE", 4, 4, 2132035317)};
        A01 = enumC25956CLcArr;
        A00 = AbstractC269016z.A00(enumC25956CLcArr);
    }

    public EnumC25956CLc(String str, int i, int i2, int i3) {
        this.buttonId = i2;
        this.stringResId = i3;
    }

    public static EnumC25956CLc valueOf(String str) {
        return (EnumC25956CLc) Enum.valueOf(EnumC25956CLc.class, str);
    }

    public static EnumC25956CLc[] values() {
        return (EnumC25956CLc[]) A01.clone();
    }
}
