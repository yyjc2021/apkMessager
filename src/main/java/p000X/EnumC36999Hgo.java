package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Hgo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC36999Hgo implements InterfaceC879647w {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC36999Hgo[] A01;
    public static final EnumC36999Hgo A02;
    public static final EnumC36999Hgo A03;
    public static final EnumC36999Hgo A04;
    public static final EnumC36999Hgo A05;
    public static final EnumC36999Hgo A06;
    public static final EnumC36999Hgo A07;
    public static final EnumC36999Hgo A08;
    public static final EnumC36999Hgo A09;
    public static final EnumC36999Hgo A0A;
    public static final EnumC36999Hgo A0B;
    public final String value;

    static {
        EnumC36999Hgo enumC36999Hgo = new EnumC36999Hgo("OPTIMISTIC_DISPLAY_APP", 0, "Optimistic Display App");
        A02 = enumC36999Hgo;
        EnumC36999Hgo enumC36999Hgo2 = new EnumC36999Hgo("OPTIMISTIC_DISPLAY_APP_MEDIUM", 1, "Optimistic Display App Medium");
        A03 = enumC36999Hgo2;
        EnumC36999Hgo enumC36999Hgo3 = new EnumC36999Hgo("OPTIMISTIC_TEXT_APP", 2, "Optimistic Text App Regular");
        A04 = enumC36999Hgo3;
        EnumC36999Hgo enumC36999Hgo4 = new EnumC36999Hgo("OPTIMISTIC_TEXT_APP_REGULAR", 3, "Optimistic Text App Regular");
        A07 = enumC36999Hgo4;
        EnumC36999Hgo enumC36999Hgo5 = new EnumC36999Hgo("OPTIMISTIC_TEXT_APP_MEDIUM", 4, "Optimistic Text App Medium");
        A06 = enumC36999Hgo5;
        EnumC36999Hgo enumC36999Hgo6 = new EnumC36999Hgo("OPTIMISTIC_TEXT_APP_BOLD", 5, "Optimistic Text App Bold");
        A05 = enumC36999Hgo6;
        EnumC36999Hgo enumC36999Hgo7 = new EnumC36999Hgo("OPTIMISTIC_VF_APP_LITE", 6, "Optimistic VF App Lite");
        A08 = enumC36999Hgo7;
        EnumC36999Hgo enumC36999Hgo8 = new EnumC36999Hgo("SANS_SERIF", 7, "sans-serif");
        A0A = enumC36999Hgo8;
        EnumC36999Hgo enumC36999Hgo9 = new EnumC36999Hgo("SANS_SERIF_MEDIUM", 8, "sans-serif-medium");
        A0B = enumC36999Hgo9;
        EnumC36999Hgo enumC36999Hgo10 = new EnumC36999Hgo("ROBOTO_MONO_REGULAR", 9, "Roboto Mono Regular");
        A09 = enumC36999Hgo10;
        EnumC36999Hgo[] enumC36999HgoArr = {enumC36999Hgo, enumC36999Hgo2, enumC36999Hgo3, enumC36999Hgo4, enumC36999Hgo5, enumC36999Hgo6, enumC36999Hgo7, enumC36999Hgo8, enumC36999Hgo9, enumC36999Hgo10};
        A01 = enumC36999HgoArr;
        A00 = AbstractC269016z.A00(enumC36999HgoArr);
    }

    public EnumC36999Hgo(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumC36999Hgo valueOf(String str) {
        return (EnumC36999Hgo) Enum.valueOf(EnumC36999Hgo.class, str);
    }

    public static EnumC36999Hgo[] values() {
        return (EnumC36999Hgo[]) A01.clone();
    }

    @Override // p000X.InterfaceC879647w
    public String getValue() {
        return this.value;
    }
}
