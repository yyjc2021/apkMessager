package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingFbGroupType;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadAssociatedFbGroup;
import com.facebook.messaging.model.threads.GroupThreadAssociatedObject;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes7.dex */
public final class GSl {
    public static final GSl A00 = new GSl();

    public static final String A00(Pj8 pj8, String str) {
        Uri.Builder builderBuildUpon;
        String string = null;
        Uri uriA04 = null;
        if (str != null) {
            try {
                uriA04 = C0C4.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            if (uriA04 != null && (builderBuildUpon = uriA04.buildUpon()) != null) {
                builderBuildUpon.appendQueryParameter("send_source", pj8.mValue);
                Uri uriBuild = builderBuildUpon.build();
                if (uriBuild == null || (string = uriBuild.toString()) == null) {
                }
            }
            return str;
        }
        return string;
    }

    public static final void A01(Context context, Uri uri, FbUserSession fbUserSession, FLX flx, ThreadKey threadKey, Long l, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, boolean z2) {
        C24750yX.A0I(fbUserSession, context);
        C34345GJc.A00.A00(context, uri, fbUserSession, flx, threadKey, l, str, str2, str3, str4, str5, str6, str7, z, z2);
    }

    public static final void A02(Context context, View view, FbUserSession fbUserSession, FLX flx, ThreadKey threadKey, String str, String str2) {
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0W(context, view, threadKey);
        ((EBI) AbstractC272018e.A05(81953)).DAS(context, fbUserSession, AbstractC44921yC.A00(view), flx, threadKey, str, str2);
    }

    public static final void A03(Context context, View view, MigColorScheme migColorScheme, String str) {
        C24750yX.A0G(migColorScheme, 2);
        AbstractC18000lS.A02(context, str, null);
        AbstractC22359AkK.A17(context, view, migColorScheme, AbstractC22359AkK.A0g(context), 2132023313);
    }

    public static final void A04(Context context, String str) {
        C18P.A1I(context, str);
        Intent intentA06 = AbstractC22362AkN.A06();
        intentA06.putExtra("android.intent.extra.TEXT", str);
        C09a.A00().A09().A0B(context, Intent.createChooser(intentA06, context.getResources().getString(2132033027)));
    }

    public final String A05(FbUserSession fbUserSession, CommunityMessagingFbGroupType communityMessagingFbGroupType, ThreadSummary threadSummary) {
        ThreadKey threadKey;
        Long lValueOf;
        GroupThreadAssociatedObject groupThreadAssociatedObject;
        C24750yX.A0G(fbUserSession, 0);
        if (threadSummary != null && (threadKey = threadSummary.A0g) != null) {
            if (((C52712Wn) C1C7.A02(null, fbUserSession, 67855)).A00(21, threadKey.A0w())) {
                if (communityMessagingFbGroupType == CommunityMessagingFbGroupType.A04) {
                    GroupThreadData groupThreadDataAqk = threadSummary.Aqk();
                    if (groupThreadDataAqk == null || (groupThreadAssociatedObject = groupThreadDataAqk.A04) == null) {
                        lValueOf = null;
                    } else {
                        GroupThreadAssociatedFbGroup groupThreadAssociatedFbGroup = groupThreadAssociatedObject.A00;
                        lValueOf = groupThreadAssociatedFbGroup != null ? Long.valueOf(groupThreadAssociatedFbGroup.A03) : null;
                    }
                    ThreadKey threadKey2 = threadSummary.A0i;
                    Long lA12 = threadKey2 != null ? AbstractC165607oQ.A12(threadKey2) : null;
                    if (lValueOf == null || lA12 == null || lValueOf.longValue() == 0) {
                        return null;
                    }
                    return StringFormatUtil.formatStrLocaleSafe("https://www.facebook.com/groups/%d/chats/%d/", lValueOf, lA12);
                }
                Uri uri = threadSummary.Aqk().A06.A00;
                if (uri != null) {
                    return uri.toString();
                }
            }
        }
        return null;
    }
}
