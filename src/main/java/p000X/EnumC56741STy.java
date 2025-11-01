package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.STy, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class EnumC56741STy {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC56741STy[] A01;
    public static final EnumC56741STy A02;
    public static final EnumC56741STy A03;

    static {
        EnumC56741STy enumC56741STy = new EnumC56741STy("SPROUT", 0);
        A03 = enumC56741STy;
        EnumC56741STy enumC56741STy2 = new EnumC56741STy("IMPLICIT", 1);
        A02 = enumC56741STy2;
        EnumC56741STy[] enumC56741STyArr = {enumC56741STy, enumC56741STy2, new EnumC56741STy("EXPLICIT", 2)};
        A01 = enumC56741STyArr;
        A00 = AbstractC269016z.A00(enumC56741STyArr);
    }

    public EnumC56741STy(String str, int i) {
    }

    public static EnumC56741STy valueOf(String str) {
        return (EnumC56741STy) Enum.valueOf(EnumC56741STy.class, str);
    }

    public static EnumC56741STy[] values() {
        return (EnumC56741STy[]) A01.clone();
    }
}
