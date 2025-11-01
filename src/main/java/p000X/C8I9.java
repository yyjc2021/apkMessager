package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.8I9, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8I9 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C8I9[] A01;
    public static final C8I9 A02;
    public static final C8I9 A03;
    public static final C8I9 A04;
    public static final C8I9 A05;

    static {
        C8I9 c8i9 = new C8I9(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0);
        A05 = c8i9;
        C8I9 c8i92 = new C8I9("OFF", 1);
        A02 = c8i92;
        C8I9 c8i93 = new C8I9("TURNING_ON", 2);
        A04 = c8i93;
        C8I9 c8i94 = new C8I9("ON", 3);
        A03 = c8i94;
        C8I9[] c8i9Arr = {c8i9, c8i92, c8i93, c8i94};
        A01 = c8i9Arr;
        A00 = AbstractC269016z.A00(c8i9Arr);
    }

    public C8I9(String str, int i) {
    }

    public static C8I9 valueOf(String str) {
        return (C8I9) Enum.valueOf(C8I9.class, str);
    }

    public static C8I9[] values() {
        return (C8I9[]) A01.clone();
    }
}
