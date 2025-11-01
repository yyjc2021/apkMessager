package p000X;

import java.util.List;

/* loaded from: classes11.dex */
public abstract class TIA {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static final EnumC56835SXy A00(String str) {
        switch (str.hashCode()) {
            case -2096930415:
                if (str.equals("FAN_FUNDING")) {
                    return EnumC56835SXy.A09;
                }
                break;
            case -1986316859:
                if (str.equals("WA_PAID_CHANNEL")) {
                    return EnumC56835SXy.A0K;
                }
                break;
            case -1462255621:
                if (str.equals("CREATOR_STOREFRONT")) {
                    return EnumC56835SXy.A07;
                }
                break;
            case -1122126989:
                if (str.equals("AVATAR_CONTENT")) {
                    return EnumC56835SXy.A06;
                }
                break;
            case -1018391978:
                if (str.equals("NME_SUBSCRIPTION")) {
                    return EnumC56835SXy.A0I;
                }
                break;
            case -904339168:
                if (str.equals("GAME_TIPPING")) {
                    return EnumC56835SXy.A0A;
                }
                break;
            case -477688068:
                if (str.equals("MV_PAID_TOKEN")) {
                    return EnumC56835SXy.A0H;
                }
                break;
            case -465335796:
                if (str.equals("INSTAGRAM_FAN_SUBS")) {
                    return EnumC56835SXy.A0D;
                }
                break;
            case -160309842:
                if (str.equals("HORIZON_PURCHASES")) {
                    return EnumC56835SXy.A0B;
                }
                break;
            case -79900897:
                if (str.equals("INSTAGRAM_USERPAY_BADGES")) {
                    return EnumC56835SXy.A0E;
                }
                break;
            case -34615887:
                if (str.equals("DCP_DEMO")) {
                    return EnumC56835SXy.A08;
                }
                break;
            case 2378231:
                if (str.equals("MV4B")) {
                    return EnumC56835SXy.A0G;
                }
                break;
            case 380330613:
                if (str.equals("ASTERIA_SUBSCRIPTION")) {
                    return EnumC56835SXy.A05;
                }
                break;
            case 392641187:
                if (str.equals("INSTANT_GAMES")) {
                    return EnumC56835SXy.A0F;
                }
                break;
            case 732239517:
                if (str.equals("WA_BUSINESS_SUBS")) {
                    return EnumC56835SXy.A0J;
                }
                break;
            case 872770798:
                if (str.equals("AFS_SUBSCRIPTION")) {
                    return EnumC56835SXy.A03;
                }
                break;
            case 1711011950:
                if (str.equals("INSTAGRAM_CONTENT_APPRECIATION")) {
                    return EnumC56835SXy.A0C;
                }
                break;
        }
        return EnumC56835SXy.A04;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:106:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final EnumC56835SXy A01(String str, String str2) {
        EnumC56835SXy enumC56835SXy;
        List listA0w;
        List listA0k;
        String str3;
        String str4;
        if (str2 != null && str2.length() != 0 && (listA0w = C18O.A0w(C24750yX.A04(str2), ".", 0)) != null && (listA0k = AbstractC12100Xa.A0k(listA0w)) != null && (str3 = (String) AbstractC12100Xa.A0a(listA0k, 1)) != null) {
            switch (str3.hashCode()) {
                case -1706751950:
                    if (str3.equals("jetpack")) {
                        enumC56835SXy = EnumC56835SXy.A0H;
                        break;
                    }
                    break;
                case -1554150437:
                    if (str3.equals("creator_storefront")) {
                        enumC56835SXy = EnumC56835SXy.A07;
                        break;
                    }
                    break;
                case -1396647632:
                    if (str3.equals("badges")) {
                        enumC56835SXy = EnumC56835SXy.A0E;
                        break;
                    }
                    break;
                case -846795375:
                    if (str3.equals("dcp_demo")) {
                        enumC56835SXy = EnumC56835SXy.A08;
                        break;
                    }
                    break;
                case 96494:
                    if (str3.equals("afs")) {
                        enumC56835SXy = EnumC56835SXy.A03;
                        break;
                    }
                    break;
                case 109190:
                    if (str3.equals("nme")) {
                        enumC56835SXy = EnumC56835SXy.A0I;
                        break;
                    }
                    break;
                case 3172656:
                    str4 = "gift";
                    if (!str3.equals(str4)) {
                        enumC56835SXy = EnumC56835SXy.A09;
                        break;
                    }
                    break;
                case 3362327:
                    if (str3.equals("mv4b")) {
                        enumC56835SXy = EnumC56835SXy.A0G;
                        break;
                    }
                    break;
                case 109720017:
                    str4 = "fan_funding";
                    if (!str3.equals(str4)) {
                    }
                    break;
                case 109757537:
                    if (str3.equals("stars")) {
                        enumC56835SXy = EnumC56835SXy.A0A;
                        break;
                    }
                    break;
                case 655232739:
                    if (str3.equals(AnonymousClass000.A00(71))) {
                        enumC56835SXy = EnumC56835SXy.A0F;
                        break;
                    }
                    break;
                case 807021535:
                    if (str3.equals("fan_subs")) {
                        enumC56835SXy = EnumC56835SXy.A0D;
                        break;
                    }
                    break;
                case 1123234707:
                    if (str3.equals("avatar_content")) {
                        enumC56835SXy = EnumC56835SXy.A06;
                        break;
                    }
                    break;
                case 1487109569:
                    if (str3.equals("content_appreciation")) {
                        enumC56835SXy = EnumC56835SXy.A0C;
                        break;
                    }
                    break;
                case 1914935790:
                    if (str3.equals("horizon_purchases")) {
                        enumC56835SXy = EnumC56835SXy.A0B;
                        break;
                    }
                    break;
            }
        } else {
            enumC56835SXy = EnumC56835SXy.A04;
        }
        return enumC56835SXy == EnumC56835SXy.A04 ? A00(str) : enumC56835SXy;
    }
}
