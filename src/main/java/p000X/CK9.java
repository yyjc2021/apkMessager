package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CK9 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CK9[] A01;
    public static final CK9 A02;
    public static final CK9 A03;
    public static final CK9 A04;
    public static final CK9 A05;
    public static final CK9 A06;

    static {
        CK9 ck9 = new CK9(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0);
        A06 = ck9;
        CK9 ck92 = new CK9("INBOX_TAB", 1);
        A04 = ck92;
        CK9 ck93 = new CK9("INBOX_ALL_COUNT", 2);
        A03 = ck93;
        CK9 ck94 = new CK9("HIGHLIGHTS_TAB", 3);
        A02 = ck94;
        CK9 ck95 = new CK9("JEWEL_TAB", 4);
        A05 = ck95;
        CK9[] ck9Arr = {ck9, ck92, ck93, ck94, ck95};
        A01 = ck9Arr;
        A00 = AbstractC269016z.A00(ck9Arr);
    }

    public CK9(String str, int i) {
    }

    public static CK9 valueOf(String str) {
        return (CK9) Enum.valueOf(CK9.class, str);
    }

    public static CK9[] values() {
        return (CK9[]) A01.clone();
    }
}
