package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.8LN, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8LN {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C8LN[] A01;
    public static final C8LN A02;
    public static final C8LN A03;
    public static final C8LN A04;

    static {
        C8LN c8ln = new C8LN(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0);
        A04 = c8ln;
        C8LN c8ln2 = new C8LN("REGULAR", 1);
        A02 = c8ln2;
        C8LN c8ln3 = new C8LN("ROOMS", 2);
        A03 = c8ln3;
        C8LN[] c8lnArr = {c8ln, c8ln2, c8ln3, new C8LN("AUDIO_ROOMS", 3)};
        A01 = c8lnArr;
        A00 = AbstractC269016z.A00(c8lnArr);
    }

    public C8LN(String str, int i) {
    }

    public static C8LN valueOf(String str) {
        return (C8LN) Enum.valueOf(C8LN.class, str);
    }

    public static C8LN[] values() {
        return (C8LN[]) A01.clone();
    }
}
