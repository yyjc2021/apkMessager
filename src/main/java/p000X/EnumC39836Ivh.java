package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Ivh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39836Ivh {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39836Ivh[] A01;
    public static final EnumC39836Ivh A02;
    public static final EnumC39836Ivh A03;
    public static final EnumC39836Ivh A04;
    public static final EnumC39836Ivh A05;
    public static final EnumC39836Ivh A06;
    public static final EnumC39836Ivh A07;
    public static final EnumC39836Ivh A08;

    static {
        EnumC39836Ivh enumC39836Ivh = new EnumC39836Ivh("PROGRAMMATIC", 0);
        A05 = enumC39836Ivh;
        EnumC39836Ivh enumC39836Ivh2 = new EnumC39836Ivh("ANDROID_BACK_BUTTON", 1);
        A03 = enumC39836Ivh2;
        EnumC39836Ivh enumC39836Ivh3 = new EnumC39836Ivh("SWIPE_AWAY", 2);
        A06 = enumC39836Ivh3;
        EnumC39836Ivh enumC39836Ivh4 = new EnumC39836Ivh("TOUCH_OUTSIDE", 3);
        A07 = enumC39836Ivh4;
        EnumC39836Ivh enumC39836Ivh5 = new EnumC39836Ivh("ACCESSIBILITY_ACTION", 4);
        A02 = enumC39836Ivh5;
        EnumC39836Ivh enumC39836Ivh6 = new EnumC39836Ivh("NATIVE_LOADING_CANCEL_BUTTON", 5);
        A04 = enumC39836Ivh6;
        EnumC39836Ivh enumC39836Ivh7 = new EnumC39836Ivh(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 6);
        A08 = enumC39836Ivh7;
        EnumC39836Ivh[] enumC39836IvhArr = {enumC39836Ivh, enumC39836Ivh2, enumC39836Ivh3, enumC39836Ivh4, enumC39836Ivh5, enumC39836Ivh6, enumC39836Ivh7};
        A01 = enumC39836IvhArr;
        A00 = AbstractC269016z.A00(enumC39836IvhArr);
    }

    public EnumC39836Ivh(String str, int i) {
    }

    public static EnumC39836Ivh valueOf(String str) {
        return (EnumC39836Ivh) Enum.valueOf(EnumC39836Ivh.class, str);
    }

    public static EnumC39836Ivh[] values() {
        return (EnumC39836Ivh[]) A01.clone();
    }
}
