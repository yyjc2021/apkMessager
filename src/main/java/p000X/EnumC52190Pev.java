package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pev, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52190Pev {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52190Pev[] A01;
    public static final EnumC52190Pev A02;
    public static final EnumC52190Pev A03;
    public static final EnumC52190Pev A04;
    public static final EnumC52190Pev A05;
    public static final EnumC52190Pev A06;
    public static final EnumC52190Pev A07;
    public static final EnumC52190Pev A08;
    public static final EnumC52190Pev A09;
    public static final EnumC52190Pev A0A;
    public static final EnumC52190Pev A0B;
    public static final EnumC52190Pev A0C;

    static {
        EnumC52190Pev enumC52190Pev = new EnumC52190Pev("BOOK_NOW", 0);
        A02 = enumC52190Pev;
        EnumC52190Pev enumC52190Pev2 = new EnumC52190Pev("CALL_NOW", 1);
        A03 = enumC52190Pev2;
        EnumC52190Pev enumC52190Pev3 = new EnumC52190Pev("GET_DIRECTIONS", 2);
        A04 = enumC52190Pev3;
        EnumC52190Pev enumC52190Pev4 = new EnumC52190Pev("LEARN_MORE", 3);
        A05 = enumC52190Pev4;
        EnumC52190Pev enumC52190Pev5 = new EnumC52190Pev("SEE_EVENT", 4);
        A06 = enumC52190Pev5;
        EnumC52190Pev enumC52190Pev6 = new EnumC52190Pev("SEE_JOB", 5);
        A07 = enumC52190Pev6;
        EnumC52190Pev enumC52190Pev7 = new EnumC52190Pev("SEE_OFFER", 6);
        A08 = enumC52190Pev7;
        EnumC52190Pev enumC52190Pev8 = new EnumC52190Pev("SHOP_NOW", 7);
        A09 = enumC52190Pev8;
        EnumC52190Pev enumC52190Pev9 = new EnumC52190Pev("SWIPE_UP_PRODUCT", 8);
        A0A = enumC52190Pev9;
        EnumC52190Pev enumC52190Pev10 = new EnumC52190Pev("SWIPE_UP_SHOP", 9);
        A0B = enumC52190Pev10;
        EnumC52190Pev enumC52190Pev11 = new EnumC52190Pev(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 10);
        A0C = enumC52190Pev11;
        EnumC52190Pev[] enumC52190PevArr = {enumC52190Pev, enumC52190Pev2, enumC52190Pev3, enumC52190Pev4, enumC52190Pev5, enumC52190Pev6, enumC52190Pev7, enumC52190Pev8, enumC52190Pev9, enumC52190Pev10, enumC52190Pev11};
        A01 = enumC52190PevArr;
        A00 = AbstractC269016z.A00(enumC52190PevArr);
    }

    public EnumC52190Pev(String str, int i) {
    }

    public static EnumC52190Pev valueOf(String str) {
        return (EnumC52190Pev) Enum.valueOf(EnumC52190Pev.class, str);
    }

    public static EnumC52190Pev[] values() {
        return (EnumC52190Pev[]) A01.clone();
    }
}
