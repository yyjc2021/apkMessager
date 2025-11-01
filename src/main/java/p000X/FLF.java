package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FLF {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FLF[] A01;
    public static final FLF A02;
    public static final FLF A03;
    public static final FLF A04;
    public static final FLF A05;
    public static final FLF A06;
    public static final FLF A07;
    public static final FLF A08;
    public static final FLF A09;
    public static final FLF A0A;
    public static final FLF A0B;
    public static final FLF A0C;
    public static final FLF A0D;
    public static final FLF A0E;
    public static final FLF A0F;
    public static final FLF A0G;
    public static final FLF A0H;
    public static final FLF A0I;
    public static final FLF A0J;
    public static final FLF A0K;
    public static final FLF A0L;
    public static final FLF A0M;
    public static final FLF A0N;
    public static final FLF A0O;
    public static final FLF A0P;
    public static final FLF A0Q;

    static {
        FLF flf = new FLF(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0);
        A0M = flf;
        FLF flf2 = new FLF("MUTE", 1);
        A0C = flf2;
        FLF flf3 = new FLF("IGNORE", 2);
        A08 = flf3;
        FLF flf4 = new FLF("BLOCK", 3);
        A03 = flf4;
        FLF flf5 = new FLF("ENCRYPTED_BLOCK", 4);
        A05 = flf5;
        FLF flf6 = new FLF("REPORT", 5);
        A0G = flf6;
        FLF flf7 = new FLF("ENCRYPTED_REPORT", 6);
        A07 = flf7;
        FLF flf8 = new FLF("LEAVE_GROUP", 7);
        A0B = flf8;
        FLF flf9 = new FLF("LEAVE_ENCRYPTED_GROUP", 8);
        A0A = flf9;
        FLF flf10 = new FLF("MUTE_STORY", 9);
        A0D = flf10;
        FLF flf11 = new FLF("REDIRECT", 10);
        A0E = flf11;
        FLF flf12 = new FLF("REPORT_MESSAGES", 11);
        A0J = flf12;
        FLF flf13 = new FLF("VIEW_COMMUNITY_STANDARDS", 12);
        A0O = flf13;
        FLF flf14 = new FLF("WAIST_REDIRECT", 13);
        A0Q = flf14;
        FLF flf15 = new FLF("REDIRECT_ADS_PREFERENCES", 14);
        A0F = flf15;
        FLF flf16 = new FLF("VIEW_ADS_REDIRECT", 15);
        A0N = flf16;
        FLF flf17 = new FLF("REPORT_AD_IP_VIOLATION", 16);
        A0H = flf17;
        FLF flf18 = new FLF("AD_ARCHIVE_REDIRECT", 17);
        A02 = flf18;
        FLF flf19 = new FLF("REPORT_CONTENT", 18);
        A0I = flf19;
        FLF flf20 = new FLF("CRISIS_SUPPORT", 19);
        A04 = flf20;
        FLF flf21 = new FLF("ENCRYPTED_CRISIS_SUPPORT", 20);
        A06 = flf21;
        FLF flf22 = new FLF("REPORT_MESSAGE_LONG_PRESS", 21);
        A0L = flf22;
        FLF flf23 = new FLF("REPORT_MESSAGE_ENCRYPTED_LONG_PRESS", 22);
        A0K = flf23;
        FLF flf24 = new FLF("LEARN_MORE", 23);
        A09 = flf24;
        FLF flf25 = new FLF("VIEW_PROFILE", 24);
        A0P = flf25;
        FLF[] flfArr = {flf, flf2, flf3, flf4, flf5, flf6, flf7, flf8, flf9, flf10, flf11, flf12, flf13, flf14, flf15, flf16, flf17, flf18, flf19, flf20, flf21, flf22, flf23, flf24, flf25};
        A01 = flfArr;
        A00 = AbstractC269016z.A00(flfArr);
    }

    public FLF(String str, int i) {
    }

    public static FLF valueOf(String str) {
        return (FLF) Enum.valueOf(FLF.class, str);
    }

    public static FLF[] values() {
        return (FLF[]) A01.clone();
    }
}
