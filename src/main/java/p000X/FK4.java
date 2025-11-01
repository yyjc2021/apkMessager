package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.wearable.callengine.RsysBridge;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.meta.wearable.comms.calling.hera.engine.camera.FeatureCameraInfraProxy;

/* loaded from: classes7.dex */
public final class FK4 extends FeatureCameraInfraProxy {
    public final /* synthetic */ RsysBridge A00;

    public FK4(RsysBridge rsysBridge) {
        this.A00 = rsysBridge;
    }

    @Override // com.meta.wearable.comms.calling.hera.engine.camera.FeatureCameraInfraProxy
    public void setCameraAccess2(String str, boolean z) {
        C24750yX.A0G(str, 0);
        setCameraOn2(str, null, z, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0031 A[PHI: r3
      0x0031: PHI (r3v1 com.facebook.base.activity.FbFragmentActivity) = 
      (r3v0 com.facebook.base.activity.FbFragmentActivity)
      (r3v0 com.facebook.base.activity.FbFragmentActivity)
      (r3v4 com.facebook.base.activity.FbFragmentActivity)
     binds: [B:26:0x0022, B:28:0x002a, B:30:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.meta.wearable.comms.calling.hera.engine.camera.FeatureCameraInfraProxy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setCameraOn2(String str, String str2, boolean z, boolean z2) {
        C24750yX.A0G(str, 0);
        C0BN c0bn = new C0BN();
        c0bn.element = z2;
        if ((str2 == null || str2.equals(ConstantsKt.DEVICE_ID_HOST)) && z2) {
            c0bn.element = false;
        }
        RsysBridge rsysBridge = this.A00;
        Context context = rsysBridge.A00;
        FbFragmentActivity fbFragmentActivity = null;
        if (context != null) {
            Activity activityA00 = AbstractC460220k.A00(context);
            if (!(activityA00 instanceof FbFragmentActivity) || (fbFragmentActivity = (FbFragmentActivity) activityA00) == null) {
                C18960nH.A0F("RsysBridge", "activity is null, permission request may not be avilable");
            }
        }
        C273418w.A0E(rsysBridge.A07).execute(new HFF(fbFragmentActivity, rsysBridge, str, str2, c0bn, z));
    }
}
