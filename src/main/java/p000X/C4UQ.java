package p000X;

import android.content.Intent;
import android.net.Uri;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.ArrayList;

/* renamed from: X.4UQ */
/* loaded from: classes3.dex */
public final class C4UQ {
    public Intent A00(ThreadKey threadKey, ThreadSummary threadSummary, String str, String str2, ArrayList arrayList, boolean z) {
        C24750yX.A0H(threadKey, 0, str);
        Intent intent = new Intent("android.intent.action.VIEW");
        Uri uriA04 = C0C4.A04(StringFormatUtil.formatStrLocaleSafe(z ? "fb-messenger-secure://rtc_group_call/video/%s" : "fb-messenger-secure://rtc_group_call/audio/%s", C18O.A0g(threadKey)));
        C24750yX.A0C(uriA04);
        intent.setData(uriA04);
        intent.putExtra("THREAD_KEY", threadKey);
        intent.putExtra("rtc_call_trigger", str);
        if (str2 != null && str2.length() != 0) {
            intent.putExtra("SERVER_INFO_DATA", str2);
        }
        if (threadSummary != null) {
            intent.putExtra("THREAD_SUMMARY", threadSummary);
        }
        if (arrayList != null) {
            intent.putStringArrayListExtra("ALL_PARTICIPANTS", arrayList);
        }
        intent.putExtra("USE_LONG_TIMEOUT_FOR_PENDING_INTENT", true);
        return intent;
    }
}
