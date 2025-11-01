package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.8xR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC190128xR {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC190128xR[] A01;
    public static final EnumC190128xR A02;
    public static final EnumC190128xR A03;
    public static final EnumC190128xR A04;
    public static final EnumC190128xR A05;

    static {
        EnumC190128xR enumC190128xR = new EnumC190128xR("MICROPHONE", 0);
        A03 = enumC190128xR;
        EnumC190128xR enumC190128xR2 = new EnumC190128xR("VIDEO_CAMERA", 1);
        A05 = enumC190128xR2;
        EnumC190128xR enumC190128xR3 = new EnumC190128xR("SPEAKER", 2);
        A04 = enumC190128xR3;
        EnumC190128xR enumC190128xR4 = new EnumC190128xR("END_CALL", 3);
        A02 = enumC190128xR4;
        EnumC190128xR[] enumC190128xRArr = {enumC190128xR, enumC190128xR2, enumC190128xR3, enumC190128xR4};
        A01 = enumC190128xRArr;
        A00 = AbstractC269016z.A00(enumC190128xRArr);
    }

    public EnumC190128xR(String str, int i) {
    }

    public static EnumC190128xR valueOf(String str) {
        return (EnumC190128xR) Enum.valueOf(EnumC190128xR.class, str);
    }

    public static EnumC190128xR[] values() {
        return (EnumC190128xR[]) A01.clone();
    }
}
