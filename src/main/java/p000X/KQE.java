package p000X;

import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.google.common.base.Preconditions;
import java.io.Serializable;

/* loaded from: classes8.dex */
public final class KQE implements Comparable, Serializable {
    public static final long serialVersionUID = 42;
    public int mCurrencyOffset;
    public String mCustomPrice;
    public String mDisplayPrice;
    public boolean mDurationEnable;
    public boolean mExtraTimeEnable;
    public boolean mIsDurationVaries;
    public boolean mIsImageIncluded;
    public boolean mOnlineBookingEnable;
    public String mPageId;
    public String mPriceCurrency;
    public String mPriceSymbol;
    public String mPriceType;
    public String mServiceDescription;
    public int mServiceDurationInSeconds;
    public String mServiceId;
    public int mServicePaddingAfterInSeconds;
    public String mServicePhotoId;
    public String mServicePhotoUri;
    public String mServiceTitle;
    public String mStructurePrice;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static KQE A00(I82 i82, String str) {
        HT4 ht4A0G;
        KQE kqe = new KQE();
        kqe.mServiceTitle = "";
        kqe.mServiceDescription = "";
        kqe.mOnlineBookingEnable = true;
        kqe.mDurationEnable = true;
        kqe.mPageId = str;
        kqe.mPriceCurrency = "";
        kqe.mPriceSymbol = "";
        kqe.mCustomPrice = "";
        kqe.mCurrencyOffset = 0;
        kqe.mPriceType = "VALUE";
        kqe.mStructurePrice = "";
        kqe.mServiceDurationInSeconds = 1800;
        kqe.mServicePaddingAfterInSeconds = 900;
        String strA0v = i82.A0v(GraphQLStringDefUtil.A00(), "GraphQLLDPDurationType", 140662533) == null ? "FIXED" : i82.A0v(GraphQLStringDefUtil.A00(), "GraphQLLDPDurationType", 140662533);
        switch (strA0v.hashCode()) {
            case -1770316208:
                if (strA0v.equals("VARIES")) {
                    kqe.mDurationEnable = false;
                    break;
                }
                break;
            case 66907988:
                if (strA0v.equals("FIXED")) {
                    kqe.mServiceDurationInSeconds = i82.getIntValue(-804287248);
                    break;
                }
                break;
            case 1782520814:
                if (strA0v.equals("MINIMUM")) {
                    kqe.mIsDurationVaries = true;
                    kqe.mServiceDurationInSeconds = i82.getIntValue(-804287248);
                    break;
                }
                break;
        }
        if (i82.getIntValue(-626751400) > 0) {
            kqe.mServicePaddingAfterInSeconds = i82.getIntValue(-626751400);
            kqe.mExtraTimeEnable = true;
        }
        if (!AbstractC165607oQ.A0x(i82, C38043I5k.class, -1185250696, 657946633).isEmpty() && (ht4A0G = AbstractC165607oQ.A0G(AbstractC165607oQ.A0x(i82, C38043I5k.class, -1185250696, 657946633), 0)) != null) {
            boolean z = ht4A0G.A0R(C38042I5j.class, -1818247497) != null;
            kqe.mServicePhotoId = ht4A0G.A0m();
            kqe.mIsImageIncluded = z;
            if (z) {
                HT4 ht4A0Q = ECF.A0Q(ht4A0G, C38042I5j.class, -1818247497);
                Preconditions.checkNotNull(ht4A0Q);
                if (ht4A0Q.A0n() != null) {
                    HT4 ht4A0Q2 = ECF.A0Q(ht4A0G, C38042I5j.class, -1818247497);
                    Preconditions.checkNotNull(ht4A0Q2);
                    kqe.mServicePhotoUri = C0C4.A04(ht4A0Q2.A0n()).toString();
                }
            }
        }
        kqe.mServiceId = i82.A0m();
        kqe.mServiceTitle = i82.A0l();
        String strA0t = "";
        kqe.mServiceDescription = i82.A0j() != null ? i82.A0j() : "";
        kqe.mOnlineBookingEnable = i82.getBooleanValue(124382652);
        kqe.mPriceType = i82.A0v(GraphQLStringDefUtil.A00(), "GraphQLLDPPriceType", -1463157648) != null ? i82.A0v(GraphQLStringDefUtil.A00(), "GraphQLLDPPriceType", -1463157648) : "VALUE";
        kqe.mDisplayPrice = i82.A0t(-1469574260);
        if (i82.A0t(-1469574260) != null && "CUSTOM".equals(i82.A0v(GraphQLStringDefUtil.A00(), "GraphQLLDPPriceType", -1463157648))) {
            strA0t = i82.A0t(-1469574260);
        }
        kqe.mCustomPrice = strA0t;
        if (i82.A0w() != null) {
            if (i82.A0w().A0t(-1413853096) != null) {
                kqe.mStructurePrice = i82.A0w().A0t(-1413853096);
            }
            if (i82.A0w().A0t(575402001) != null) {
                kqe.mPriceCurrency = i82.A0w().A0t(575402001);
            }
        }
        if (i82.A0U(I81.class, 742769283) != null && ((I81) i82.A0U(I81.class, 742769283)).A0w() != null && ((I81) i82.A0U(I81.class, 742769283)).A0w().A0w() != null) {
            kqe.mPriceCurrency = ((I81) i82.A0U(I81.class, 742769283)).A0w().A0w().A0t(575402001);
            kqe.mPriceSymbol = ((I81) i82.A0U(I81.class, 742769283)).A0w().A0w().A0t(803437958);
            kqe.mCurrencyOffset = ((I81) i82.A0U(I81.class, 742769283)).A0w().A0w().getIntValue(-111417134);
        }
        return kqe;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return ((KQE) obj).mServiceDurationInSeconds - this.mServiceDurationInSeconds;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof KQE) {
            return this.mServiceId.equals(((KQE) obj).mServiceId);
        }
        return false;
    }

    public int hashCode() {
        return Integer.parseInt(this.mServiceId);
    }
}
