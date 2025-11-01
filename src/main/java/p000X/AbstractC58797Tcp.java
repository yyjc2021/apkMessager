package p000X;

import com.facebook.cameracore.mediapipeline.services.persistence.interfaces.PersistenceServiceDelegateHybrid;
import com.facebook.cameracore.mediapipeline.services.persistence.interfaces.PersistenceServiceDelegateJavaHybrid;
import com.facebook.native_bridge.NativeDataPromise;

/* renamed from: X.Tcp */
/* loaded from: classes11.dex */
public abstract class AbstractC58797Tcp implements InterfaceC55643Rm6 {
    public abstract void A00(String str, NativeDataPromise nativeDataPromise);

    public abstract void A01(String str, NativeDataPromise nativeDataPromise);

    public abstract void A02(String str, String str2, NativeDataPromise nativeDataPromise);

    @Override // p000X.InterfaceC55643Rm6
    public PersistenceServiceDelegateHybrid AKZ() {
        return new PersistenceServiceDelegateJavaHybrid(this);
    }
}
