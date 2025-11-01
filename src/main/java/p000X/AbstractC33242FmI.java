package p000X;

import android.text.TextUtils;
import com.facebook.messaging.onetrace.OneTraceInfo;

/* renamed from: X.FmI, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33242FmI {
    public static String A00(OneTraceInfo oneTraceInfo) {
        if (oneTraceInfo == null) {
            return null;
        }
        String str = oneTraceInfo.A01;
        return TextUtils.isEmpty(str) ? oneTraceInfo.A02 : AbstractC10760Rg.A0Z("#", str);
    }
}
