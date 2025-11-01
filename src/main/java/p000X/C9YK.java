package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* renamed from: X.9YK */
/* loaded from: classes5.dex */
public final class C9YK extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C9YK[] A01;
    public static final C9YK A02;
    public static final C9YK A03;
    public static final C9YK A04;
    public static final C9YK A05;
    public static final C9YK A06;
    public static final C9YK A07;
    public static final C9YK A08;

    static {
        C9YK c9yk = new C9YK(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0);
        A08 = c9yk;
        C9YK c9yk2 = new C9YK("DISCHARGING", 1);
        A05 = c9yk2;
        C9YK c9yk3 = new C9YK("NOT_CHARGING", 2);
        A07 = c9yk3;
        C9YK c9yk4 = new C9YK("CHARGING_USB", 3);
        A03 = c9yk4;
        C9YK c9yk5 = new C9YK("CHARGING_AC", 4);
        A02 = c9yk5;
        C9YK c9yk6 = new C9YK("CHARGING_WIRELESS", 5);
        A04 = c9yk6;
        C9YK c9yk7 = new C9YK("FULL", 6);
        A06 = c9yk7;
        C9YK[] c9ykArr = {c9yk, c9yk2, c9yk3, c9yk4, c9yk5, c9yk6, c9yk7};
        A01 = c9ykArr;
        A00 = AbstractC269016z.A00(c9ykArr);
    }

    public C9YK(String str, int i) {
        super(str, i);
    }

    public static C9YK valueOf(String str) {
        return (C9YK) Enum.valueOf(C9YK.class, str);
    }

    public static C9YK[] values() {
        return (C9YK[]) A01.clone();
    }
}
