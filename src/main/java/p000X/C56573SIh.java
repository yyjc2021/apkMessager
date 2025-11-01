package p000X;

import com.facebook.messenger.notification.engine.MSGNotificationEngineInstagramSyncPathIntegrator;
import com.facebook.simplejni.NativeHolder;

/* renamed from: X.SIh, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56573SIh extends MSGNotificationEngineInstagramSyncPathIntegrator.MSGNotificationEngineInstagramSyncPathIntegratorAsyncCallback {
    public final /* synthetic */ MSGNotificationEngineInstagramSyncPathIntegrator A00;

    public C56573SIh(MSGNotificationEngineInstagramSyncPathIntegrator mSGNotificationEngineInstagramSyncPathIntegrator) {
        this.A00 = mSGNotificationEngineInstagramSyncPathIntegrator;
    }

    @Override // com.facebook.messenger.notification.engine.MSGNotificationEngineInstagramSyncPathIntegrator.MSGNotificationEngineInstagramSyncPathIntegratorAsyncCallback
    public void onIntegratorCreate(NativeHolder nativeHolder) {
        C24750yX.A0G(nativeHolder, 0);
        MSGNotificationEngineInstagramSyncPathIntegrator mSGNotificationEngineInstagramSyncPathIntegrator = this.A00;
        TNr tNr = MSGNotificationEngineInstagramSyncPathIntegrator.Companion;
        mSGNotificationEngineInstagramSyncPathIntegrator.mNativeHolder = nativeHolder;
    }
}
