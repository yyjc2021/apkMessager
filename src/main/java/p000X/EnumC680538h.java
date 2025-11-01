package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.38h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC680538h {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC680538h[] A01;
    public static final EnumC680538h A02;
    public static final EnumC680538h A03;
    public static final EnumC680538h A04;
    public static final EnumC680538h A05;

    static {
        EnumC680538h enumC680538h = new EnumC680538h("GOOGLE_PLAY", 0);
        A02 = enumC680538h;
        EnumC680538h enumC680538h2 = new EnumC680538h("OXYGEN_INSTALLER", 1);
        A03 = enumC680538h2;
        EnumC680538h enumC680538h3 = new EnumC680538h("OXYGEN_SCHEDULER", 2);
        A04 = enumC680538h3;
        EnumC680538h enumC680538h4 = new EnumC680538h("SIDELOAD", 3);
        A05 = enumC680538h4;
        EnumC680538h[] enumC680538hArr = {enumC680538h, enumC680538h2, enumC680538h3, enumC680538h4};
        A01 = enumC680538hArr;
        A00 = AbstractC269016z.A00(enumC680538hArr);
    }

    public EnumC680538h(String str, int i) {
    }

    public static EnumC680538h valueOf(String str) {
        return (EnumC680538h) Enum.valueOf(EnumC680538h.class, str);
    }

    public static EnumC680538h[] values() {
        return (EnumC680538h[]) A01.clone();
    }
}
