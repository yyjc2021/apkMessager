package p000X;

import com.facebookpay.offsite.models.message.PriceTableAnnotation$Companion;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pgj, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52220Pgj {
    public static final /* synthetic */ EnumC52220Pgj[] A00;
    public static final EnumC52220Pgj A01;
    public final String serverValue;

    static {
        EnumC52220Pgj enumC52220Pgj = new EnumC52220Pgj("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0, "UNSET_OR_UNRECOGNIZED_ENUM_VALUE");
        A01 = enumC52220Pgj;
        EnumC52220Pgj enumC52220Pgj2 = new EnumC52220Pgj("ASSET3D", 1, "ASSET3D");
        EnumC52220Pgj enumC52220Pgj3 = new EnumC52220Pgj("AUDIO", 2, "AUDIO");
        EnumC52220Pgj enumC52220Pgj4 = new EnumC52220Pgj("AUDIO_POST", 3, "AUDIO_POST");
        EnumC52220Pgj enumC52220Pgj5 = new EnumC52220Pgj("BOOK", 4, "BOOK");
        EnumC52220Pgj enumC52220Pgj6 = new EnumC52220Pgj("EVENT", 5, "EVENT");
        EnumC52220Pgj enumC52220Pgj7 = new EnumC52220Pgj("FB_ARTICLE", 6, "FB_ARTICLE");
        EnumC52220Pgj enumC52220Pgj8 = new EnumC52220Pgj("FUNDRAISER", 7, "FUNDRAISER");
        EnumC52220Pgj enumC52220Pgj9 = new EnumC52220Pgj("GENERIC", 8, "GENERIC");
        EnumC52220Pgj enumC52220Pgj10 = new EnumC52220Pgj("JOB", 9, "JOB");
        EnumC52220Pgj enumC52220Pgj11 = new EnumC52220Pgj("LINK", 10, "LINK");
        EnumC52220Pgj enumC52220Pgj12 = new EnumC52220Pgj("LIST", 11, "LIST");
        EnumC52220Pgj enumC52220Pgj13 = new EnumC52220Pgj("MARKETPLACE_NEARBUY_DEAL", 12, "MARKETPLACE_NEARBUY_DEAL");
        EnumC52220Pgj enumC52220Pgj14 = new EnumC52220Pgj("MESSAGE", 13, "MESSAGE");
        EnumC52220Pgj enumC52220Pgj15 = new EnumC52220Pgj("MOVIE", 14, "MOVIE");
        EnumC52220Pgj enumC52220Pgj16 = new EnumC52220Pgj("MUSIC", 15, "MUSIC");
        EnumC52220Pgj enumC52220Pgj17 = new EnumC52220Pgj(PriceTableAnnotation$Companion.OFFER, 16, PriceTableAnnotation$Companion.OFFER);
        EnumC52220Pgj enumC52220Pgj18 = new EnumC52220Pgj("PAGE", 17, "PAGE");
        EnumC52220Pgj enumC52220Pgj19 = new EnumC52220Pgj("PHOTO", 18, "PHOTO");
        EnumC52220Pgj enumC52220Pgj20 = new EnumC52220Pgj("PHOTOS", 19, "PHOTOS");
        EnumC52220Pgj enumC52220Pgj21 = new EnumC52220Pgj("PLACE", 20, "PLACE");
        EnumC52220Pgj enumC52220Pgj22 = new EnumC52220Pgj("POST", 21, "POST");
        EnumC52220Pgj enumC52220Pgj23 = new EnumC52220Pgj("PRODUCT", 22, "PRODUCT");
        EnumC52220Pgj enumC52220Pgj24 = new EnumC52220Pgj("PROFILE", 23, "PROFILE");
        EnumC52220Pgj enumC52220Pgj25 = new EnumC52220Pgj("REEL", 24, "REEL");
        EnumC52220Pgj enumC52220Pgj26 = new EnumC52220Pgj("TV_SHOW", 25, "TV_SHOW");
        EnumC52220Pgj enumC52220Pgj27 = new EnumC52220Pgj("UNKONWN", 26, "UNKONWN");
        EnumC52220Pgj enumC52220Pgj28 = new EnumC52220Pgj("VIDEO", 27, "VIDEO");
        EnumC52220Pgj[] enumC52220PgjArr = new EnumC52220Pgj[28];
        System.arraycopy(new EnumC52220Pgj[]{enumC52220Pgj, enumC52220Pgj2, enumC52220Pgj3, enumC52220Pgj4, enumC52220Pgj5, enumC52220Pgj6, enumC52220Pgj7, enumC52220Pgj8, enumC52220Pgj9, enumC52220Pgj10, enumC52220Pgj11, enumC52220Pgj12, enumC52220Pgj13, enumC52220Pgj14, enumC52220Pgj15, enumC52220Pgj16, enumC52220Pgj17, enumC52220Pgj18, enumC52220Pgj19, enumC52220Pgj20, enumC52220Pgj21, enumC52220Pgj22, enumC52220Pgj23, enumC52220Pgj24, enumC52220Pgj25, enumC52220Pgj26, enumC52220Pgj27}, 0, enumC52220PgjArr, 0, 27);
        System.arraycopy(new EnumC52220Pgj[]{enumC52220Pgj28}, 0, enumC52220PgjArr, 27, 1);
        A00 = enumC52220PgjArr;
    }

    public EnumC52220Pgj(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static EnumC52220Pgj valueOf(String str) {
        return (EnumC52220Pgj) Enum.valueOf(EnumC52220Pgj.class, str);
    }

    public static EnumC52220Pgj[] values() {
        return (EnumC52220Pgj[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
