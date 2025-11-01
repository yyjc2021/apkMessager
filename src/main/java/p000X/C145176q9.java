package p000X;

import android.content.Context;
import android.os.Build;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6q9 */
/* loaded from: classes4.dex */
public final class C145176q9 {
    @NeverInline
    public final boolean A00(Context context) {
        return (Build.VERSION.SDK_INT < 30 || AbstractC31971Xk.A00(context) || AbstractC40721qH.A00(context)) ? false : true;
    }

    public final boolean A01(Context context, HeterogeneousMap heterogeneousMap) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(heterogeneousMap, 1);
        AnonymousClass289 anonymousClass289 = ThreadViewAiBotParamsMetadata.A10;
        ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(anonymousClass289);
        if (threadViewAiBotParamsMetadata != null) {
            boolean z = threadViewAiBotParamsMetadata.A0I;
            ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata2 = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(anonymousClass289);
            boolean z2 = threadViewAiBotParamsMetadata2 != null ? threadViewAiBotParamsMetadata2.A0P : false;
            if (A00(context) && !z2 && z) {
                return true;
            }
        }
        return false;
    }
}
