package p000X;

import com.facebook.cameracore.mediapipeline.dataproviders.worldtracker.interfaces.DeviceConfig;
import com.facebook.cameracore.mediapipeline.dataproviders.worldtracker.interfaces.WorldTrackingDataProviderDelegateWrapper;
import redex.C$StoreFenceHelper;

/* renamed from: X.QJx, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53490QJx {
    public String A00;
    public final int A01;
    public final int A02;
    public final DeviceConfig A03;
    public final WorldTrackingDataProviderDelegateWrapper A04;

    public AbstractC53490QJx(DeviceConfig deviceConfig, InterfaceC55533Rjy interfaceC55533Rjy, String str, int i, int i2) {
        this.A01 = i;
        this.A02 = i2;
        this.A03 = deviceConfig;
        this.A00 = str;
        WorldTrackingDataProviderDelegateWrapper worldTrackingDataProviderDelegateWrapper = new WorldTrackingDataProviderDelegateWrapper();
        worldTrackingDataProviderDelegateWrapper.mDelegate = interfaceC55533Rjy;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = worldTrackingDataProviderDelegateWrapper;
    }
}
