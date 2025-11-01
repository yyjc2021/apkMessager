package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class COS implements InterfaceC30058E6v {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ COS[] A01;
    public static final COS A02;
    public static final COS A03;
    public static final COS A04;
    public static final COS A05;
    public static final COS A06;
    public static final COS A07;
    public static final COS A08;
    public static final COS A09;
    public static final COS A0A;
    public static final COS A0B;
    public static final COS A0C;
    public static final COS A0D;
    public static final COS A0E;
    public static final COS A0F;
    public static final COS A0G;
    public static final COS A0H;

    static {
        COS cos = new COS("GIF_RECENT", 0);
        A07 = cos;
        COS cos2 = new COS("GIF_SEARCH_TRENDING", 1);
        A0B = cos2;
        COS cos3 = new COS("GIF_SEARCH_MANUAL_TYPE", 2);
        A09 = cos3;
        COS cos4 = new COS("GIF_SEARCH_RECOMMENDATION_TAG", 3);
        A0A = cos4;
        COS cos5 = new COS("GIF_FAVORITE", 4);
        A04 = cos5;
        COS cos6 = new COS("SUGGESTED_TAB_SEARCH_TRENDING", 5);
        A0G = cos6;
        COS cos7 = new COS("SUGGESTED_TAB_SEARCH_MANUAL_TYPE", 6);
        A0E = cos7;
        COS cos8 = new COS("SUGGESTED_TAB_SEARCH_MANUAL_TYPE_UPSELL", 7);
        A0F = cos8;
        COS cos9 = new COS("GIF_TRENDING_TAB", 8);
        A0D = cos9;
        COS cos10 = new COS("GIF_LAUGH_TAB", 9);
        A05 = cos10;
        COS cos11 = new COS("GIF_LOVE_TAB", 10);
        A06 = cos11;
        COS cos12 = new COS("GIF_SAD_TAB", 11);
        A08 = cos12;
        COS cos13 = new COS("GIF_BYE_TAB", 12);
        A02 = cos13;
        COS cos14 = new COS("GIF_THUMBS_UP_TAB", 13);
        A0C = cos14;
        COS cos15 = new COS("GIF_CELEBRATION_TAB", 14);
        A03 = cos15;
        COS cos16 = new COS(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 15);
        A0H = cos16;
        COS[] cosArr = {cos, cos2, cos3, cos4, cos5, cos6, cos7, cos8, cos9, cos10, cos11, cos12, cos13, cos14, cos15, cos16};
        A01 = cosArr;
        A00 = AbstractC269016z.A00(cosArr);
    }

    public COS(String str, int i) {
    }

    public static COS valueOf(String str) {
        return (COS) Enum.valueOf(COS.class, str);
    }

    public static COS[] values() {
        return (COS[]) A01.clone();
    }
}
