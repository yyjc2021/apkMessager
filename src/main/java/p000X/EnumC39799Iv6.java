package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iv6, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39799Iv6 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39799Iv6[] A01;
    public static final EnumC39799Iv6 A02;
    public static final EnumC39799Iv6 A03;
    public static final EnumC39799Iv6 A04;
    public static final EnumC39799Iv6 A05;

    static {
        EnumC39799Iv6 enumC39799Iv6 = new EnumC39799Iv6("HIDDEN", 0);
        A02 = enumC39799Iv6;
        EnumC39799Iv6 enumC39799Iv62 = new EnumC39799Iv6("OVERLAY_EDITS_ABSENT", 1);
        A03 = enumC39799Iv62;
        EnumC39799Iv6 enumC39799Iv63 = new EnumC39799Iv6("OVERLAY_EDITS_PRESENT", 2);
        A04 = enumC39799Iv63;
        EnumC39799Iv6 enumC39799Iv64 = new EnumC39799Iv6("OVERLAY_VISIBLE_FULL", 3);
        A05 = enumC39799Iv64;
        EnumC39799Iv6[] enumC39799Iv6Arr = {enumC39799Iv6, enumC39799Iv62, enumC39799Iv63, enumC39799Iv64};
        A01 = enumC39799Iv6Arr;
        A00 = AbstractC269016z.A00(enumC39799Iv6Arr);
    }

    public EnumC39799Iv6(String str, int i) {
    }

    public static EnumC39799Iv6 valueOf(String str) {
        return (EnumC39799Iv6) Enum.valueOf(EnumC39799Iv6.class, str);
    }

    public static EnumC39799Iv6[] values() {
        return (EnumC39799Iv6[]) A01.clone();
    }
}
