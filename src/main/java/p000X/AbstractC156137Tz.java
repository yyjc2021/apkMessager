package p000X;

import com.facebook.messaging.business.bizrtc.model.PageMessageNotification;
import com.facebook.push.constants.PushProperty;
import redex.C$StoreFenceHelper;

/* renamed from: X.7Tz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC156137Tz {
    public static PageMessageNotification A00(EnumC83273tb enumC83273tb, PushProperty pushProperty, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        PageMessageNotification pageMessageNotification = new PageMessageNotification(enumC83273tb, pushProperty);
        pageMessageNotification.A03 = str2;
        pageMessageNotification.A0D = str12;
        pageMessageNotification.A0A = str9;
        pageMessageNotification.A0C = str11;
        pageMessageNotification.A0B = str10;
        pageMessageNotification.A05 = str4;
        pageMessageNotification.A06 = str5;
        pageMessageNotification.A07 = str6;
        pageMessageNotification.A08 = str7;
        pageMessageNotification.A09 = str8;
        pageMessageNotification.A02 = str;
        pageMessageNotification.A04 = str3;
        pageMessageNotification.A00 = num;
        pageMessageNotification.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pageMessageNotification;
    }
}
