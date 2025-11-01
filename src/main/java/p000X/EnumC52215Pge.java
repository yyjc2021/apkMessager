package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.facebookpay.offsite.models.message.PriceTableAnnotation$Companion;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pge, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52215Pge {
    public static final /* synthetic */ EnumC52215Pge[] A00;
    public static final EnumC52215Pge A01;
    public final String serverValue;

    static {
        EnumC52215Pge enumC52215Pge = new EnumC52215Pge("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0, "UNSET_OR_UNRECOGNIZED_ENUM_VALUE");
        A01 = enumC52215Pge;
        EnumC52215Pge enumC52215Pge2 = new EnumC52215Pge("APP", 1, "APP");
        EnumC52215Pge enumC52215Pge3 = new EnumC52215Pge("ASSET3D", 2, "ASSET3D");
        EnumC52215Pge enumC52215Pge4 = new EnumC52215Pge("AUDIO", 3, "AUDIO");
        EnumC52215Pge enumC52215Pge5 = new EnumC52215Pge("AUDIO_POST", 4, "AUDIO_POST");
        EnumC52215Pge enumC52215Pge6 = new EnumC52215Pge("BOOK", 5, "BOOK");
        EnumC52215Pge enumC52215Pge7 = new EnumC52215Pge("EVENT", 6, "EVENT");
        EnumC52215Pge enumC52215Pge8 = new EnumC52215Pge("FB_ARTICLE", 7, "FB_ARTICLE");
        EnumC52215Pge enumC52215Pge9 = new EnumC52215Pge("FILE", 8, "FILE");
        EnumC52215Pge enumC52215Pge10 = new EnumC52215Pge("FUNDRAISER", 9, "FUNDRAISER");
        EnumC52215Pge enumC52215Pge11 = new EnumC52215Pge("GAME", 10, "GAME");
        EnumC52215Pge enumC52215Pge12 = new EnumC52215Pge("JOB", 11, "JOB");
        EnumC52215Pge enumC52215Pge13 = new EnumC52215Pge("LINK", 12, "LINK");
        EnumC52215Pge enumC52215Pge14 = new EnumC52215Pge("LIST", 13, "LIST");
        EnumC52215Pge enumC52215Pge15 = new EnumC52215Pge("MESSAGE", 14, "MESSAGE");
        EnumC52215Pge enumC52215Pge16 = new EnumC52215Pge("MOVIE", 15, "MOVIE");
        EnumC52215Pge enumC52215Pge17 = new EnumC52215Pge("MUSIC", 16, "MUSIC");
        EnumC52215Pge enumC52215Pge18 = new EnumC52215Pge(PriceTableAnnotation$Companion.OFFER, 17, PriceTableAnnotation$Companion.OFFER);
        EnumC52215Pge enumC52215Pge19 = new EnumC52215Pge("PAGE", 18, "PAGE");
        EnumC52215Pge enumC52215Pge20 = new EnumC52215Pge("PAID_CONTENT_PAYGATING_PACKAGE", 19, "PAID_CONTENT_PAYGATING_PACKAGE");
        EnumC52215Pge enumC52215Pge21 = new EnumC52215Pge("PLACE", 20, "PLACE");
        EnumC52215Pge enumC52215Pge22 = new EnumC52215Pge("POST", 21, "POST");
        EnumC52215Pge enumC52215Pge23 = new EnumC52215Pge("POST_WITH_PHOTO", 22, "POST_WITH_PHOTO");
        EnumC52215Pge enumC52215Pge24 = new EnumC52215Pge("PRODUCT", 23, "PRODUCT");
        EnumC52215Pge enumC52215Pge25 = new EnumC52215Pge("PROFILE", 24, "PROFILE");
        EnumC52215Pge enumC52215Pge26 = new EnumC52215Pge("RECIPE", 25, "RECIPE");
        EnumC52215Pge enumC52215Pge27 = new EnumC52215Pge("REEL", 26, "REEL");
        EnumC52215Pge[] enumC52215PgeArr = new EnumC52215Pge[31];
        System.arraycopy(new EnumC52215Pge[]{new EnumC52215Pge("TRACK", 27, "TRACK"), new EnumC52215Pge("TV_SHOW", 28, "TV_SHOW"), new EnumC52215Pge(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 29, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID), new EnumC52215Pge("VIDEO", 30, "VIDEO")}, C18O.A1X(new EnumC52215Pge[]{enumC52215Pge, enumC52215Pge2, enumC52215Pge3, enumC52215Pge4, enumC52215Pge5, enumC52215Pge6, enumC52215Pge7, enumC52215Pge8, enumC52215Pge9, enumC52215Pge10, enumC52215Pge11, enumC52215Pge12, enumC52215Pge13, enumC52215Pge14, enumC52215Pge15, enumC52215Pge16, enumC52215Pge17, enumC52215Pge18, enumC52215Pge19, enumC52215Pge20, enumC52215Pge21, enumC52215Pge22, enumC52215Pge23, enumC52215Pge24, enumC52215Pge25, enumC52215Pge26, enumC52215Pge27}, enumC52215PgeArr) ? 1 : 0, enumC52215PgeArr, 27, 4);
        A00 = enumC52215PgeArr;
    }

    public EnumC52215Pge(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static EnumC52215Pge valueOf(String str) {
        return (EnumC52215Pge) Enum.valueOf(EnumC52215Pge.class, str);
    }

    public static EnumC52215Pge[] values() {
        return (EnumC52215Pge[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
