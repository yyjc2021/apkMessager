package p000X;

import kotlin.enums.EnumEntries;
import redex.C$StoreFenceHelper;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9Yb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC198219Yb {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC198219Yb[] A01;
    public static final EnumC198219Yb A02;
    public static final EnumC198219Yb A03;
    public static final EnumC198219Yb A04;
    public final C200399eH imageConfig;
    public final int modeDescriptionId;
    public final int modeId;

    static {
        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A05;
        C200399eH c200399eH = new C200399eH();
        c200399eH.A02 = 100.0f;
        c200399eH.A01 = 100.0f;
        c200399eH.A00 = 0.0f;
        c200399eH.A03 = interfaceC84623wX;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        EnumC198219Yb enumC198219Yb = new EnumC198219Yb(c200399eH, "SIMPLE", 0, 0, 2132033919);
        A04 = enumC198219Yb;
        InterfaceC84623wX interfaceC84623wX2 = InterfaceC84623wX.A01;
        C200399eH c200399eH2 = new C200399eH();
        c200399eH2.A02 = 73.0f;
        c200399eH2.A01 = 93.0f;
        c200399eH2.A00 = 0.0f;
        c200399eH2.A03 = interfaceC84623wX2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        EnumC198219Yb enumC198219Yb2 = new EnumC198219Yb(c200399eH2, "RETRO", 1, 1, 2132033918);
        A03 = enumC198219Yb2;
        C200399eH c200399eH3 = new C200399eH();
        c200399eH3.A02 = 63.0f;
        c200399eH3.A01 = 93.0f;
        c200399eH3.A00 = 10.0f;
        c200399eH3.A03 = interfaceC84623wX2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        EnumC198219Yb enumC198219Yb3 = new EnumC198219Yb(c200399eH3, "MESSAGES", 2, 2, 2132033917);
        A02 = enumC198219Yb3;
        EnumC198219Yb[] enumC198219YbArr = {enumC198219Yb, enumC198219Yb2, enumC198219Yb3};
        A01 = enumC198219YbArr;
        A00 = AbstractC269016z.A00(enumC198219YbArr);
    }

    public EnumC198219Yb(C200399eH c200399eH, String str, int i, int i2, int i3) {
        this.modeId = i2;
        this.modeDescriptionId = i3;
        this.imageConfig = c200399eH;
    }

    public static EnumC198219Yb valueOf(String str) {
        return (EnumC198219Yb) Enum.valueOf(EnumC198219Yb.class, str);
    }

    public static EnumC198219Yb[] values() {
        return (EnumC198219Yb[]) A01.clone();
    }
}
