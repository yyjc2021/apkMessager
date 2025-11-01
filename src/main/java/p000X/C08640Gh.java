package p000X;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.common.dextricks.Constants;
import java.util.LinkedHashMap;

/* renamed from: X.0Gh */
/* loaded from: classes.dex */
public final class C08640Gh implements AnonymousClass178 {
    @Override // p000X.AnonymousClass178
    public C08680Gl AF6(Intent intent, ClassLoader classLoader, boolean z) {
        String str;
        if (intent == null || (intent.getFlags() & Constants.LOAD_RESULT_NEED_REOPTIMIZATION) == 0) {
            if (intent != null) {
                if ("android.intent.action.MAIN".equals(intent.getAction()) && intent.getCategories() != null && intent.getCategories().contains("android.intent.category.LAUNCHER")) {
                    str = "appIconTap";
                } else if ("android.intent.action.SEND".equals(intent.getAction()) || "android.intent.action.SEND_MULTIPLE".equals(intent.getAction()) || "com.facebook.reels.SHARE_TO_REEL".equals(intent.getAction())) {
                    str = "contentShared";
                }
            }
            if (!z || intent == null || intent.getExtras() == null) {
                return null;
            }
            Bundle bundle = new Bundle(intent.getExtras());
            bundle.setClassLoader(classLoader);
            try {
                if (bundle.getBoolean("is_from_widget", false)) {
                    return new C08680Gl("widget", C08540Fu.A00);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String string = bundle.getString("notification_source");
                String string2 = bundle.getString("event_type");
                if (string2 != null) {
                    linkedHashMap.put("notifEventType", string2);
                }
                long j = bundle.getLong("target_tab_id", -1L);
                if (j != -1) {
                    AnonymousClass001.A1B("notifTargetTabId", j, linkedHashMap);
                }
                if (string == null) {
                    return null;
                }
                linkedHashMap.put("notifSource", string);
                return new C08680Gl("notification", linkedHashMap);
            } catch (Exception e) {
                C18960nH.A0H("ActivityStartReasonClassifier", "Bundle has duplicate key and will explode later", e);
                return null;
            }
        }
        str = "appSwitcher";
        return new C08680Gl(str, C08540Fu.A00);
    }
}
