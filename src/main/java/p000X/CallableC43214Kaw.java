package p000X;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;

/* renamed from: X.Kaw */
/* loaded from: classes8.dex */
public final class CallableC43214Kaw implements Callable {

    /* renamed from: $t */
    public final int f2464$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public CallableC43214Kaw(Object obj, Object obj2, String str, int i) {
        this.f2464$t = i;
        this.A01 = obj;
        this.A02 = str;
        this.A00 = obj2;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws CameraAccessException {
        try {
            switch (this.f2464$t) {
                case 0:
                    C36722HcA c36722HcA = (C36722HcA) this.A01;
                    String str = this.A02;
                    AbstractC36436HSr.A1W("BloksComponentQueryDiskCache", "removeResponseForKey");
                    C36720Hc8 c36720Hc8 = c36722HcA.A01;
                    C24750yX.A0G(str, 0);
                    c36720Hc8.A00.remove(str);
                    C24750yX.A0G(C0RG.A01, 0);
                    Object obj = c36722HcA.A05.get();
                    C24750yX.A0C(obj);
                    LinkedHashMap linkedHashMap = new LinkedHashMap(C05A.A0A((Map) obj));
                    linkedHashMap.remove(str);
                    C36722HcA.A01(c36722HcA, C05A.A09(linkedHashMap));
                    AbstractC40851qU.A00();
                    return C0Es.A00;
                case 1:
                    String str2 = this.A02;
                    String strA0Z = AbstractC10760Rg.A0Z("syncFetchResponseForKey:", str2);
                    AbstractC36874Hej abstractC36874Hej = (AbstractC36874Hej) this.A00;
                    C36722HcA c36722HcA2 = (C36722HcA) this.A01;
                    AbstractC36436HSr.A1W("BloksComponentQueryDiskCache", strA0Z);
                    L00 l00 = c36722HcA2.A03;
                    abstractC36874Hej.A02("io_read_start", l00.currentMonotonicTimestamp());
                    C36720Hc8 c36720Hc82 = c36722HcA2.A01;
                    C24750yX.A0G(str2, 0);
                    byte[] resourceToMemory = c36720Hc82.A00.readResourceToMemory(str2);
                    abstractC36874Hej.A02("io_read_end", l00.currentMonotonicTimestamp());
                    return resourceToMemory;
                default:
                    R8G r8g = (R8G) this.A00;
                    String str3 = this.A02;
                    CameraDevice.StateCallback stateCallback = (CameraDevice.StateCallback) this.A01;
                    CameraManager cameraManager = r8g.A0P;
                    C06D.A02(cameraManager);
                    cameraManager.openCamera(str3, stateCallback, (Handler) null);
                    return stateCallback;
            }
        } finally {
            AbstractC40851qU.A00();
        }
    }
}
