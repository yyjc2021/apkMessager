package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Peg, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52176Peg {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52176Peg[] A01;
    public static final EnumC52176Peg A02;
    public static final EnumC52176Peg A03;
    public static final EnumC52176Peg A04;
    public static final EnumC52176Peg A05;
    public static final EnumC52176Peg A06;
    public static final EnumC52176Peg A07;

    static {
        EnumC52176Peg enumC52176Peg = new EnumC52176Peg(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0);
        A07 = enumC52176Peg;
        EnumC52176Peg enumC52176Peg2 = new EnumC52176Peg("ENCODER_START_ERROR", 1);
        A05 = enumC52176Peg2;
        EnumC52176Peg enumC52176Peg3 = new EnumC52176Peg("DECODER_START_ERROR", 2);
        A03 = enumC52176Peg3;
        EnumC52176Peg enumC52176Peg4 = new EnumC52176Peg("ENCODER_DEQUEUE_ERROR", 3);
        A04 = enumC52176Peg4;
        EnumC52176Peg enumC52176Peg5 = new EnumC52176Peg("DECODER_DEQUEUE_ERROR", 4);
        A02 = enumC52176Peg5;
        EnumC52176Peg enumC52176Peg6 = new EnumC52176Peg("FILE_NOT_FOUND_ERROR", 5);
        A06 = enumC52176Peg6;
        EnumC52176Peg[] enumC52176PegArr = {enumC52176Peg, enumC52176Peg2, enumC52176Peg3, enumC52176Peg4, enumC52176Peg5, enumC52176Peg6};
        A01 = enumC52176PegArr;
        A00 = AbstractC269016z.A00(enumC52176PegArr);
    }

    public EnumC52176Peg(String str, int i) {
    }

    public static EnumC52176Peg valueOf(String str) {
        return (EnumC52176Peg) Enum.valueOf(EnumC52176Peg.class, str);
    }

    public static EnumC52176Peg[] values() {
        return (EnumC52176Peg[]) A01.clone();
    }
}
