package p000X;

import com.mapbox.mapboxsdk.C0424R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H5M implements InterfaceC36431HSl, Serializable, Cloneable {
    public String accessibilityLabel;
    public List alternativeThemes;
    public Integer appColorMode;
    public C35770H1m backgroundAsset;
    public List backgroundGradientColors;
    public String backgroundGradients;
    public String composerBackgroundColor;
    public String composerInputBackgroundColor;
    public String composerInputBorderColor;
    public Integer composerInputBorderWidth;
    public String composerInputPlaceholderColor;
    public String composerTintColor;
    public String composerUnselectedTintColor;
    public String deliveryReceiptColor;
    public String fallbackColor;
    public List gradientColors;
    public List hashProviders;
    public String hotLikeColor;
    public C35771H1n iconAsset;
    public String inboundMessageBorderColor;
    public Integer inboundMessageBorderWidth;
    public List inboundMessageGradientColors;
    public Integer inboundMessageLargeCornerRadius;
    public Integer inboundMessageSmallCornerRadius;
    public String inboundMessageTextColor;
    public String messageBorderColor;
    public Integer messageBorderWidth;
    public Integer messageLargeCornerRadius;
    public Integer messageSmallCornerRadius;
    public String messageTextColor;
    public String primaryButtonBackgroundColor;
    public H2E reactionPack;
    public String reactionPillBackgroundColor;
    public Boolean shouldFetchAllAssets;
    public String tertiaryTextColor;
    public Long themeId;
    public C35827H3r threadKey;
    public List threadThemePayloads;
    public Integer threadViewMode;
    public String titleBarAttributionColor;
    public String titleBarBackgroundColor;
    public String titleBarButtonTintColor;
    public String titleBarTextColor;
    public String variantHash;
    public String voiceRecordSoundwaveColor;
    public static final C58942lE A0a = ECF.A0z("threadKey", (byte) 12, 1);
    public static final C58942lE A0Z = ECF.A0z("themeId", (byte) 10, 2);
    public static final C58942lE A0E = ECK.A12("fallbackColor", HIL.A00(11), (byte) 11);
    public static final C58942lE A0F = ECF.A0z("gradientColors", (byte) 15, 4);
    public static final C58942lE A00 = new C58942lE("accessibilityLabel", HIL.A00(12), (byte) 11, 5);
    public static final C58942lE A0X = ECH.A0Z("shouldFetchAllAssets", (byte) 2);
    public static final C58942lE A0c = ECF.A0z("threadViewMode", (byte) 8, 7);
    public static final C58942lE A03 = ECF.A0z("backgroundAsset", (byte) 12, 8);
    public static final C58942lE A0V = ECH.A0b("reactionPack", (byte) 12);
    public static final C58942lE A0I = ECF.A0z("iconAsset", (byte) 12, 10);
    public static final C58942lE A05 = ECF.A0z("backgroundGradientColors", (byte) 15, 11);
    public static final C58942lE A0e = ECF.A0z("titleBarBackgroundColor", (byte) 11, 12);
    public static final C58942lE A06 = ECH.A0c("composerBackgroundColor", (byte) 11);
    public static final C58942lE A0g = ECK.A0y("titleBarTextColor", (byte) 11);
    public static final C58942lE A0d = ECF.A0z("titleBarAttributionColor", (byte) 11, 15);
    public static final C58942lE A07 = ECK.A0z("composerInputBackgroundColor", (byte) 11);
    public static final C58942lE A0A = ECK.A10("composerInputPlaceholderColor", (byte) 11);
    public static final C58942lE A0L = ECF.A0z("inboundMessageGradientColors", (byte) 15, 18);
    public static final C58942lE A02 = ECF.A0z("appColorMode", (byte) 8, 19);
    public static final C58942lE A01 = ECF.A0z("alternativeThemes", (byte) 15, 20);
    public static final C58942lE A0f = ECF.A0z("titleBarButtonTintColor", (byte) 11, 21);
    public static final C58942lE A0B = ECF.A0z("composerTintColor", (byte) 11, 22);
    public static final C58942lE A0C = ECF.A0z("composerUnselectedTintColor", (byte) 11, 23);
    public static final C58942lE A08 = ECF.A0z("composerInputBorderColor", (byte) 11, 24);
    public static final C58942lE A09 = ECF.A0z("composerInputBorderWidth", (byte) 8, 25);
    public static final C58942lE A0T = ECF.A0z("messageTextColor", (byte) 11, 26);
    public static final C58942lE A0P = ECF.A0z("messageBorderColor", (byte) 11, 27);
    public static final C58942lE A0Q = ECF.A0z("messageBorderWidth", (byte) 8, 28);
    public static final C58942lE A0R = ECF.A0z("messageLargeCornerRadius", (byte) 8, 29);
    public static final C58942lE A0S = ECF.A0z("messageSmallCornerRadius", (byte) 8, 30);
    public static final C58942lE A0O = ECF.A0z("inboundMessageTextColor", (byte) 11, 31);
    public static final C58942lE A0J = ECF.A0z("inboundMessageBorderColor", (byte) 11, 32);
    public static final C58942lE A0K = ECF.A0z("inboundMessageBorderWidth", (byte) 8, 33);
    public static final C58942lE A0M = ECF.A0z("inboundMessageLargeCornerRadius", (byte) 8, 34);
    public static final C58942lE A0N = ECF.A0z("inboundMessageSmallCornerRadius", (byte) 8, 35);
    public static final C58942lE A0D = ECF.A0z("deliveryReceiptColor", (byte) 11, 36);
    public static final C58942lE A0Y = ECF.A0z("tertiaryTextColor", (byte) 11, 37);
    public static final C58942lE A0U = ECF.A0z("primaryButtonBackgroundColor", (byte) 11, 38);
    public static final C58942lE A0H = ECF.A0z("hotLikeColor", (byte) 11, 39);
    public static final C58942lE A0i = ECF.A0z("voiceRecordSoundwaveColor", (byte) 11, 40);
    public static final C58942lE A0W = ECF.A0z("reactionPillBackgroundColor", (byte) 11, 41);
    public static final C58942lE A0h = ECF.A0z("variantHash", (byte) 11, 42);
    public static final C58942lE A0G = ECF.A0z("hashProviders", (byte) 15, 43);
    public static final C58942lE A0b = ECF.A0z("threadThemePayloads", (byte) 15, 44);
    public static final C58942lE A04 = ECF.A0z("backgroundGradients", (byte) 11, 45);

    /* JADX WARN: Code restructure failed: missing block: B:754:0x0363, code lost:
    
        r60.A0p();
        r3 = new p000X.C35836H4a();
        r3.fbid = r22;
        r3.reactionName = r23;
        r3.reactionEmoji = r24;
        r3.keyframeAssetUri = r25;
        r3.staticAssetUriMap = r4;
        redex.C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        p000X.C35836H4a.A00(r3);
        r6.add(r3);
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:826:0x0483, code lost:
    
        p000X.AbstractC30253EFc.A0E();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static H5M A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0o();
        String strA0l = null;
        C35827H3r c35827H3rA00 = null;
        Long lA0C = null;
        String strA0l2 = null;
        ArrayList arrayList = null;
        String strA0l3 = null;
        Boolean boolA09 = null;
        Integer numA0B = null;
        C35770H1m c35770H1m = null;
        H2E h2e = null;
        C35771H1n c35771H1n = null;
        ArrayList arrayList2 = null;
        String strA0l4 = null;
        String strA0l5 = null;
        String strA0l6 = null;
        String strA0l7 = null;
        String strA0l8 = null;
        String strA0l9 = null;
        ArrayList arrayList3 = null;
        Integer numA0B2 = null;
        ArrayList arrayList4 = null;
        String strA0l10 = null;
        String strA0l11 = null;
        String strA0l12 = null;
        String strA0l13 = null;
        Integer numA0B3 = null;
        String strA0l14 = null;
        String strA0l15 = null;
        Integer numA0B4 = null;
        Integer numA0B5 = null;
        Integer numA0B6 = null;
        String strA0l16 = null;
        String strA0l17 = null;
        Integer numA0B7 = null;
        Integer numA0B8 = null;
        Integer numA0B9 = null;
        String strA0l18 = null;
        String strA0l19 = null;
        String strA0l20 = null;
        String strA0l21 = null;
        String strA0l22 = null;
        String strA0l23 = null;
        String strA0l24 = null;
        ArrayList arrayList5 = null;
        ArrayList arrayList6 = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                abstractC30253EFc.A0p();
                H5M h5m = new H5M();
                h5m.threadKey = c35827H3rA00;
                h5m.themeId = lA0C;
                h5m.fallbackColor = strA0l2;
                h5m.gradientColors = arrayList;
                h5m.accessibilityLabel = strA0l3;
                h5m.shouldFetchAllAssets = boolA09;
                h5m.threadViewMode = numA0B;
                h5m.backgroundAsset = c35770H1m;
                h5m.reactionPack = h2e;
                h5m.iconAsset = c35771H1n;
                h5m.backgroundGradientColors = arrayList2;
                h5m.titleBarBackgroundColor = strA0l4;
                h5m.composerBackgroundColor = strA0l5;
                h5m.titleBarTextColor = strA0l6;
                h5m.titleBarAttributionColor = strA0l7;
                h5m.composerInputBackgroundColor = strA0l8;
                h5m.composerInputPlaceholderColor = strA0l9;
                h5m.inboundMessageGradientColors = arrayList3;
                h5m.appColorMode = numA0B2;
                h5m.alternativeThemes = arrayList4;
                h5m.titleBarButtonTintColor = strA0l10;
                h5m.composerTintColor = strA0l11;
                h5m.composerUnselectedTintColor = strA0l12;
                h5m.composerInputBorderColor = strA0l13;
                h5m.composerInputBorderWidth = numA0B3;
                h5m.messageTextColor = strA0l14;
                h5m.messageBorderColor = strA0l15;
                h5m.messageBorderWidth = numA0B4;
                h5m.messageLargeCornerRadius = numA0B5;
                h5m.messageSmallCornerRadius = numA0B6;
                h5m.inboundMessageTextColor = strA0l16;
                h5m.inboundMessageBorderColor = strA0l17;
                h5m.inboundMessageBorderWidth = numA0B7;
                h5m.inboundMessageLargeCornerRadius = numA0B8;
                h5m.inboundMessageSmallCornerRadius = numA0B9;
                h5m.deliveryReceiptColor = strA0l18;
                h5m.tertiaryTextColor = strA0l19;
                h5m.primaryButtonBackgroundColor = strA0l20;
                h5m.hotLikeColor = strA0l21;
                h5m.voiceRecordSoundwaveColor = strA0l22;
                h5m.reactionPillBackgroundColor = strA0l23;
                h5m.variantHash = strA0l24;
                h5m.hashProviders = arrayList5;
                h5m.threadThemePayloads = arrayList6;
                h5m.backgroundGradients = strA0l;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                h5m.A01();
                return h5m;
            }
            switch (c58942lEA0h.A03) {
                case 1:
                    if (b == 12) {
                        c35827H3rA00 = C35827H3r.A00(abstractC30253EFc);
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 2:
                    if (b == 10) {
                        lA0C = AbstractC30253EFc.A0C(abstractC30253EFc);
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 3:
                    if (b == 11) {
                        strA0l2 = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 4:
                    if (b == 15) {
                        int i = abstractC30253EFc.A0i().A01;
                        arrayList = new ArrayList(ECJ.A00(i));
                        if (i < 0) {
                            break;
                        } else {
                            for (int i2 = 0; i2 < i; i2++) {
                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayList);
                            }
                        }
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 5:
                    if (b == 11) {
                        strA0l3 = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 6:
                    if (b == 2) {
                        boolA09 = AbstractC30253EFc.A09(abstractC30253EFc);
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 7:
                    if (b == 8) {
                        numA0B = AbstractC30253EFc.A0B(abstractC30253EFc);
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 8:
                    if (b == 12) {
                        abstractC30253EFc.A0o();
                        Long lA0C2 = null;
                        HashMap mapA1H = null;
                        while (true) {
                            C58942lE c58942lEA0h2 = abstractC30253EFc.A0h();
                            byte b2 = c58942lEA0h2.A00;
                            if (b2 == 0) {
                                abstractC30253EFc.A0p();
                                c35770H1m = new C35770H1m();
                                c35770H1m.fbid = lA0C2;
                                c35770H1m.uriMap = mapA1H;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                if (lA0C2 == null) {
                                    throw FEj.A02(c35770H1m, "Required field 'fbid' was not present! Struct: ");
                                }
                                if (mapA1H == null) {
                                    throw FEj.A02(c35770H1m, "Required field 'uriMap' was not present! Struct: ");
                                }
                            } else {
                                short s = c58942lEA0h2.A03;
                                if (s != 1) {
                                    if (s == 2 && b2 == 13) {
                                        int iA06 = AbstractC30253EFc.A06(abstractC30253EFc);
                                        mapA1H = ECK.A1H(iA06 * 2);
                                        if (iA06 < 0) {
                                            break;
                                        } else {
                                            for (int i3 = 0; i3 < iA06; i3++) {
                                                AbstractC30253EFc.A0N(abstractC30253EFc, mapA1H);
                                            }
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFc, b2);
                                    }
                                } else if (b2 == 10) {
                                    lA0C2 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b2);
                                }
                            }
                        }
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                    break;
                case 9:
                    if (b == 12) {
                        abstractC30253EFc.A0o();
                        Long lA0C3 = null;
                        H4R h4r = null;
                        ArrayList arrayListA1F = null;
                        while (true) {
                            C58942lE c58942lEA0h3 = abstractC30253EFc.A0h();
                            byte b3 = c58942lEA0h3.A00;
                            if (b3 == 0) {
                                abstractC30253EFc.A0p();
                                h2e = new H2E();
                                h2e.fbid = lA0C3;
                                h2e.fontAsset = h4r;
                                h2e.reactionAssets = arrayListA1F;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                if (lA0C3 == null) {
                                    throw FEj.A01(h2e, "Required field 'fbid' was not present! Struct: ");
                                }
                            } else {
                                short s2 = c58942lEA0h3.A03;
                                if (s2 != 1) {
                                    if (s2 != 2) {
                                        if (s2 == 3 && b3 == 15) {
                                            int iA07 = AbstractC30253EFc.A07(abstractC30253EFc);
                                            int i4 = 0;
                                            arrayListA1F = ECK.A1F(iA07);
                                            if (iA07 < 0) {
                                                break;
                                            } else {
                                                while (i4 < iA07) {
                                                    abstractC30253EFc.A0o();
                                                    HashMap mapA1H2 = null;
                                                    Long lA0C4 = null;
                                                    String strA0l25 = null;
                                                    String strA0l26 = null;
                                                    String strA0l27 = null;
                                                    while (true) {
                                                        C58942lE c58942lEA0h4 = abstractC30253EFc.A0h();
                                                        byte b4 = c58942lEA0h4.A00;
                                                        if (b4 == 0) {
                                                            break;
                                                        }
                                                        short s3 = c58942lEA0h4.A03;
                                                        if (s3 != 1) {
                                                            if (s3 != 2) {
                                                                if (s3 != 3) {
                                                                    if (s3 != 4) {
                                                                        if (s3 == 5 && b4 == 13) {
                                                                            int iA062 = AbstractC30253EFc.A06(abstractC30253EFc);
                                                                            mapA1H2 = ECK.A1H(iA062 * 2);
                                                                            if (iA062 < 0) {
                                                                                break;
                                                                            } else {
                                                                                for (int i5 = 0; i5 < iA062; i5++) {
                                                                                    AbstractC30253EFc.A0N(abstractC30253EFc, mapA1H2);
                                                                                }
                                                                            }
                                                                        } else {
                                                                            TIF.A00(abstractC30253EFc, b4);
                                                                        }
                                                                    } else if (b4 == 11) {
                                                                        strA0l27 = abstractC30253EFc.A0l();
                                                                    } else {
                                                                        TIF.A00(abstractC30253EFc, b4);
                                                                    }
                                                                } else if (b4 == 11) {
                                                                    strA0l26 = abstractC30253EFc.A0l();
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b4);
                                                                }
                                                            } else if (b4 == 11) {
                                                                strA0l25 = abstractC30253EFc.A0l();
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b4);
                                                            }
                                                        } else if (b4 == 10) {
                                                            lA0C4 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b4);
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFc, b3);
                                        }
                                    } else if (b3 == 12) {
                                        abstractC30253EFc.A0o();
                                        Long lA0C5 = null;
                                        String strA0l28 = null;
                                        String strA0l29 = null;
                                        String strA0l30 = null;
                                        while (true) {
                                            C58942lE c58942lEA0h5 = abstractC30253EFc.A0h();
                                            byte b5 = c58942lEA0h5.A00;
                                            if (b5 == 0) {
                                                abstractC30253EFc.A0p();
                                                h4r = new H4R();
                                                h4r.fbid = lA0C5;
                                                h4r.name = strA0l28;
                                                h4r.version = strA0l29;
                                                h4r.assetUri = strA0l30;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                H4R.A00(h4r);
                                            } else {
                                                short s4 = c58942lEA0h5.A03;
                                                if (s4 != 1) {
                                                    if (s4 != 2) {
                                                        if (s4 != 3) {
                                                            if (s4 == 4 && b5 == 11) {
                                                                strA0l30 = abstractC30253EFc.A0l();
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b5);
                                                            }
                                                        } else if (b5 == 11) {
                                                            strA0l29 = abstractC30253EFc.A0l();
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b5);
                                                        }
                                                    } else if (b5 == 11) {
                                                        strA0l28 = abstractC30253EFc.A0l();
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b5);
                                                    }
                                                } else if (b5 == 10) {
                                                    lA0C5 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b5);
                                                }
                                            }
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFc, b3);
                                    }
                                } else if (b3 == 10) {
                                    lA0C3 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b3);
                                }
                            }
                        }
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                    break;
                case 10:
                    if (b == 12) {
                        abstractC30253EFc.A0o();
                        Long lA0C6 = null;
                        HashMap mapA1H3 = null;
                        while (true) {
                            C58942lE c58942lEA0h6 = abstractC30253EFc.A0h();
                            byte b6 = c58942lEA0h6.A00;
                            if (b6 == 0) {
                                abstractC30253EFc.A0p();
                                c35771H1n = new C35771H1n();
                                c35771H1n.fbid = lA0C6;
                                c35771H1n.uriMap = mapA1H3;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                if (lA0C6 == null) {
                                    throw FEj.A02(c35771H1n, "Required field 'fbid' was not present! Struct: ");
                                }
                                if (mapA1H3 == null) {
                                    throw FEj.A02(c35771H1n, "Required field 'uriMap' was not present! Struct: ");
                                }
                            } else {
                                short s5 = c58942lEA0h6.A03;
                                if (s5 != 1) {
                                    if (s5 == 2 && b6 == 13) {
                                        int iA063 = AbstractC30253EFc.A06(abstractC30253EFc);
                                        mapA1H3 = ECK.A1H(iA063 * 2);
                                        if (iA063 < 0) {
                                            break;
                                        } else {
                                            for (int i6 = 0; i6 < iA063; i6++) {
                                                AbstractC30253EFc.A0N(abstractC30253EFc, mapA1H3);
                                            }
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFc, b6);
                                    }
                                } else if (b6 == 10) {
                                    lA0C6 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b6);
                                }
                            }
                        }
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                    break;
                case 11:
                    if (b == 15) {
                        int i7 = abstractC30253EFc.A0i().A01;
                        arrayList2 = new ArrayList(ECJ.A00(i7));
                        if (i7 < 0) {
                            break;
                        } else {
                            for (int i8 = 0; i8 < i7; i8++) {
                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayList2);
                            }
                        }
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 12:
                    if (b == 11) {
                        strA0l4 = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 13:
                    if (b == 11) {
                        strA0l5 = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 14:
                    if (b == 11) {
                        strA0l6 = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 15:
                    if (b == 11) {
                        strA0l7 = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 16:
                    if (b == 11) {
                        strA0l8 = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 17:
                    if (b == 11) {
                        strA0l9 = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 18:
                    if (b == 15) {
                        int i9 = abstractC30253EFc.A0i().A01;
                        arrayList3 = new ArrayList(ECJ.A00(i9));
                        if (i9 < 0) {
                            break;
                        } else {
                            for (int i10 = 0; i10 < i9; i10++) {
                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayList3);
                            }
                        }
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 19:
                    if (b == 8) {
                        numA0B2 = AbstractC30253EFc.A0B(abstractC30253EFc);
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 20:
                    if (b == 15) {
                        int i11 = abstractC30253EFc.A0i().A01;
                        arrayList4 = new ArrayList(ECJ.A00(i11));
                        if (i11 < 0) {
                            break;
                        } else {
                            for (int i12 = 0; i12 < i11; i12++) {
                                arrayList4.add(A00(abstractC30253EFc));
                            }
                        }
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 21:
                    if (b == 11) {
                        strA0l10 = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 22:
                    if (b == 11) {
                        strA0l11 = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 23:
                    if (b == 11) {
                        strA0l12 = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 24:
                    if (b == 11) {
                        strA0l13 = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 25:
                    if (b == 8) {
                        numA0B3 = AbstractC30253EFc.A0B(abstractC30253EFc);
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 26:
                    if (b == 11) {
                        strA0l14 = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 27:
                    if (b == 11) {
                        strA0l15 = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 28:
                    if (b == 8) {
                        numA0B4 = AbstractC30253EFc.A0B(abstractC30253EFc);
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 29:
                    if (b == 8) {
                        numA0B5 = AbstractC30253EFc.A0B(abstractC30253EFc);
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 30:
                    if (b == 8) {
                        numA0B6 = AbstractC30253EFc.A0B(abstractC30253EFc);
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 31:
                    if (b == 11) {
                        strA0l16 = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 32:
                    if (b == 11) {
                        strA0l17 = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                    if (b == 8) {
                        numA0B7 = AbstractC30253EFc.A0B(abstractC30253EFc);
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 34:
                    if (b == 8) {
                        numA0B8 = AbstractC30253EFc.A0B(abstractC30253EFc);
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                    if (b == 8) {
                        numA0B9 = AbstractC30253EFc.A0B(abstractC30253EFc);
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 36:
                    if (b == 11) {
                        strA0l18 = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                    if (b == 11) {
                        strA0l19 = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                    if (b == 11) {
                        strA0l20 = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                    if (b == 11) {
                        strA0l21 = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                    if (b == 11) {
                        strA0l22 = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                    if (b == 11) {
                        strA0l23 = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                    if (b == 11) {
                        strA0l24 = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                    if (b == 15) {
                        int i13 = abstractC30253EFc.A0i().A01;
                        arrayList5 = new ArrayList(ECJ.A00(i13));
                        if (i13 < 0) {
                            break;
                        } else {
                            for (int i14 = 0; i14 < i13; i14++) {
                                AnonymousClass001.A1J(arrayList5, abstractC30253EFc.A0f());
                            }
                        }
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 44:
                    if (b == 15) {
                        int i15 = abstractC30253EFc.A0i().A01;
                        arrayList6 = new ArrayList(ECJ.A00(i15));
                        int iA09 = 0;
                        if (i15 < 0) {
                            break;
                        } else {
                            while (iA09 < i15) {
                                abstractC30253EFc.A0o();
                                String strA0l31 = null;
                                String strA0l32 = null;
                                String strA0l33 = null;
                                Long lA0C7 = null;
                                while (true) {
                                    C58942lE c58942lEA0h7 = abstractC30253EFc.A0h();
                                    byte b7 = c58942lEA0h7.A00;
                                    if (b7 == 0) {
                                        break;
                                    }
                                    short s6 = c58942lEA0h7.A03;
                                    if (s6 != 1) {
                                        if (s6 != 2) {
                                            if (s6 != 3) {
                                                if (s6 == 4 && b7 == 10) {
                                                    lA0C7 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b7);
                                                }
                                            } else if (b7 == 11) {
                                                strA0l33 = abstractC30253EFc.A0l();
                                            } else {
                                                TIF.A00(abstractC30253EFc, b7);
                                            }
                                        } else if (b7 == 11) {
                                            strA0l32 = abstractC30253EFc.A0l();
                                        } else {
                                            TIF.A00(abstractC30253EFc, b7);
                                        }
                                    } else if (b7 == 11) {
                                        strA0l31 = abstractC30253EFc.A0l();
                                    } else {
                                        TIF.A00(abstractC30253EFc, b7);
                                    }
                                }
                                abstractC30253EFc.A0p();
                                H2Z h2z = new H2Z();
                                h2z.payloadKey = strA0l31;
                                h2z.value = strA0l32;
                                h2z.expirationTimestampMs = strA0l33;
                                h2z.participantID = lA0C7;
                                iA09 = ECK.A09(h2z, arrayList6, iA09);
                            }
                        }
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                    break;
                case 45:
                    if (b == 11) {
                        strA0l = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                default:
                    TIF.A00(abstractC30253EFc, b);
            }
        }
        AbstractC30253EFc.A0D();
        throw C0RU.createAndThrow();
    }

    private void A01() {
        if (this.threadKey == null) {
            throw FEj.A00(this);
        }
        if (this.themeId == null) {
            throw FEj.A02(this, "Required field 'themeId' was not present! Struct: ");
        }
        if (this.fallbackColor == null) {
            throw FEj.A02(this, "Required field 'fallbackColor' was not present! Struct: ");
        }
        if (this.accessibilityLabel == null) {
            throw FEj.A02(this, "Required field 'accessibilityLabel' was not present! Struct: ");
        }
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        A01();
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A0a);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.themeId != null) {
            abstractC30253EFc.A0y(A0Z);
            C18Q.A0T(abstractC30253EFc, this.themeId);
        }
        if (this.fallbackColor != null) {
            abstractC30253EFc.A0y(A0E);
            abstractC30253EFc.A12(this.fallbackColor);
        }
        if (this.gradientColors != null) {
            abstractC30253EFc.A0y(A0F);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.gradientColors, (byte) 11);
            Iterator it = this.gradientColors.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it);
            }
        }
        if (this.accessibilityLabel != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.accessibilityLabel);
        }
        if (this.shouldFetchAllAssets != null) {
            abstractC30253EFc.A0y(A0X);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.shouldFetchAllAssets);
        }
        if (this.threadViewMode != null) {
            abstractC30253EFc.A0y(A0c);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.threadViewMode);
        }
        if (this.backgroundAsset != null) {
            abstractC30253EFc.A0y(A03);
            this.backgroundAsset.DM3(abstractC30253EFc);
        }
        if (this.reactionPack != null) {
            abstractC30253EFc.A0y(A0V);
            this.reactionPack.DM3(abstractC30253EFc);
        }
        if (this.iconAsset != null) {
            abstractC30253EFc.A0y(A0I);
            this.iconAsset.DM3(abstractC30253EFc);
        }
        if (this.backgroundGradientColors != null) {
            abstractC30253EFc.A0y(A05);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.backgroundGradientColors, (byte) 11);
            Iterator it2 = this.backgroundGradientColors.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it2);
            }
        }
        if (this.titleBarBackgroundColor != null) {
            abstractC30253EFc.A0y(A0e);
            abstractC30253EFc.A12(this.titleBarBackgroundColor);
        }
        if (this.composerBackgroundColor != null) {
            abstractC30253EFc.A0y(A06);
            abstractC30253EFc.A12(this.composerBackgroundColor);
        }
        if (this.titleBarTextColor != null) {
            abstractC30253EFc.A0y(A0g);
            abstractC30253EFc.A12(this.titleBarTextColor);
        }
        if (this.titleBarAttributionColor != null) {
            abstractC30253EFc.A0y(A0d);
            abstractC30253EFc.A12(this.titleBarAttributionColor);
        }
        if (this.composerInputBackgroundColor != null) {
            abstractC30253EFc.A0y(A07);
            abstractC30253EFc.A12(this.composerInputBackgroundColor);
        }
        if (this.composerInputPlaceholderColor != null) {
            abstractC30253EFc.A0y(A0A);
            abstractC30253EFc.A12(this.composerInputPlaceholderColor);
        }
        if (this.inboundMessageGradientColors != null) {
            abstractC30253EFc.A0y(A0L);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.inboundMessageGradientColors, (byte) 11);
            Iterator it3 = this.inboundMessageGradientColors.iterator();
            while (it3.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it3);
            }
        }
        if (this.appColorMode != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.appColorMode);
        }
        if (this.alternativeThemes != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.alternativeThemes, (byte) 12);
            Iterator it4 = this.alternativeThemes.iterator();
            while (it4.hasNext()) {
                ((H5M) it4.next()).DM3(abstractC30253EFc);
            }
        }
        if (this.titleBarButtonTintColor != null) {
            abstractC30253EFc.A0y(A0f);
            abstractC30253EFc.A12(this.titleBarButtonTintColor);
        }
        if (this.composerTintColor != null) {
            abstractC30253EFc.A0y(A0B);
            abstractC30253EFc.A12(this.composerTintColor);
        }
        if (this.composerUnselectedTintColor != null) {
            abstractC30253EFc.A0y(A0C);
            abstractC30253EFc.A12(this.composerUnselectedTintColor);
        }
        if (this.composerInputBorderColor != null) {
            abstractC30253EFc.A0y(A08);
            abstractC30253EFc.A12(this.composerInputBorderColor);
        }
        if (this.composerInputBorderWidth != null) {
            abstractC30253EFc.A0y(A09);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.composerInputBorderWidth);
        }
        if (this.messageTextColor != null) {
            abstractC30253EFc.A0y(A0T);
            abstractC30253EFc.A12(this.messageTextColor);
        }
        if (this.messageBorderColor != null) {
            abstractC30253EFc.A0y(A0P);
            abstractC30253EFc.A12(this.messageBorderColor);
        }
        if (this.messageBorderWidth != null) {
            abstractC30253EFc.A0y(A0Q);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.messageBorderWidth);
        }
        if (this.messageLargeCornerRadius != null) {
            abstractC30253EFc.A0y(A0R);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.messageLargeCornerRadius);
        }
        if (this.messageSmallCornerRadius != null) {
            abstractC30253EFc.A0y(A0S);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.messageSmallCornerRadius);
        }
        if (this.inboundMessageTextColor != null) {
            abstractC30253EFc.A0y(A0O);
            abstractC30253EFc.A12(this.inboundMessageTextColor);
        }
        if (this.inboundMessageBorderColor != null) {
            abstractC30253EFc.A0y(A0J);
            abstractC30253EFc.A12(this.inboundMessageBorderColor);
        }
        if (this.inboundMessageBorderWidth != null) {
            abstractC30253EFc.A0y(A0K);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.inboundMessageBorderWidth);
        }
        if (this.inboundMessageLargeCornerRadius != null) {
            abstractC30253EFc.A0y(A0M);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.inboundMessageLargeCornerRadius);
        }
        if (this.inboundMessageSmallCornerRadius != null) {
            abstractC30253EFc.A0y(A0N);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.inboundMessageSmallCornerRadius);
        }
        if (this.deliveryReceiptColor != null) {
            abstractC30253EFc.A0y(A0D);
            abstractC30253EFc.A12(this.deliveryReceiptColor);
        }
        if (this.tertiaryTextColor != null) {
            abstractC30253EFc.A0y(A0Y);
            abstractC30253EFc.A12(this.tertiaryTextColor);
        }
        if (this.primaryButtonBackgroundColor != null) {
            abstractC30253EFc.A0y(A0U);
            abstractC30253EFc.A12(this.primaryButtonBackgroundColor);
        }
        if (this.hotLikeColor != null) {
            abstractC30253EFc.A0y(A0H);
            abstractC30253EFc.A12(this.hotLikeColor);
        }
        if (this.voiceRecordSoundwaveColor != null) {
            abstractC30253EFc.A0y(A0i);
            abstractC30253EFc.A12(this.voiceRecordSoundwaveColor);
        }
        if (this.reactionPillBackgroundColor != null) {
            abstractC30253EFc.A0y(A0W);
            abstractC30253EFc.A12(this.reactionPillBackgroundColor);
        }
        if (this.variantHash != null) {
            abstractC30253EFc.A0y(A0h);
            abstractC30253EFc.A12(this.variantHash);
        }
        if (this.hashProviders != null) {
            abstractC30253EFc.A0y(A0G);
            AbstractC30253EFc.A0U(abstractC30253EFc, this.hashProviders);
            Iterator it5 = this.hashProviders.iterator();
            while (it5.hasNext()) {
                AbstractC30253EFc.A0J(abstractC30253EFc, (Number) it5.next());
            }
        }
        if (this.threadThemePayloads != null) {
            abstractC30253EFc.A0y(A0b);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.threadThemePayloads, (byte) 12);
            Iterator it6 = this.threadThemePayloads.iterator();
            while (it6.hasNext()) {
                ((H2Z) it6.next()).DM3(abstractC30253EFc);
            }
        }
        if (this.backgroundGradients != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A12(this.backgroundGradients);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H5M) {
                    H5M h5m = (H5M) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h5m.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        Long l = this.themeId;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = h5m.themeId;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            String str = this.fallbackColor;
                            boolean zA1S3 = AnonymousClass001.A1S(str);
                            String str2 = h5m.fallbackColor;
                            if (GTE.A0D(str, str2, zA1S3, AnonymousClass001.A1S(str2))) {
                                List list = this.gradientColors;
                                boolean zA1S4 = AnonymousClass001.A1S(list);
                                List list2 = h5m.gradientColors;
                                if (GTE.A0E(list, list2, zA1S4, AnonymousClass001.A1S(list2))) {
                                    String str3 = this.accessibilityLabel;
                                    boolean zA1S5 = AnonymousClass001.A1S(str3);
                                    String str4 = h5m.accessibilityLabel;
                                    if (GTE.A0D(str3, str4, zA1S5, AnonymousClass001.A1S(str4))) {
                                        Boolean bool = this.shouldFetchAllAssets;
                                        boolean zA1S6 = AnonymousClass001.A1S(bool);
                                        Boolean bool2 = h5m.shouldFetchAllAssets;
                                        if (GTE.A07(bool, bool2, zA1S6, AnonymousClass001.A1S(bool2))) {
                                            Integer num = this.threadViewMode;
                                            boolean zA1S7 = AnonymousClass001.A1S(num);
                                            Integer num2 = h5m.threadViewMode;
                                            if (GTE.A0A(num, num2, zA1S7, AnonymousClass001.A1S(num2))) {
                                                C35770H1m c35770H1m = this.backgroundAsset;
                                                boolean zA1S8 = AnonymousClass001.A1S(c35770H1m);
                                                C35770H1m c35770H1m2 = h5m.backgroundAsset;
                                                if (GTE.A05(c35770H1m, c35770H1m2, zA1S8, AnonymousClass001.A1S(c35770H1m2))) {
                                                    H2E h2e = this.reactionPack;
                                                    boolean zA1S9 = AnonymousClass001.A1S(h2e);
                                                    H2E h2e2 = h5m.reactionPack;
                                                    if (GTE.A05(h2e, h2e2, zA1S9, AnonymousClass001.A1S(h2e2))) {
                                                        C35771H1n c35771H1n = this.iconAsset;
                                                        boolean zA1S10 = AnonymousClass001.A1S(c35771H1n);
                                                        C35771H1n c35771H1n2 = h5m.iconAsset;
                                                        if (GTE.A05(c35771H1n, c35771H1n2, zA1S10, AnonymousClass001.A1S(c35771H1n2))) {
                                                            List list3 = this.backgroundGradientColors;
                                                            boolean zA1S11 = AnonymousClass001.A1S(list3);
                                                            List list4 = h5m.backgroundGradientColors;
                                                            if (GTE.A0E(list3, list4, zA1S11, AnonymousClass001.A1S(list4))) {
                                                                String str5 = this.titleBarBackgroundColor;
                                                                boolean zA1S12 = AnonymousClass001.A1S(str5);
                                                                String str6 = h5m.titleBarBackgroundColor;
                                                                if (GTE.A0D(str5, str6, zA1S12, AnonymousClass001.A1S(str6))) {
                                                                    String str7 = this.composerBackgroundColor;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(str7);
                                                                    String str8 = h5m.composerBackgroundColor;
                                                                    if (GTE.A0D(str7, str8, zA1S13, AnonymousClass001.A1S(str8))) {
                                                                        String str9 = this.titleBarTextColor;
                                                                        boolean zA1S14 = AnonymousClass001.A1S(str9);
                                                                        String str10 = h5m.titleBarTextColor;
                                                                        if (GTE.A0D(str9, str10, zA1S14, AnonymousClass001.A1S(str10))) {
                                                                            String str11 = this.titleBarAttributionColor;
                                                                            boolean zA1S15 = AnonymousClass001.A1S(str11);
                                                                            String str12 = h5m.titleBarAttributionColor;
                                                                            if (GTE.A0D(str11, str12, zA1S15, AnonymousClass001.A1S(str12))) {
                                                                                String str13 = this.composerInputBackgroundColor;
                                                                                boolean zA1S16 = AnonymousClass001.A1S(str13);
                                                                                String str14 = h5m.composerInputBackgroundColor;
                                                                                if (GTE.A0D(str13, str14, zA1S16, AnonymousClass001.A1S(str14))) {
                                                                                    String str15 = this.composerInputPlaceholderColor;
                                                                                    boolean zA1S17 = AnonymousClass001.A1S(str15);
                                                                                    String str16 = h5m.composerInputPlaceholderColor;
                                                                                    if (GTE.A0D(str15, str16, zA1S17, AnonymousClass001.A1S(str16))) {
                                                                                        List list5 = this.inboundMessageGradientColors;
                                                                                        boolean zA1S18 = AnonymousClass001.A1S(list5);
                                                                                        List list6 = h5m.inboundMessageGradientColors;
                                                                                        if (GTE.A0E(list5, list6, zA1S18, AnonymousClass001.A1S(list6))) {
                                                                                            Integer num3 = this.appColorMode;
                                                                                            boolean zA1S19 = AnonymousClass001.A1S(num3);
                                                                                            Integer num4 = h5m.appColorMode;
                                                                                            if (GTE.A0A(num3, num4, zA1S19, AnonymousClass001.A1S(num4))) {
                                                                                                List list7 = this.alternativeThemes;
                                                                                                boolean zA1S20 = AnonymousClass001.A1S(list7);
                                                                                                List list8 = h5m.alternativeThemes;
                                                                                                if (GTE.A0E(list7, list8, zA1S20, AnonymousClass001.A1S(list8))) {
                                                                                                    String str17 = this.titleBarButtonTintColor;
                                                                                                    boolean zA1S21 = AnonymousClass001.A1S(str17);
                                                                                                    String str18 = h5m.titleBarButtonTintColor;
                                                                                                    if (GTE.A0D(str17, str18, zA1S21, AnonymousClass001.A1S(str18))) {
                                                                                                        String str19 = this.composerTintColor;
                                                                                                        boolean zA1S22 = AnonymousClass001.A1S(str19);
                                                                                                        String str20 = h5m.composerTintColor;
                                                                                                        if (GTE.A0D(str19, str20, zA1S22, AnonymousClass001.A1S(str20))) {
                                                                                                            String str21 = this.composerUnselectedTintColor;
                                                                                                            boolean zA1S23 = AnonymousClass001.A1S(str21);
                                                                                                            String str22 = h5m.composerUnselectedTintColor;
                                                                                                            if (GTE.A0D(str21, str22, zA1S23, AnonymousClass001.A1S(str22))) {
                                                                                                                String str23 = this.composerInputBorderColor;
                                                                                                                boolean zA1S24 = AnonymousClass001.A1S(str23);
                                                                                                                String str24 = h5m.composerInputBorderColor;
                                                                                                                if (GTE.A0D(str23, str24, zA1S24, AnonymousClass001.A1S(str24))) {
                                                                                                                    Integer num5 = this.composerInputBorderWidth;
                                                                                                                    boolean zA1S25 = AnonymousClass001.A1S(num5);
                                                                                                                    Integer num6 = h5m.composerInputBorderWidth;
                                                                                                                    if (GTE.A0A(num5, num6, zA1S25, AnonymousClass001.A1S(num6))) {
                                                                                                                        String str25 = this.messageTextColor;
                                                                                                                        boolean zA1S26 = AnonymousClass001.A1S(str25);
                                                                                                                        String str26 = h5m.messageTextColor;
                                                                                                                        if (GTE.A0D(str25, str26, zA1S26, AnonymousClass001.A1S(str26))) {
                                                                                                                            String str27 = this.messageBorderColor;
                                                                                                                            boolean zA1S27 = AnonymousClass001.A1S(str27);
                                                                                                                            String str28 = h5m.messageBorderColor;
                                                                                                                            if (GTE.A0D(str27, str28, zA1S27, AnonymousClass001.A1S(str28))) {
                                                                                                                                Integer num7 = this.messageBorderWidth;
                                                                                                                                boolean zA1S28 = AnonymousClass001.A1S(num7);
                                                                                                                                Integer num8 = h5m.messageBorderWidth;
                                                                                                                                if (GTE.A0A(num7, num8, zA1S28, AnonymousClass001.A1S(num8))) {
                                                                                                                                    Integer num9 = this.messageLargeCornerRadius;
                                                                                                                                    boolean zA1S29 = AnonymousClass001.A1S(num9);
                                                                                                                                    Integer num10 = h5m.messageLargeCornerRadius;
                                                                                                                                    if (GTE.A0A(num9, num10, zA1S29, AnonymousClass001.A1S(num10))) {
                                                                                                                                        Integer num11 = this.messageSmallCornerRadius;
                                                                                                                                        boolean zA1S30 = AnonymousClass001.A1S(num11);
                                                                                                                                        Integer num12 = h5m.messageSmallCornerRadius;
                                                                                                                                        if (GTE.A0A(num11, num12, zA1S30, AnonymousClass001.A1S(num12))) {
                                                                                                                                            String str29 = this.inboundMessageTextColor;
                                                                                                                                            boolean zA1S31 = AnonymousClass001.A1S(str29);
                                                                                                                                            String str30 = h5m.inboundMessageTextColor;
                                                                                                                                            if (GTE.A0D(str29, str30, zA1S31, AnonymousClass001.A1S(str30))) {
                                                                                                                                                String str31 = this.inboundMessageBorderColor;
                                                                                                                                                boolean zA1S32 = AnonymousClass001.A1S(str31);
                                                                                                                                                String str32 = h5m.inboundMessageBorderColor;
                                                                                                                                                if (GTE.A0D(str31, str32, zA1S32, AnonymousClass001.A1S(str32))) {
                                                                                                                                                    Integer num13 = this.inboundMessageBorderWidth;
                                                                                                                                                    boolean zA1S33 = AnonymousClass001.A1S(num13);
                                                                                                                                                    Integer num14 = h5m.inboundMessageBorderWidth;
                                                                                                                                                    if (GTE.A0A(num13, num14, zA1S33, AnonymousClass001.A1S(num14))) {
                                                                                                                                                        Integer num15 = this.inboundMessageLargeCornerRadius;
                                                                                                                                                        boolean zA1S34 = AnonymousClass001.A1S(num15);
                                                                                                                                                        Integer num16 = h5m.inboundMessageLargeCornerRadius;
                                                                                                                                                        if (GTE.A0A(num15, num16, zA1S34, AnonymousClass001.A1S(num16))) {
                                                                                                                                                            Integer num17 = this.inboundMessageSmallCornerRadius;
                                                                                                                                                            boolean zA1S35 = AnonymousClass001.A1S(num17);
                                                                                                                                                            Integer num18 = h5m.inboundMessageSmallCornerRadius;
                                                                                                                                                            if (GTE.A0A(num17, num18, zA1S35, AnonymousClass001.A1S(num18))) {
                                                                                                                                                                String str33 = this.deliveryReceiptColor;
                                                                                                                                                                boolean zA1S36 = AnonymousClass001.A1S(str33);
                                                                                                                                                                String str34 = h5m.deliveryReceiptColor;
                                                                                                                                                                if (GTE.A0D(str33, str34, zA1S36, AnonymousClass001.A1S(str34))) {
                                                                                                                                                                    String str35 = this.tertiaryTextColor;
                                                                                                                                                                    boolean zA1S37 = AnonymousClass001.A1S(str35);
                                                                                                                                                                    String str36 = h5m.tertiaryTextColor;
                                                                                                                                                                    if (GTE.A0D(str35, str36, zA1S37, AnonymousClass001.A1S(str36))) {
                                                                                                                                                                        String str37 = this.primaryButtonBackgroundColor;
                                                                                                                                                                        boolean zA1S38 = AnonymousClass001.A1S(str37);
                                                                                                                                                                        String str38 = h5m.primaryButtonBackgroundColor;
                                                                                                                                                                        if (GTE.A0D(str37, str38, zA1S38, AnonymousClass001.A1S(str38))) {
                                                                                                                                                                            String str39 = this.hotLikeColor;
                                                                                                                                                                            boolean zA1S39 = AnonymousClass001.A1S(str39);
                                                                                                                                                                            String str40 = h5m.hotLikeColor;
                                                                                                                                                                            if (GTE.A0D(str39, str40, zA1S39, AnonymousClass001.A1S(str40))) {
                                                                                                                                                                                String str41 = this.voiceRecordSoundwaveColor;
                                                                                                                                                                                boolean zA1S40 = AnonymousClass001.A1S(str41);
                                                                                                                                                                                String str42 = h5m.voiceRecordSoundwaveColor;
                                                                                                                                                                                if (GTE.A0D(str41, str42, zA1S40, AnonymousClass001.A1S(str42))) {
                                                                                                                                                                                    String str43 = this.reactionPillBackgroundColor;
                                                                                                                                                                                    boolean zA1S41 = AnonymousClass001.A1S(str43);
                                                                                                                                                                                    String str44 = h5m.reactionPillBackgroundColor;
                                                                                                                                                                                    if (GTE.A0D(str43, str44, zA1S41, AnonymousClass001.A1S(str44))) {
                                                                                                                                                                                        String str45 = this.variantHash;
                                                                                                                                                                                        boolean zA1S42 = AnonymousClass001.A1S(str45);
                                                                                                                                                                                        String str46 = h5m.variantHash;
                                                                                                                                                                                        if (GTE.A0D(str45, str46, zA1S42, AnonymousClass001.A1S(str46))) {
                                                                                                                                                                                            List list9 = this.hashProviders;
                                                                                                                                                                                            boolean zA1S43 = AnonymousClass001.A1S(list9);
                                                                                                                                                                                            List list10 = h5m.hashProviders;
                                                                                                                                                                                            if (GTE.A0E(list9, list10, zA1S43, AnonymousClass001.A1S(list10))) {
                                                                                                                                                                                                List list11 = this.threadThemePayloads;
                                                                                                                                                                                                boolean zA1S44 = AnonymousClass001.A1S(list11);
                                                                                                                                                                                                List list12 = h5m.threadThemePayloads;
                                                                                                                                                                                                if (GTE.A0E(list11, list12, zA1S44, AnonymousClass001.A1S(list12))) {
                                                                                                                                                                                                    String str47 = this.backgroundGradients;
                                                                                                                                                                                                    boolean zA1S45 = AnonymousClass001.A1S(str47);
                                                                                                                                                                                                    String str48 = h5m.backgroundGradients;
                                                                                                                                                                                                    if (!GTE.A0D(str47, str48, zA1S45, AnonymousClass001.A1S(str48))) {
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                            }
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        Object[] objArr = new Object[45];
        System.arraycopy(new Object[]{this.messageBorderWidth, this.messageLargeCornerRadius, this.messageSmallCornerRadius, this.inboundMessageTextColor, this.inboundMessageBorderColor, this.inboundMessageBorderWidth, this.inboundMessageLargeCornerRadius, this.inboundMessageSmallCornerRadius, this.deliveryReceiptColor, this.tertiaryTextColor, this.primaryButtonBackgroundColor, this.hotLikeColor, this.voiceRecordSoundwaveColor, this.reactionPillBackgroundColor, this.variantHash, this.hashProviders, this.threadThemePayloads, this.backgroundGradients}, C18O.A1X(new Object[]{this.threadKey, this.themeId, this.fallbackColor, this.gradientColors, this.accessibilityLabel, this.shouldFetchAllAssets, this.threadViewMode, this.backgroundAsset, this.reactionPack, this.iconAsset, this.backgroundGradientColors, this.titleBarBackgroundColor, this.composerBackgroundColor, this.titleBarTextColor, this.titleBarAttributionColor, this.composerInputBackgroundColor, this.composerInputPlaceholderColor, this.inboundMessageGradientColors, this.appColorMode, this.alternativeThemes, this.titleBarButtonTintColor, this.composerTintColor, this.composerUnselectedTintColor, this.composerInputBorderColor, this.composerInputBorderWidth, this.messageTextColor, this.messageBorderColor}, objArr) ? 1 : 0, objArr, 27, 18);
        return Arrays.deepHashCode(objArr);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
