package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;

/* renamed from: X.GHv */
/* loaded from: classes7.dex */
public final class C34315GHv {
    public static final C28061Ce A01;
    public static final C28061Ce A02;
    public final Context A00 = FbInjector.A00();

    static {
        C28061Ce c28061CeA06 = C1DM.A6u.A06("notification_presence");
        A02 = c28061CeA06;
        A01 = c28061CeA06.A06("app_last_background_time_ms");
    }
}
