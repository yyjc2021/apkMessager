package p000X;

import com.facebook.tigon.TigonError;
import com.facebook.tigon.iface.FacebookLoggingRequestInfo;
import com.facebook.tigon.iface.RedirectRequestInfo;
import com.facebook.tigon.iface.TigonErrorCode;
import com.facebook.tigon.iface.TigonRequest;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.3yh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C85573yh {
    public static final void A00(C85543ye c85543ye, TigonError tigonError) {
        C85563yg c85563yg = AbstractC90904Mc.A00;
        TigonErrorCode tigonErrorCode = tigonError.category;
        C24750yX.A0G(tigonErrorCode, 1);
        C85563yg.A00(c85543ye, tigonErrorCode.value);
        c85563yg.A02(c85543ye, tigonError.errorDomain);
        C85563yg.A00(c85543ye, tigonError.domainErrorCode);
        c85563yg.A02(c85543ye, tigonError.analyticsDetail);
    }

    public final void A01(C85543ye c85543ye, TigonRequest tigonRequest) {
        C24750yX.A0G(tigonRequest, 1);
        C85563yg c85563yg = AbstractC90904Mc.A00;
        c85563yg.A02(c85543ye, tigonRequest.method());
        c85563yg.A02(c85543ye, tigonRequest.url());
        c85563yg.A03(c85543ye, tigonRequest.headers());
        C61262qA c61262qAHttpPriority = tigonRequest.httpPriority();
        c85543ye.A00(c61262qAHttpPriority.A00);
        c85543ye.A00(c61262qAHttpPriority.A01 ? (byte) 1 : (byte) 0);
        c85543ye.A00(tigonRequest.retryable() ? (byte) 1 : (byte) 0);
        c85543ye.A00(tigonRequest.replaySafe() ? (byte) 1 : (byte) 0);
        C85563yg.A01(c85543ye, tigonRequest.connectionTimeoutMS());
        C85563yg.A01(c85543ye, tigonRequest.idleTimeoutMS());
        C85563yg.A01(c85543ye, tigonRequest.requestTimeoutMS());
        EnumC61472qa enumC61472qaRequestCategory = tigonRequest.requestCategory();
        C24750yX.A0G(enumC61472qaRequestCategory, 1);
        C85563yg.A00(c85543ye, enumC61472qaRequestCategory.value);
        EnumC61312qG enumC61312qGPurpose = tigonRequest.purpose();
        C24750yX.A0G(enumC61312qGPurpose, 1);
        C85563yg.A00(c85543ye, enumC61312qGPurpose.value);
        c85563yg.A02(c85543ye, tigonRequest.loggingId());
        C85563yg.A00(c85543ye, tigonRequest.startupStatusOnAdded());
        C85563yg.A01(c85543ye, tigonRequest.addedToMiddlewareSinceEpochMS());
        FacebookLoggingRequestInfo facebookLoggingRequestInfo = (FacebookLoggingRequestInfo) tigonRequest.getLayerInformation(AbstractC61222q5.A01);
        if (facebookLoggingRequestInfo != null) {
            c85543ye.A00((byte) 1);
            c85563yg.A02(c85543ye, facebookLoggingRequestInfo.logName);
            c85563yg.A02(c85543ye, facebookLoggingRequestInfo.analyticsTag);
            c85563yg.A02(c85543ye, facebookLoggingRequestInfo.callerClass);
        } else {
            c85543ye.A00((byte) 0);
        }
        C61492qe c61492qe = (C61492qe) tigonRequest.getLayerInformation(AbstractC61222q5.A07);
        if (c61492qe != null) {
            c85543ye.A00((byte) 1);
            c85543ye.A00(c61492qe.A06 ? (byte) 1 : (byte) 0);
            c85543ye.A00(c61492qe.A03 ? (byte) 1 : (byte) 0);
            c85543ye.A00(c61492qe.A05 ? (byte) 1 : (byte) 0);
            c85543ye.A00(c61492qe.A04 ? (byte) 1 : (byte) 0);
            C85563yg.A00(c85543ye, c61492qe.A02);
            C85563yg.A00(c85543ye, c61492qe.A00);
            C85563yg.A00(c85543ye, c61492qe.A01);
        } else {
            c85543ye.A00((byte) 0);
        }
        C61622qr c61622qr = (C61622qr) tigonRequest.getLayerInformation(AbstractC61222q5.A02);
        if (c61622qr != null) {
            c85543ye.A00((byte) 1);
            C61372qO c61372qO = (C61372qO) c61622qr.A01;
            c85563yg.A02(c85543ye, c61372qO.A00);
            c85563yg.A03(c85543ye, c61372qO.A01);
            c85563yg.A03(c85543ye, (Map) c61622qr.A00);
        } else {
            c85543ye.A00((byte) 0);
        }
        RedirectRequestInfo redirectRequestInfo = (RedirectRequestInfo) tigonRequest.getLayerInformation(AbstractC61222q5.A04);
        if (redirectRequestInfo != null) {
            c85543ye.A00((byte) 1);
            c85543ye.A00(redirectRequestInfo.redirectEnabled ? (byte) 1 : (byte) 0);
            C85563yg.A00(c85543ye, redirectRequestInfo.maxRedirects);
        } else {
            c85543ye.A00((byte) 0);
        }
        C61272qB c61272qB = (C61272qB) tigonRequest.getLayerInformation(AbstractC61222q5.A08);
        if (c61272qB != null) {
            c85543ye.A00((byte) 1);
            HashMap mapA0w = AnonymousClass001.A0w();
            Iterator itA0u = C18O.A0u(c61272qB.A01);
            while (itA0u.hasNext()) {
                C4M1 c4m1 = (C4M1) itA0u.next();
                String str = c4m1.A04;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                char c = '.';
                sbA0k.append(c4m1.A00 ? 'E' : '.');
                if (c4m1.A01) {
                    c = 'T';
                }
                sbA0k.append(c);
                sbA0k.append(':');
                sbA0k.append(str);
                sbA0k.append(':');
                sbA0k.append(c4m1.A02);
                sbA0k.append(':');
                sbA0k.append(c4m1.A03);
                String string = sbA0k.toString();
                C24750yX.A0C(string);
                mapA0w.put(str, string);
            }
            c85563yg.A03(c85543ye, mapA0w);
            c85543ye.A00(c61272qB.A03 ? (byte) 1 : (byte) 0);
            c85543ye.A00(c61272qB.A02 ? (byte) 1 : (byte) 0);
            c85563yg.A02(c85543ye, c61272qB.A00);
        } else {
            c85543ye.A00((byte) 0);
        }
        C61502qf c61502qf = (C61502qf) tigonRequest.getLayerInformation(AbstractC61222q5.A05);
        if (c61502qf != null) {
            c85543ye.A00((byte) 1);
            c85563yg.A03(c85543ye, Collections.unmodifiableMap(c61502qf.A00));
        } else {
            c85543ye.A00((byte) 0);
        }
        C61532qi c61532qi = (C61532qi) tigonRequest.getLayerInformation(AbstractC61222q5.A06);
        if (c61532qi != null) {
            c85543ye.A00((byte) 1);
            Map mapUnmodifiableMap = Collections.unmodifiableMap(c61532qi.A00);
            C24750yX.A0C(mapUnmodifiableMap);
            c85563yg.A03(c85543ye, mapUnmodifiableMap);
        } else {
            c85543ye.A00((byte) 0);
        }
        C61422qU c61422qU = (C61422qU) tigonRequest.getLayerInformation(AbstractC61222q5.A09);
        if (c61422qU == null) {
            c85543ye.A00((byte) 0);
            return;
        }
        c85543ye.A00((byte) 1);
        c85543ye.A00(c61422qU.A07 ? (byte) 1 : (byte) 0);
        String str2 = c61422qU.A04;
        C24750yX.A0C(str2);
        c85563yg.A02(c85543ye, str2);
        String str3 = c61422qU.A05;
        C24750yX.A0C(str3);
        c85563yg.A02(c85543ye, str3);
        String str4 = c61422qU.A06;
        C24750yX.A0C(str4);
        c85563yg.A02(c85543ye, str4);
        String str5 = c61422qU.A03;
        C24750yX.A0C(str5);
        c85563yg.A02(c85543ye, str5);
        String str6 = c61422qU.A01;
        C24750yX.A0C(str6);
        c85563yg.A02(c85543ye, str6);
        String str7 = c61422qU.A02;
        C24750yX.A0C(str7);
        c85563yg.A02(c85543ye, str7);
        C85563yg.A00(c85543ye, c61422qU.A00);
    }
}
