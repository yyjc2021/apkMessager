package p000X;

import android.content.res.Resources;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.util.Pair;
import com.facebook.messaging.blocking.AdManageBlockingParam;
import com.facebook.messaging.blocking.ManageBlockingParam;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Platform;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class GG9 {
    public static final SpannableString A00(Resources resources, ClickableSpan clickableSpan, int i) {
        SpannableString spannableString = new SpannableString(resources.getString(2132020269));
        spannableString.setSpan(clickableSpan, 0, spannableString.length(), 33);
        spannableString.setSpan(new ForegroundColorSpan(i), 0, spannableString.length(), 18);
        return spannableString;
    }

    public static final Pair A01(Resources resources, C0DK c0dk, Message message, G1C g1c, int i) {
        String str;
        boolean z;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        ManageBlockingParam manageBlockingParam;
        GenericAdminMessageInfo.AdProperties adProperties;
        c0dk.A03(AbstractC93734aB.A13(message));
        c0dk.A03(" \u00b7 ");
        GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
        if (genericAdminMessageInfo == null || (adProperties = genericAdminMessageInfo.A04) == null) {
            str = null;
            z = false;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
        } else {
            str = adProperties.preferenceLink;
            str2 = adProperties.adHideUri;
            str3 = adProperties.adReportUri;
            str4 = adProperties.adHelpUri;
            str5 = adProperties.adClientToken;
            str6 = adProperties.adId;
            z = adProperties.isOffsiteAd;
        }
        if (Platform.stringIsNullOrEmpty(str) || Platform.stringIsNullOrEmpty(str2) || Platform.stringIsNullOrEmpty(str3) || Platform.stringIsNullOrEmpty(str4) || Platform.stringIsNullOrEmpty(str5) || Platform.stringIsNullOrEmpty(str6)) {
            manageBlockingParam = ManageBlockingParam.A00;
        } else {
            Parcelable.Creator creator = AdManageBlockingParam.CREATOR;
            if (str == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (str2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (str3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (str4 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (str5 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (str6 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            ThreadKey threadKey = message.A0V;
            AdManageBlockingParam adManageBlockingParam = new AdManageBlockingParam();
            adManageBlockingParam.A05 = str;
            adManageBlockingParam.A03 = str2;
            adManageBlockingParam.A06 = str3;
            adManageBlockingParam.A02 = str4;
            adManageBlockingParam.A01 = str5;
            adManageBlockingParam.A04 = str6;
            adManageBlockingParam.A07 = z;
            adManageBlockingParam.A00 = threadKey;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            manageBlockingParam = adManageBlockingParam;
        }
        c0dk.A03(A00(resources, new EOH(g1c, manageBlockingParam, 2), i));
        return new Pair(c0dk.A00(), AnonymousClass001.A0K());
    }
}
