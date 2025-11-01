package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.4IE, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4IE {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C4IE[] A01;
    public static final C4IE A02;
    public static final C4IE A03;
    public static final C4IE A04;
    public static final C4IE A05;
    public static final C4IE A06;

    static {
        C4IE c4ie = new C4IE(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0);
        A06 = c4ie;
        C4IE c4ie2 = new C4IE("CAPTIVE_PORTAL", 1);
        A02 = c4ie2;
        C4IE c4ie3 = new C4IE("RESTRICTED_BACKGROUND_MODE", 2);
        A05 = c4ie3;
        C4IE c4ie4 = new C4IE("LONG_QUEUE_TIME", 3);
        A03 = c4ie4;
        C4IE c4ie5 = new C4IE("MEDIA_UPLOAD_FILE_NOT_FOUND_LOW_DISK_SPACE", 4);
        A04 = c4ie5;
        C4IE[] c4ieArr = {c4ie, c4ie2, c4ie3, c4ie4, c4ie5};
        A01 = c4ieArr;
        A00 = AbstractC269016z.A00(c4ieArr);
    }

    public C4IE(String str, int i) {
    }

    public static C4IE valueOf(String str) {
        return (C4IE) Enum.valueOf(C4IE.class, str);
    }

    public static C4IE[] values() {
        return (C4IE[]) A01.clone();
    }
}
