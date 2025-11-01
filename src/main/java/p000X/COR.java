package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class COR implements InterfaceC30058E6v {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ COR[] A01;
    public static final COR A02;
    public static final COR A03;
    public static final COR A04;
    public static final COR A05;
    public static final COR A06;
    public static final COR A07;
    public static final COR A08;
    public static final COR A09;
    public static final COR A0A;
    public static final COR A0B;
    public static final COR A0C;
    public static final COR A0D;
    public static final COR A0E;
    public static final COR A0F;
    public static final COR A0G;

    static {
        COR cor = new COR("AVATAR", 0);
        A02 = cor;
        COR cor2 = new COR("CUSTOM_STICKER_CREATE", 1);
        A05 = cor2;
        COR cor3 = new COR("STICKER_SUGGESTIONS", 2);
        A0C = cor3;
        COR cor4 = new COR("STICKER_PACK", 3);
        A08 = cor4;
        COR cor5 = new COR("STICKER_RECENT", 4);
        A09 = cor5;
        COR cor6 = new COR("STICKER_SEARCH_TRENDING", 5);
        A0B = cor6;
        COR cor7 = new COR("STICKER_SEARCH_MANUAL_TYPE", 6);
        A0A = cor7;
        COR cor8 = new COR("SUGGESTED_TAB_SEARCH_TRENDING", 7);
        A0F = cor8;
        COR cor9 = new COR("SUGGESTED_TAB_SEARCH_MANUAL_TYPE", 8);
        A0D = cor9;
        COR cor10 = new COR("SUGGESTED_TAB_SEARCH_MANUAL_TYPE_UPSELL", 9);
        A0E = cor10;
        COR cor11 = new COR("STICKER_FAVORITE", 10);
        A06 = cor11;
        COR cor12 = new COR("STICKER_IMPORT_PASTE", 11);
        A07 = cor12;
        COR cor13 = new COR("AVATAR_GREETING", 12);
        A03 = cor13;
        COR cor14 = new COR("BIRTHDAY_SPARKS", 13);
        A04 = cor14;
        COR cor15 = new COR(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 14);
        A0G = cor15;
        COR[] corArr = {cor, cor2, cor3, cor4, cor5, cor6, cor7, cor8, cor9, cor10, cor11, cor12, cor13, cor14, cor15};
        A01 = corArr;
        A00 = AbstractC269016z.A00(corArr);
    }

    public COR(String str, int i) {
    }

    public static COR valueOf(String str) {
        return (COR) Enum.valueOf(COR.class, str);
    }

    public static COR[] values() {
        return (COR[]) A01.clone();
    }
}
