package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2Ho, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC49872Ho implements InterfaceC879647w {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC49872Ho[] A01;
    public static final EnumC49872Ho A02;
    public final String value;

    static {
        EnumC49872Ho enumC49872Ho = new EnumC49872Ho("ROBOTO", 0, "sans-serif");
        A02 = enumC49872Ho;
        EnumC49872Ho[] enumC49872HoArr = {enumC49872Ho, new EnumC49872Ho("OPTIMISTIC_DISPLAY", 1, "Optimistic Display App")};
        A01 = enumC49872HoArr;
        A00 = AbstractC269016z.A00(enumC49872HoArr);
    }

    public EnumC49872Ho(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumC49872Ho valueOf(String str) {
        return (EnumC49872Ho) Enum.valueOf(EnumC49872Ho.class, str);
    }

    public static EnumC49872Ho[] values() {
        return (EnumC49872Ho[]) A01.clone();
    }

    @Override // p000X.InterfaceC879647w
    public String getValue() {
        return this.value;
    }
}
