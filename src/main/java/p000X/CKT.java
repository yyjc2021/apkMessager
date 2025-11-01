package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CKT {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CKT[] A01;
    public static final CKT A02;
    public static final CKT A03;
    public static final CKT A04;
    public static final CKT A05;
    public static final CKT A06;
    public static final CKT A07;
    public static final CKT A08;
    public static final CKT A09;
    public static final CKT A0A;
    public static final CKT A0B;
    public static final CKT A0C;

    static {
        CKT ckt = new CKT(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0);
        A0C = ckt;
        CKT ckt2 = new CKT("FILE_NOT_FOUND", 1);
        A05 = ckt2;
        CKT ckt3 = new CKT("IO_EXCEPTION", 2);
        A08 = ckt3;
        CKT ckt4 = new CKT("AV_FORMAT_ERROR", 3);
        A02 = ckt4;
        CKT ckt5 = new CKT("NETWORK_EXCEPTION", 4);
        A09 = ckt5;
        CKT ckt6 = new CKT("IMAGE_RESIZE_BAD_PARAMETER", 5);
        A06 = ckt6;
        CKT ckt7 = new CKT("FFMPEG_BAD_DATA", 6);
        A04 = ckt7;
        CKT ckt8 = new CKT("SERVER_FATAL_ERROR", 7);
        A0B = ckt8;
        CKT ckt9 = new CKT("CONCURRENT_TIMEOUT", 8);
        A03 = ckt9;
        CKT ckt10 = new CKT("IMAGE_RESIZING_INPUT_FILE", 9);
        A07 = ckt10;
        CKT ckt11 = new CKT("NULL_POINTER_EXCEPTION", 10);
        A0A = ckt11;
        CKT[] cktArr = {ckt, ckt2, ckt3, ckt4, ckt5, ckt6, ckt7, ckt8, ckt9, ckt10, ckt11};
        A01 = cktArr;
        A00 = AbstractC269016z.A00(cktArr);
    }

    public CKT(String str, int i) {
    }

    public static CKT valueOf(String str) {
        return (CKT) Enum.valueOf(CKT.class, str);
    }

    public static CKT[] values() {
        return (CKT[]) A01.clone();
    }
}
