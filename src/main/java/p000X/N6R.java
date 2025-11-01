package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.Window;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes9.dex */
public abstract class N6R {
    public static String A00(ArrayList arrayList) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            MH3 mh3 = (MH3) it.next();
            if (sbA0k.length() > 0) {
                sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            }
            sbA0k.append(mh3.shortName);
        }
        return sbA0k.toString();
    }

    public static boolean A01(Context context, ArrayList arrayList) {
        MH3 mh3;
        if (context != null) {
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    break;
                }
                if (context instanceof Activity) {
                    Activity activity = (Activity) context;
                    if (activity != null) {
                        Window window = activity.getWindow();
                        if (window != null) {
                            activity.runOnUiThread(new O93(window));
                            return true;
                        }
                        mh3 = MH3.WINDOW_NULL;
                    }
                } else {
                    context = AbstractC36435HSq.A0R(context);
                }
            }
            mh3 = MH3.ACTIVITY_NULL;
        } else {
            mh3 = MH3.ACTIVITY_NULL;
        }
        arrayList.add(mh3);
        return false;
    }
}
