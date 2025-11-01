package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharing.ShareLauncherActivity;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes7.dex */
public final class Fe9 {
    public C1Ae A00;
    public C273418w A01;
    public C061704y A02;

    /* JADX WARN: Removed duplicated region for block: B:182:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x01b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Intent A00(Intent intent) {
        Parcelable parcelableA05;
        String strA00;
        String str;
        String queryParameter;
        List listA0t;
        Intent intentA0E = C18N.A0E((Context) C273418w.A0D(this.A01), ShareLauncherActivity.class);
        Uri data = intent.getData();
        String strA002 = AbstractC76793hO.A00(10);
        if (intent.getStringExtra(strA002) != null && !intentA0E.hasExtra(strA002)) {
            AbstractC76803hP.A0N(intent, intentA0E, strA002);
        }
        String strA003 = AbstractC76793hO.A00(33);
        if (intent.getStringExtra(strA003) != null && !intentA0E.hasExtra(strA003)) {
            AbstractC76803hP.A0N(intent, intentA0E, strA003);
        }
        String strA004 = AbstractC76793hO.A00(11);
        if (intent.getStringExtra(strA004) != null && !intentA0E.hasExtra(strA004)) {
            AbstractC76803hP.A0N(intent, intentA0E, strA004);
        }
        if (intent.getStringExtra("attribution_id_v2") != null && !intentA0E.hasExtra("attribution_id_v2")) {
            AbstractC76803hP.A0N(intent, intentA0E, "attribution_id_v2");
        }
        if (data == null) {
            AbstractC76803hP.A0O(intent, intentA0E, "android.intent.extra.TEXT");
            if (intent.hasExtra("trigger2") && this.A02.A04((Context) C273418w.A0D(this.A01), intent, null)) {
                parcelableA05 = intent.getParcelableExtra("trigger2");
            } else {
                if (intent.hasExtra("trigger")) {
                    parcelableA05 = NavigationTrigger.A05(intent.getStringExtra("trigger"));
                }
                strA00 = AbstractC76793hO.A00(658);
                if (intent.hasExtra(strA00)) {
                    intentA0E.putExtra(strA00, intent.getBooleanExtra(strA00, false));
                    return intentA0E;
                }
            }
            intentA0E.putExtra("trigger2", parcelableA05);
            strA00 = AbstractC76793hO.A00(658);
            if (intent.hasExtra(strA00)) {
            }
        } else {
            String queryParameter2 = data.getQueryParameter("link");
            if (queryParameter2 == null || queryParameter2.length() == 0) {
                String queryParameter3 = data.getQueryParameter("fbid");
                if (queryParameter3 != null && queryParameter3.length() != 0) {
                    intentA0E.putExtra("share_fbid", data.getQueryParameter("fbid"));
                    intentA0E.putExtra("ShareType", AbstractC76793hO.A00(54));
                    String queryParameter4 = data.getQueryParameter("share_title");
                    if (queryParameter4 != null && queryParameter4.length() != 0) {
                        intentA0E.putExtra("share_title", queryParameter4);
                    }
                    String queryParameter5 = data.getQueryParameter("share_caption");
                    if (queryParameter5 != null && queryParameter5.length() != 0) {
                        intentA0E.putExtra("share_caption", queryParameter5);
                    }
                    str = "share_media_url";
                    queryParameter = data.getQueryParameter("share_media_url");
                    if (queryParameter == null || queryParameter.length() == 0) {
                        return intentA0E;
                    }
                    intentA0E.putExtra(str, queryParameter);
                    return intentA0E;
                }
            } else {
                intentA0E.putExtra("share_link_url", data.getQueryParameter("link"));
                intentA0E.putExtra("ShareType", "ShareType.urlShare");
                String strA005 = AbstractC76793hO.A00(17);
                String queryParameter6 = data.getQueryParameter(strA005);
                if (queryParameter6 != null && queryParameter6.length() != 0) {
                    intentA0E.putExtra(strA005, queryParameter6);
                }
                intentA0E.putExtra("trigger", "facebook_msite".equals(data.getQueryParameter("entry_point")) ? "facebook_msite" : "send_plugin");
                String queryParameter7 = data.getQueryParameter("preselected_recipients");
                if (queryParameter7 != null && queryParameter7.length() != 0) {
                    List listA0x = AbstractC93744aC.A0x(queryParameter7, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
                    if (!listA0x.isEmpty()) {
                        ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA0x);
                        while (listIteratorA0z.hasPrevious()) {
                            if (C18P.A09(listIteratorA0z) != 0) {
                                listA0t = C18P.A0t(listA0x, listIteratorA0z);
                                break;
                            }
                        }
                    }
                    listA0t = C17700kr.A00;
                    String[] strArrA1b = C18N.A1b(listA0t, 0);
                    if (strArrA1b.length != 0) {
                        intentA0E.putExtra("preselected_recipients", strArrA1b);
                    }
                }
                if (data.getBooleanQueryParameter("restricted_access", false)) {
                    str = "private_story_banner_text";
                    if (data.getBooleanQueryParameter("is_group", false)) {
                        C24750yX.A0F(intentA0E.putExtra("private_story_banner_text", ((Context) C273418w.A0D(this.A01)).getString(2132031004)));
                    } else {
                        String queryParameter8 = data.getQueryParameter("author_name");
                        if (queryParameter8 != null && queryParameter8.length() != 0) {
                            queryParameter = C18O.A0f((Context) C273418w.A0D(this.A01), queryParameter8, 2132031005);
                            intentA0E.putExtra(str, queryParameter);
                            return intentA0E;
                        }
                    }
                }
            }
        }
        return intentA0E;
    }
}
