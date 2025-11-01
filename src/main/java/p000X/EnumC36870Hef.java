package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Hef, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC36870Hef {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC36870Hef[] A01;
    public static final EnumC36870Hef A02;
    public static final EnumC36870Hef A03;

    static {
        EnumC36870Hef enumC36870Hef = new EnumC36870Hef("CIRCLE", 0);
        A02 = enumC36870Hef;
        EnumC36870Hef enumC36870Hef2 = new EnumC36870Hef("RECTANGLE", 1);
        A03 = enumC36870Hef2;
        EnumC36870Hef[] enumC36870HefArr = {enumC36870Hef, enumC36870Hef2};
        A01 = enumC36870HefArr;
        A00 = AbstractC269016z.A00(enumC36870HefArr);
    }

    public EnumC36870Hef(String str, int i) {
    }

    public static EnumC36870Hef valueOf(String str) {
        return (EnumC36870Hef) Enum.valueOf(EnumC36870Hef.class, str);
    }

    public static EnumC36870Hef[] values() {
        return (EnumC36870Hef[]) A01.clone();
    }
}
