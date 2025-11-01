package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.regex.Pattern;
import kotlin.enums.EnumEntries;

/* loaded from: classes9.dex */
public final class MIC extends Enum {
    public static final NEL A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ MIC[] A02;
    public static final MIC A06;
    public final String cardTypeName;
    public final String humanReadableName;
    public final int maxCardLength;
    public final int minCardLength;
    public final Pattern pattern;
    public final String securityCodeLength;
    public static final MIC A03 = new MIC("AMERICAN_EXPRESS", "American Express", "amex", "^3[47]\\d*", "4", 0, 15, 15);
    public static final MIC A05 = new MIC("DISCOVER", "Discover", "disc", "^(6011|65|64[4-9]|622)\\d*", "3", 1, 16, 16);
    public static final MIC A09 = new MIC("JCB", "JCB", "jcb", "^35\\d*", "3", 2, 16, 16);
    public static final MIC A0A = new MIC("MASTERCARD", "Mastercard", "mastercard", "^(5[1-5]|222[1-9]|22[3-9]|2[3-6]|27[0-1]|2720)\\d*", "3", 3, 16, 16);
    public static final MIC A0B = new MIC("RUPAY", "RuPay", "rupay", "^(508[5-9]|6521[5-9]|652[2-9]|6530|6531[0-4]|60[6-8])\\d*", "3", 4, 16, 16);
    public static final MIC A0E = new MIC("VISA", "Visa", "visa", "^4\\d*", "3", 5, 16, 16);
    public static final MIC A04 = new MIC("DINERS_CLUB", "Diners Club", "diners", "^(36|38|30[0-5])\\d*", "3", 6, 14, 14);
    public static final MIC A0C = new MIC("UNIONPAY", "UnionPay", "cup", "^62\\d*", "3", 7, 16, 19);
    public static final MIC A07 = new MIC("HIPER", "Hiper", "hiper", "^637(095|568|599|609|612)\\d*", "3", 8, 16, 16);
    public static final MIC A08 = new MIC("HIPERCARD", "Hipercard", "hipercard", "^606282\\d*", "3", 9, 16, 16);
    public static final MIC A0D = new MIC(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, "Unknown", XplatRemoteAsset.UNKNOWN, "\\d+", "3", 10, 16, 16);

    static {
        MIC mic = new MIC("EMPTY", "", "", "^$", "3", 11, 16, 16);
        A06 = mic;
        MIC[] micArr = {A03, A05, A09, A0A, A0B, A0E, A04, A0C, A07, A08, A0D, mic};
        A02 = micArr;
        A01 = AbstractC269016z.A00(micArr);
        A00 = new NEL();
    }

    public MIC(String str, String str2, String str3, String str4, String str5, int i, int i2, int i3) {
        super(str, i);
        this.humanReadableName = str2;
        this.cardTypeName = str3;
        this.minCardLength = i2;
        this.maxCardLength = i3;
        this.securityCodeLength = str5;
        this.pattern = AbstractC36436HSr.A0r(str4);
    }

    public static MIC valueOf(String str) {
        return (MIC) Enum.valueOf(MIC.class, str);
    }

    public static MIC[] values() {
        return (MIC[]) A02.clone();
    }
}
