package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.regex.Pattern;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MIA {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MIA[] A01;
    public static final MIA A08;
    public final String association;
    public final int cardLength;
    public final String humanReadableName;
    public final Pattern prefixMatchRegexPattern;
    public final String typeName;
    public static final MIA A07 = new MIA(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, "Unknown card type", XplatRemoteAsset.UNKNOWN, AbstractC36436HSr.A0r(""), 0, 16);
    public static final MIA A02 = new MIA("AMEX", "AMERICAN_EXPRESS", "American Express", "american_express", AbstractC36436HSr.A0r("^3[47]"), 1, 15);
    public static final MIA A03 = new MIA("DISCOVER", "DISCOVER", "Discover", "discover", AbstractC36436HSr.A0r("^(6011|6520|6521[0-4]|6531[5-9]|653[2-9]|64[4-9]|622([2-8]|1[3-9]|12[6-9]|9[0-1]|92[0-5]))"), 2, 16);
    public static final MIA A04 = new MIA("JCB", "JCB", "JCB", "jcb", AbstractC36436HSr.A0r("^35(2[8-9]|[3-8])"), 3, 16);
    public static final MIA A05 = new MIA("MASTER_CARD", "MASTERCARD", "MasterCard", "master_card", AbstractC36436HSr.A0r("((^5[1-5])|(^2(?:2(?:2[1-9]|[3-9])|[3-6]|7(?:[01]|20))))"), 4, 16);
    public static final MIA A06 = new MIA("RUPAY", "RUPAY", "Rupay", "rupay", AbstractC36436HSr.A0r("^(508[5-9]|6521[5-9]|652[2-9]|6530|6531[0-4]|60[6-8])"), 5, 16);

    static {
        MIA mia = new MIA("VISA", "VISA", "Visa", "visa", AbstractC36436HSr.A0r("^4"), 6, 16);
        A08 = mia;
        MIA[] miaArr = {A07, A02, A03, A04, A05, A06, mia};
        A01 = miaArr;
        A00 = AbstractC269016z.A00(miaArr);
    }

    public MIA(String str, String str2, String str3, String str4, Pattern pattern, int i, int i2) {
        this.association = str2;
        this.prefixMatchRegexPattern = pattern;
        this.humanReadableName = str3;
        this.cardLength = i2;
        this.typeName = str4;
    }

    public static MIA valueOf(String str) {
        return (MIA) Enum.valueOf(MIA.class, str);
    }

    public static MIA[] values() {
        return (MIA[]) A01.clone();
    }
}
