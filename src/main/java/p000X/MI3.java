package p000X;

import com.facebookpay.offsite.models.message.MessageAvailabilityResponseId$Companion;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MI3 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MI3[] A01;
    public static final MI3 A02;
    public static final MI3 A03;
    public static final MI3 A04;
    public static final MI3 A05;
    public static final MI3 A06;
    public static final MI3 A07;
    public static final MI3 A08;
    public static final MI3 A09;
    public static final MI3 A0A;
    public static final MI3 A0B;
    public final boolean canUseAPI;
    public final String state;

    static {
        MI3 mi3 = new MI3("GRANTED", "granted", 0, true);
        A04 = mi3;
        MI3 mi32 = new MI3("DENIED", "denied", 1, false);
        A03 = mi32;
        MI3 mi33 = new MI3("ALWAYS", "always", 2, true);
        A02 = mi33;
        MI3 mi34 = new MI3("WHILE_IN_USE", "while_in_use", 3, true);
        A0B = mi34;
        MI3 mi35 = new MI3("NEVER_ASK_AGAIN", "never_ask_again", 4, false);
        A06 = mi35;
        MI3 mi36 = new MI3("NOT_IMPLEMENTED", "not_implemented", 5, false);
        A07 = mi36;
        MI3 mi37 = new MI3("STATUS_ERROR", "status_error", 6, false);
        A0A = mi37;
        MI3 mi38 = new MI3("REQUESTED", "requested", 7, false);
        A09 = mi38;
        MI3 mi39 = new MI3(MessageAvailabilityResponseId$Companion.NOT_SUPPORTED, "not_supported", 8, false);
        A08 = mi39;
        MI3 mi310 = new MI3("LOCATION_PARTIAL", "location_partial", 9, true);
        A05 = mi310;
        MI3[] mi3Arr = {mi3, mi32, mi33, mi34, mi35, mi36, mi37, mi38, mi39, mi310, new MI3("STORAGE_PARTIAL", "storage_partial", 10, true)};
        A01 = mi3Arr;
        A00 = AbstractC269016z.A00(mi3Arr);
    }

    public MI3(String str, String str2, int i, boolean z) {
        this.state = str2;
        this.canUseAPI = z;
    }

    public static MI3 valueOf(String str) {
        return (MI3) Enum.valueOf(MI3.class, str);
    }

    public static MI3[] values() {
        return (MI3[]) A01.clone();
    }
}
