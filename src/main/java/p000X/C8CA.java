package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.8CA, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8CA {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C8CA[] A01;
    public static final C8CA A02;
    public static final C8CA A03;
    public static final C8CA A04;

    static {
        C8CA c8ca = new C8CA(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0);
        A04 = c8ca;
        C8CA c8ca2 = new C8CA("INCOMING_RINGING", 1);
        A02 = c8ca2;
        C8CA c8ca3 = new C8CA("IN_CALL", 2);
        A03 = c8ca3;
        C8CA[] c8caArr = {c8ca, c8ca2, c8ca3};
        A01 = c8caArr;
        A00 = AbstractC269016z.A00(c8caArr);
    }

    public C8CA(String str, int i) {
    }

    public static C8CA valueOf(String str) {
        return (C8CA) Enum.valueOf(C8CA.class, str);
    }

    public static C8CA[] values() {
        return (C8CA[]) A01.clone();
    }
}
