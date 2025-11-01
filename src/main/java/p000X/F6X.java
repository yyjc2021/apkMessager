package p000X;

import android.net.Uri;
import android.os.Bundle;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeReactionAssetInfo;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class F6X extends F6Z {
    public static final String[] A06 = {"UNSET_OR_UNRECOGNIZED_ENUM_VALUE", "NORMAL", "DARK", "NONE"};
    public static final String[] A07 = {"UNSET_OR_UNRECOGNIZED_ENUM_VALUE", "DEFAULT", "DARK_MODE", "LIGHT_MODE", "DARK_OVERRIDE", "LIGHT_OVERRIDE"};
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;

    public static ThreadThemeInfo A00(H5M h5m, long j) {
        int iIntValue;
        Uri uriA04;
        int iIntValue2;
        C56772gW c56772gW = new C56772gW();
        c56772gW.A0S = j;
        Long l = h5m.themeId;
        if (l != null) {
            c56772gW.A0T = l.longValue();
        }
        Integer num = h5m.appColorMode;
        if (num != null && (iIntValue2 = num.intValue()) >= 0) {
            String[] strArr = A06;
            if (iIntValue2 < 4) {
                c56772gW.A05(strArr[iIntValue2]);
            }
        }
        String str = h5m.fallbackColor;
        if (str != null) {
            c56772gW.A08 = C0DG.A02(str);
        }
        List list = h5m.gradientColors;
        if (list != null) {
            c56772gW.A02(AbstractC33064FjL.A00(list));
        }
        String str2 = h5m.accessibilityLabel;
        if (str2 != null) {
            c56772gW.A0f = str2;
        }
        C35770H1m c35770H1m = h5m.backgroundAsset;
        if (c35770H1m != null && !c35770H1m.uriMap.isEmpty()) {
            Map map = h5m.backgroundAsset.uriMap;
            C18N.A1T(!map.isEmpty());
            Uri uriA042 = null;
            try {
                uriA042 = C0C4.A04((String) C18P.A0g(AnonymousClass001.A12(map)));
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            c56772gW.A0W = uriA042;
        }
        C35771H1n c35771H1n = h5m.iconAsset;
        if (c35771H1n != null && !c35771H1n.uriMap.isEmpty()) {
            String strA0c = AnonymousClass001.A0c(C2d6.A03.persistentIndex, h5m.iconAsset.uriMap);
            String strA0c2 = AnonymousClass001.A0c(C2d6.A05.persistentIndex, h5m.iconAsset.uriMap);
            if (strA0c2 == null || strA0c == null) {
                Map map2 = h5m.iconAsset.uriMap;
                C18N.A1T(!map2.isEmpty());
                if (((String) C18P.A0g(AnonymousClass001.A12(map2))) != null) {
                    Map map3 = h5m.iconAsset.uriMap;
                    C18N.A1T(!map3.isEmpty());
                    String str3 = (String) C18P.A0g(AnonymousClass001.A12(map3));
                    uriA04 = null;
                    try {
                        uriA04 = C0C4.A04(str3);
                    } catch (SecurityException | UnsupportedOperationException unused2) {
                    }
                    c56772gW.A0Z = uriA04;
                }
            } else {
                Uri uriA043 = null;
                try {
                    uriA043 = C0C4.A04(strA0c2);
                } catch (SecurityException | UnsupportedOperationException unused3) {
                }
                c56772gW.A0Z = uriA043;
                uriA04 = null;
                try {
                    uriA04 = C0C4.A04(strA0c);
                } catch (SecurityException | UnsupportedOperationException unused4) {
                }
            }
            c56772gW.A0X = uriA04;
        }
        H2E h2e = h5m.reactionPack;
        if (h2e != null && !h2e.reactionAssets.isEmpty()) {
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            for (C35836H4a c35836H4a : h5m.reactionPack.reactionAssets) {
                Uri uriA044 = null;
                Uri uriA045 = null;
                Uri uriA046 = null;
                String strValueOf = String.valueOf(c35836H4a.fbid);
                ECF.A1W(strValueOf);
                String str4 = c35836H4a.reactionEmoji;
                C2N6.A07(str4, "reactionEmoji");
                if (!AbstractC29281Ij.A0A(c35836H4a.keyframeAssetUri)) {
                    try {
                        uriA044 = C0C4.A04(c35836H4a.keyframeAssetUri);
                    } catch (SecurityException | UnsupportedOperationException unused5) {
                    }
                }
                if (!c35836H4a.staticAssetUriMap.isEmpty()) {
                    String strA0c3 = AnonymousClass001.A0c(C2d6.A03.persistentIndex, c35836H4a.staticAssetUriMap);
                    String strA0c4 = AnonymousClass001.A0c(C2d6.A05.persistentIndex, c35836H4a.staticAssetUriMap);
                    if (strA0c3 == null || strA0c4 == null) {
                        Map map4 = c35836H4a.staticAssetUriMap;
                        C18N.A1T(!map4.isEmpty());
                        String str5 = (String) C18P.A0g(AnonymousClass001.A12(map4));
                        if (str5 != null) {
                            try {
                                uriA045 = C0C4.A04(str5);
                            } catch (SecurityException | UnsupportedOperationException unused6) {
                            }
                            uriA046 = uriA045;
                        }
                    } else {
                        try {
                            uriA046 = C0C4.A04(strA0c4);
                        } catch (SecurityException | UnsupportedOperationException unused7) {
                        }
                        uriA045 = null;
                        try {
                            uriA045 = C0C4.A04(strA0c3);
                        } catch (SecurityException | UnsupportedOperationException unused8) {
                        }
                    }
                }
                builderA0x.add((Object) new ThreadThemeReactionAssetInfo(uriA044, uriA045, uriA046, strValueOf, str4));
            }
            ImmutableList immutableListBuild = builderA0x.build();
            c56772gW.A0e = immutableListBuild;
            C2N6.A07(immutableListBuild, "reactionAssets");
        }
        Integer num2 = h5m.threadViewMode;
        if (num2 != null && (iIntValue = num2.intValue()) >= 0) {
            String[] strArr2 = A07;
            if (iIntValue < 6) {
                c56772gW.A06(strArr2[iIntValue]);
            }
        }
        String str6 = h5m.titleBarTextColor;
        if (str6 != null) {
            c56772gW.A0Q = C0DG.A02(str6);
        }
        String str7 = h5m.titleBarAttributionColor;
        if (str7 != null) {
            c56772gW.A0N = C0DG.A02(str7);
        }
        String str8 = h5m.titleBarBackgroundColor;
        if (str8 != null) {
            c56772gW.A0O = C0DG.A02(str8);
        }
        String str9 = h5m.composerBackgroundColor;
        if (str9 != null) {
            c56772gW.A00 = C0DG.A02(str9);
        }
        String str10 = h5m.composerInputBackgroundColor;
        if (str10 != null) {
            c56772gW.A01 = C0DG.A02(str10);
        }
        String str11 = h5m.composerInputPlaceholderColor;
        if (str11 != null) {
            c56772gW.A04 = C0DG.A02(str11);
        }
        List list2 = h5m.backgroundGradientColors;
        if (list2 != null) {
            c56772gW.A01(AbstractC33064FjL.A00(list2));
        }
        List list3 = h5m.inboundMessageGradientColors;
        if (list3 != null) {
            c56772gW.A04(AbstractC33064FjL.A00(list3));
        }
        String str12 = h5m.titleBarButtonTintColor;
        if (str12 != null) {
            c56772gW.A0P = C0DG.A02(str12);
        }
        String str13 = h5m.composerTintColor;
        if (str13 != null) {
            c56772gW.A05 = C0DG.A02(str13);
        }
        String str14 = h5m.composerUnselectedTintColor;
        if (str14 != null) {
            c56772gW.A06 = C0DG.A02(str14);
        }
        String str15 = h5m.composerInputBorderColor;
        if (str15 != null) {
            c56772gW.A02 = C0DG.A02(str15);
        }
        Integer num3 = h5m.composerInputBorderWidth;
        if (num3 != null) {
            c56772gW.A03 = num3.intValue();
        }
        String str16 = h5m.messageTextColor;
        if (str16 != null) {
            c56772gW.A0J = C0DG.A02(str16);
        }
        String str17 = h5m.messageBorderColor;
        if (str17 != null) {
            c56772gW.A0F = C0DG.A02(str17);
        }
        Integer num4 = h5m.messageBorderWidth;
        if (num4 != null) {
            c56772gW.A0G = num4.intValue();
        }
        Integer num5 = h5m.messageSmallCornerRadius;
        if (num5 != null) {
            c56772gW.A0I = num5.intValue();
        }
        Integer num6 = h5m.messageLargeCornerRadius;
        if (num6 != null) {
            c56772gW.A0H = num6.intValue();
        }
        String str18 = h5m.inboundMessageTextColor;
        if (str18 != null) {
            c56772gW.A0E = C0DG.A02(str18);
        }
        String str19 = h5m.inboundMessageBorderColor;
        if (str19 != null) {
            c56772gW.A0A = C0DG.A02(str19);
        }
        Integer num7 = h5m.inboundMessageBorderWidth;
        if (num7 != null) {
            c56772gW.A0B = num7.intValue();
        }
        Integer num8 = h5m.inboundMessageSmallCornerRadius;
        if (num8 != null) {
            c56772gW.A0D = num8.intValue();
        }
        Integer num9 = h5m.inboundMessageLargeCornerRadius;
        if (num9 != null) {
            c56772gW.A0C = num9.intValue();
        }
        String str20 = h5m.deliveryReceiptColor;
        if (str20 != null) {
            c56772gW.A07 = C0DG.A02(str20);
        }
        String str21 = h5m.tertiaryTextColor;
        if (str21 != null) {
            c56772gW.A0M = C0DG.A02(str21);
        }
        String str22 = h5m.hotLikeColor;
        if (str22 != null) {
            c56772gW.A09 = C0DG.A02(str22);
        }
        String str23 = h5m.voiceRecordSoundwaveColor;
        if (str23 != null) {
            c56772gW.A0R = C0DG.A02(str23);
        }
        String str24 = h5m.primaryButtonBackgroundColor;
        if (str24 != null) {
            c56772gW.A0K = C0DG.A02(str24);
        }
        String str25 = h5m.reactionPillBackgroundColor;
        if (str25 != null) {
            c56772gW.A0L = C0DG.A02(str25);
        }
        String str26 = h5m.variantHash;
        if (str26 != null) {
            c56772gW.A0l = str26;
        }
        List list4 = h5m.hashProviders;
        if (list4 != null) {
            ImmutableList.Builder builder = ImmutableList.builder();
            for (Object obj : list4) {
                if (obj != null) {
                    builder.add(obj);
                }
            }
            c56772gW.A03(builder.build());
        }
        String str27 = h5m.backgroundGradients;
        if (str27 != null) {
            c56772gW.A0i = str27;
        }
        return new ThreadThemeInfo(c56772gW);
    }

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ThreadSummary threadSummaryA0o = ECF.A0o(bundle, "thread_theme_thread_summary");
        if (threadSummaryA0o != null) {
            ECK.A1T(this.A00, threadSummaryA0o);
            AbstractC35722Gzq.A0V(this.A03, threadSummaryA0o);
        }
    }
}
