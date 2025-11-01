package p000X;

import com.facebookpay.offsite.models.message.PaymentDetailChangeTypes$Companion;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Hf1, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC36892Hf1 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC36892Hf1[] A01;
    public static final EnumC36892Hf1 A02;
    public static final EnumC36892Hf1 A03;
    public static final EnumC36892Hf1 A04;
    public static final EnumC36892Hf1 A05;
    public static final EnumC36892Hf1 A06;
    public static final EnumC36892Hf1 A07;
    public static final EnumC36892Hf1 A08;
    public static final EnumC36892Hf1 A09;
    public static final EnumC36892Hf1 A0A;
    public static final EnumC36892Hf1 A0B;
    public static final EnumC36892Hf1 A0C;
    public static final EnumC36892Hf1 A0D;
    public static final EnumC36892Hf1 A0E;

    static {
        EnumC36892Hf1 enumC36892Hf1 = new EnumC36892Hf1("TEXT", 0);
        A0C = enumC36892Hf1;
        EnumC36892Hf1 enumC36892Hf12 = new EnumC36892Hf1("NUMBER", 1);
        A08 = enumC36892Hf12;
        EnumC36892Hf1 enumC36892Hf13 = new EnumC36892Hf1(PaymentDetailChangeTypes$Companion.EMAIL, 2);
        A07 = enumC36892Hf13;
        EnumC36892Hf1 enumC36892Hf14 = new EnumC36892Hf1("PHONE", 3);
        A0B = enumC36892Hf14;
        EnumC36892Hf1 enumC36892Hf15 = new EnumC36892Hf1("PASSWORD", 4);
        A0A = enumC36892Hf15;
        EnumC36892Hf1 enumC36892Hf16 = new EnumC36892Hf1("PASSCODE", 5);
        A09 = enumC36892Hf16;
        EnumC36892Hf1 enumC36892Hf17 = new EnumC36892Hf1("AMOUNT", 6);
        A02 = enumC36892Hf17;
        EnumC36892Hf1 enumC36892Hf18 = new EnumC36892Hf1("DATE", 7);
        A06 = enumC36892Hf18;
        EnumC36892Hf1 enumC36892Hf19 = new EnumC36892Hf1("CAP_WORDS", 8);
        A05 = enumC36892Hf19;
        EnumC36892Hf1 enumC36892Hf110 = new EnumC36892Hf1("CAP_SENTENCES", 9);
        A04 = enumC36892Hf110;
        EnumC36892Hf1 enumC36892Hf111 = new EnumC36892Hf1("CAP_LETTERS", 10);
        A03 = enumC36892Hf111;
        EnumC36892Hf1 enumC36892Hf112 = new EnumC36892Hf1("TEXT_NO_SUGGESTIONS", 11);
        A0D = enumC36892Hf112;
        EnumC36892Hf1 enumC36892Hf113 = new EnumC36892Hf1("URL", 12);
        A0E = enumC36892Hf113;
        EnumC36892Hf1[] enumC36892Hf1Arr = {enumC36892Hf1, enumC36892Hf12, enumC36892Hf13, enumC36892Hf14, enumC36892Hf15, enumC36892Hf16, enumC36892Hf17, enumC36892Hf18, enumC36892Hf19, enumC36892Hf110, enumC36892Hf111, enumC36892Hf112, enumC36892Hf113};
        A01 = enumC36892Hf1Arr;
        A00 = AbstractC269016z.A00(enumC36892Hf1Arr);
    }

    public EnumC36892Hf1(String str, int i) {
    }

    public static EnumC36892Hf1 valueOf(String str) {
        return (EnumC36892Hf1) Enum.valueOf(EnumC36892Hf1.class, str);
    }

    public static EnumC36892Hf1[] values() {
        return (EnumC36892Hf1[]) A01.clone();
    }

    public final int A00() {
        switch (ordinal()) {
            case 0:
                return 131073;
            case 1:
                return 2;
            case 2:
                return 33;
            case 3:
                return 3;
            case 4:
                return 129;
            case 5:
                return 18;
            case 6:
                return 12290;
            case 7:
                return 20;
            case 8:
                return 139265;
            case 9:
                return 180225;
            case 10:
                return 135169;
            case 11:
                return 655361;
            case 12:
                return 17;
            default:
                throw C18N.A16();
        }
    }
}
