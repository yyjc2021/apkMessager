package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.MHf, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class EnumC46597MHf {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC46597MHf[] A01;
    public static final EnumC46597MHf A02;
    public static final EnumC46597MHf A03;
    public static final EnumC46597MHf A04;
    public static final EnumC46597MHf A05;
    public static final EnumC46597MHf A06;
    public static final EnumC46597MHf A07;
    public static final EnumC46597MHf A08;
    public static final EnumC46597MHf A09;
    public final String key;

    static {
        EnumC46597MHf enumC46597MHf = new EnumC46597MHf("FACE_NOT_VISIBLE", 0, "face_not_visible");
        A07 = enumC46597MHf;
        EnumC46597MHf enumC46597MHf2 = new EnumC46597MHf("FACE_NOT_CENTERED", 1, "face_not_centered");
        A06 = enumC46597MHf2;
        EnumC46597MHf enumC46597MHf3 = new EnumC46597MHf("EYES_CLOSED", 2, "eyes_closed");
        A05 = enumC46597MHf3;
        EnumC46597MHf enumC46597MHf4 = new EnumC46597MHf("FACE_UP", 3, "face_up");
        A08 = enumC46597MHf4;
        EnumC46597MHf enumC46597MHf5 = new EnumC46597MHf("HOLD_STILL", 4, "hold_still");
        A09 = enumC46597MHf5;
        EnumC46597MHf enumC46597MHf6 = new EnumC46597MHf("AUTOGEN_READY", 5, "autogen_ready");
        A04 = enumC46597MHf6;
        EnumC46597MHf enumC46597MHf7 = new EnumC46597MHf("AUTOGEN_FINISHED", 6, "autogen_finished");
        A03 = enumC46597MHf7;
        EnumC46597MHf enumC46597MHf8 = new EnumC46597MHf("AUTOGEN_ALIGNED", 7, "autogen_aligned");
        A02 = enumC46597MHf8;
        EnumC46597MHf[] enumC46597MHfArr = {enumC46597MHf, enumC46597MHf2, enumC46597MHf3, enumC46597MHf4, enumC46597MHf5, enumC46597MHf6, enumC46597MHf7, enumC46597MHf8};
        A01 = enumC46597MHfArr;
        A00 = AbstractC269016z.A00(enumC46597MHfArr);
    }

    public EnumC46597MHf(String str, int i, String str2) {
        this.key = str2;
    }

    public static EnumC46597MHf valueOf(String str) {
        return (EnumC46597MHf) Enum.valueOf(EnumC46597MHf.class, str);
    }

    public static EnumC46597MHf[] values() {
        return (EnumC46597MHf[]) A01.clone();
    }
}
