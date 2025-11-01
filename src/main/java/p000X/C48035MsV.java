package p000X;

import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.MsV */
/* loaded from: classes9.dex */
public final class C48035MsV {
    public final ScheduledExecutorService A00;
    public final BlueServiceOperationFactory A01;
    public final FbSharedPreferences A02;

    public C48035MsV() {
        FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
        BlueServiceOperationFactory blueServiceOperationFactory = (BlueServiceOperationFactory) AbstractC272018e.A05(65947);
        ScheduledExecutorService scheduledExecutorServiceA10 = AbstractC44810L6p.A10(16429);
        this.A02 = fbSharedPreferencesA0W;
        this.A01 = blueServiceOperationFactory;
        this.A00 = scheduledExecutorServiceA10;
    }
}
