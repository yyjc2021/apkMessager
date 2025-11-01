package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CIy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25900CIy {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25900CIy[] A01;
    public static final EnumC25900CIy A02;
    public static final EnumC25900CIy A03;

    static {
        EnumC25900CIy enumC25900CIy = new EnumC25900CIy("MAIN_VIEW", 0);
        A03 = enumC25900CIy;
        EnumC25900CIy enumC25900CIy2 = new EnumC25900CIy("END_OF_FEED", 1);
        A02 = enumC25900CIy2;
        EnumC25900CIy[] enumC25900CIyArr = {enumC25900CIy, enumC25900CIy2, new EnumC25900CIy("NULL_STATE", 2)};
        A01 = enumC25900CIyArr;
        A00 = AbstractC269016z.A00(enumC25900CIyArr);
    }

    public EnumC25900CIy(String str, int i) {
    }

    public static EnumC25900CIy valueOf(String str) {
        return (EnumC25900CIy) Enum.valueOf(EnumC25900CIy.class, str);
    }

    public static EnumC25900CIy[] values() {
        return (EnumC25900CIy[]) A01.clone();
    }
}
