package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.facebookpay.offsite.models.message.PriceTableAnnotation$Companion;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FLY {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FLY[] A01;
    public static final FLY A02;
    public static final FLY A03;
    public static final FLY A04;
    public static final FLY A05;
    public static final FLY A06;
    public static final FLY A07;
    public static final FLY A08;
    public static final FLY A09;
    public static final FLY A0A;
    public static final FLY A0B;
    public static final FLY A0C;
    public final String shareType;

    static {
        FLY fly = new FLY(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0, XplatRemoteAsset.UNKNOWN);
        A0B = fly;
        FLY fly2 = new FLY("GROUP", 1, "FB_group");
        A05 = fly2;
        FLY fly3 = new FLY("GAME", 2, "FB_game");
        A04 = fly3;
        FLY fly4 = new FLY("VIDEO", 3, "FB_video");
        A0C = fly4;
        FLY fly5 = new FLY("MUSIC", 4, "FB_music");
        A06 = fly5;
        FLY fly6 = new FLY(PriceTableAnnotation$Companion.OFFER, 5, "FB_offer");
        A07 = fly6;
        FLY fly7 = new FLY("PAGE", 6, "FB_page");
        A08 = fly7;
        FLY fly8 = new FLY("EVENT", 7, "FB_event");
        A02 = fly8;
        FLY fly9 = new FLY("REELS", 8, "FB_reels");
        A09 = fly9;
        FLY fly10 = new FLY("SHOPS", 9, "FB_shops");
        A0A = fly10;
        FLY fly11 = new FLY("FUNDRAISER", 10, "FB_fundraiser");
        A03 = fly11;
        FLY[] flyArr = {fly, fly2, fly3, fly4, fly5, fly6, fly7, fly8, fly9, fly10, fly11};
        A01 = flyArr;
        A00 = AbstractC269016z.A00(flyArr);
    }

    public FLY(String str, int i, String str2) {
        this.shareType = str2;
    }

    public static FLY valueOf(String str) {
        return (FLY) Enum.valueOf(FLY.class, str);
    }

    public static FLY[] values() {
        return (FLY[]) A01.clone();
    }
}
