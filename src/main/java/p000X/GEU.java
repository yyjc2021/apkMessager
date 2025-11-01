package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;
import com.facebook.xapp.messaging.browser.model.MessengerWebViewParams;

/* loaded from: classes7.dex */
public final class GEU {
    /* JADX WARN: Removed duplicated region for block: B:121:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x00fe A[PHI: r13
      0x00fe: PHI (r13v2 java.lang.String) = 
      (r13v0 java.lang.String)
      (r13v3 java.lang.String)
      (r13v3 java.lang.String)
      (r13v3 java.lang.String)
      (r13v4 java.lang.String)
     binds: [B:158:0x00cf, B:152:0x00bb, B:154:0x00c1, B:156:0x00c7, B:150:0x00b7] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final MessengerInAppBrowserLaunchParam A00(FbUserSession fbUserSession, CallToActionContextParams callToActionContextParams) {
        String strValueOf;
        EnumC93794aH enumC93794aH;
        ThreadSummary threadSummary;
        User userA0f;
        String str;
        String strA10;
        String strA06;
        ZonePolicy zonePolicy;
        ContentAppAttribution contentAppAttribution;
        String strA102 = null;
        String str2 = null;
        ThreadKey threadKey = callToActionContextParams.A06;
        String strA0g = threadKey != null ? C18O.A0g(threadKey) : null;
        MessengerWebViewParams messengerWebViewParams = callToActionContextParams.A0A;
        MessengerWebViewParams messengerWebViewParams2 = messengerWebViewParams != null ? messengerWebViewParams : null;
        if (ThreadKey.A0q(threadKey)) {
            strValueOf = String.valueOf(threadKey != null ? Long.valueOf(threadKey.A02) : null);
        } else {
            strValueOf = null;
        }
        Message message = callToActionContextParams.A05;
        if (message == null || (contentAppAttribution = message.A0A) == null || FNC.PAGE != contentAppAttribution.A02) {
            EnumC32459FLb enumC32459FLb = callToActionContextParams.A03;
            if (enumC32459FLb == null) {
                enumC93794aH = EnumC93794aH.A1V;
                threadSummary = callToActionContextParams.A07;
                ThreadKey threadKey2 = message == null ? message.A0V : null;
                if (enumC93794aH == EnumC93794aH.A1V && threadKey2 != null) {
                    if (!C2TH.A04(threadSummary)) {
                        enumC93794aH = EnumC93794aH.A14;
                    } else if (threadKey2.A15()) {
                        enumC93794aH = EnumC93794aH.A0i;
                    } else if (threadKey2.A1T() || threadKey2.A17()) {
                        enumC93794aH = EnumC93794aH.A13;
                    }
                }
                userA0f = ECI.A0f((C48332Ba) C1C7.A02(null, fbUserSession, 65744), String.valueOf(strValueOf));
                str = callToActionContextParams.A0F;
                if (str != null || str.length() == 0) {
                    if (userA0f != null) {
                        if (strValueOf != null) {
                            str2 = strValueOf;
                        }
                        if (!userA0f.A2B && (strA06 = userA0f.A06()) != null && strA06.length() != 0) {
                            strA10 = userA0f.A06();
                        }
                    }
                } else {
                    str2 = str;
                    if (userA0f != null) {
                        strA10 = !userA0f.A2B ? ECI.A10(callToActionContextParams.A0E, null) : ECI.A10(callToActionContextParams.A0E, null);
                    }
                }
            } else {
                int iOrdinal = enumC32459FLb.ordinal();
                if (iOrdinal == 0) {
                    enumC93794aH = EnumC93794aH.A1T;
                } else if (iOrdinal == 8) {
                    enumC93794aH = EnumC93794aH.A0f;
                } else if (iOrdinal == 20) {
                    enumC93794aH = EnumC93794aH.A10;
                } else if (iOrdinal == 29) {
                    enumC93794aH = EnumC93794aH.A06;
                } else if (iOrdinal == 3) {
                    enumC93794aH = EnumC93794aH.A0I;
                }
                threadSummary = callToActionContextParams.A07;
                if (message == null) {
                }
                if (enumC93794aH == EnumC93794aH.A1V) {
                    if (!C2TH.A04(threadSummary)) {
                    }
                }
                userA0f = ECI.A0f((C48332Ba) C1C7.A02(null, fbUserSession, 65744), String.valueOf(strValueOf));
                str = callToActionContextParams.A0F;
                if (str != null) {
                    if (userA0f != null) {
                    }
                }
            }
        } else {
            str2 = contentAppAttribution.A04;
            strA10 = contentAppAttribution.A09;
            strA102 = ECI.A10(message.A1f, null);
            enumC93794aH = callToActionContextParams.A0G ? EnumC93794aH.A1T : EnumC93794aH.A0c;
        }
        if (enumC93794aH == EnumC93794aH.A0i) {
            zonePolicy = ZonePolicy.A0B;
        } else if (GTB.A0A(null, enumC93794aH)) {
            zonePolicy = ZonePolicy.A03;
        } else if (enumC93794aH != EnumC93794aH.A1V) {
            zonePolicy = ZonePolicy.A0D;
        }
        return new MessengerInAppBrowserLaunchParam(zonePolicy, enumC93794aH, messengerWebViewParams2, strA102, null, null, str2, strA10, strA0g, false, false);
    }
}
