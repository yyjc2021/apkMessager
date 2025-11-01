package p000X;

import android.content.Intent;
import com.facebook.xapp.messaging.composer.activity.event.ActivityResultEvent;
import redex.C$StoreFenceHelper;

/* renamed from: X.7VF, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7VF {
    public static final ActivityResultEvent A00(Intent intent, int i, int i2) {
        ActivityResultEvent activityResultEvent = new ActivityResultEvent();
        activityResultEvent.A00 = i;
        activityResultEvent.A01 = i2;
        activityResultEvent.A02 = intent;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return activityResultEvent;
    }
}
