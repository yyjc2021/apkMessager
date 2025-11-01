package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.init.MobileConfigEnableReceiver;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* renamed from: X.1FH */
/* loaded from: classes2.dex */
public final class C1FH {
    public boolean A00() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        if (contextA00 == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        ViewerContext viewerContext = (ViewerContext) AbstractC272018e.A08(contextA00, null, 66264);
        return viewerContext != null && A01(viewerContext.mUserId);
    }

    public boolean A01(String str) {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        ComponentName componentName = new ComponentName(contextA00, (Class<?>) MobileConfigEnableReceiver.class);
        PackageManager packageManager = contextA00.getPackageManager();
        if (packageManager != null) {
            return (2 == packageManager.getComponentEnabledSetting(componentName) || str == null || str.length() == 0 || str.equals(ConstantsKt.CAMERA_ID_FRONT)) ? false : true;
        }
        throw AnonymousClass001.A0O();
    }
}
