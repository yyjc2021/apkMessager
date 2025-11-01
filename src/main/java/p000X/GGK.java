package p000X;

import com.facebook.messagingconnectivitylogger.mclapplayerdataprovider.MCLAppLayerDataProvider;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class GGK {
    @NeverInline
    public static final void A00(String str) {
        C24750yX.A0G(str, 0);
        MCLAppLayerDataProvider mCLAppLayerDataProvider = MCLAppLayerDataProvider.instance;
        synchronized (mCLAppLayerDataProvider) {
            if (C24750yX.areEqual(mCLAppLayerDataProvider._app_trigger, "")) {
                mCLAppLayerDataProvider._app_trigger = str;
            }
        }
    }
}
