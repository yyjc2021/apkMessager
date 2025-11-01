package p000X;

import android.app.ActivityManager;
import com.facebook.common.dextricks.Constants;
import java.util.concurrent.TimeUnit;

/* renamed from: X.2DF, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2DF implements InterfaceC90384Js {
    public static final long A01 = TimeUnit.MINUTES.toMillis(5);
    public final ActivityManager A00;

    public C2DF(ActivityManager activityManager) {
        this.A00 = activityManager;
    }

    public static int A00(C2DF c2df) {
        int iMin = Math.min(c2df.A00.getMemoryClass() * Constants.LOAD_RESULT_NEED_REOPTIMIZATION, Integer.MAX_VALUE);
        if (iMin < 33554432) {
            return 4194304;
        }
        if (iMin < 67108864) {
            return 6291456;
        }
        return iMin / 4;
    }

    @Override // p000X.InterfaceC90384Js
    public /* bridge */ /* synthetic */ Object get() {
        return new C2DR(A01, A00(this), 256, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
    }
}
