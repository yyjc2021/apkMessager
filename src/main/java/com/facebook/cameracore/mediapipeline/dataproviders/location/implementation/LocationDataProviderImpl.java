package com.facebook.cameracore.mediapipeline.dataproviders.location.implementation;

import com.facebook.cameracore.mediapipeline.dataproviders.location.interfaces.LocationData;
import com.facebook.cameracore.mediapipeline.dataproviders.location.interfaces.LocationDataProvider;
import com.facebook.jni.HybridData;
import com.facebook.native_bridge.NativeDataPromise;
import p000X.AbstractC48671NGa;
import p000X.C48673NGf;
import p000X.MJh;

/* loaded from: classes9.dex */
public class LocationDataProviderImpl extends LocationDataProvider {
    public AbstractC48671NGa mDataSource;

    public LocationDataProviderImpl() {
        this.mHybridData = initHybrid();
    }

    private native HybridData initHybrid();

    private native void onLocationDataUpdatedNative(LocationData locationData);

    @Override // com.facebook.cameracore.mediapipeline.dataproviders.location.interfaces.LocationDataProvider
    public void getCurrentCityName(NativeDataPromise nativeDataPromise) {
        AbstractC48671NGa abstractC48671NGa = this.mDataSource;
        if (abstractC48671NGa != null) {
            abstractC48671NGa.A08 = nativeDataPromise;
            abstractC48671NGa.A0A = false;
            String str = abstractC48671NGa.A09;
            if (str != null) {
                nativeDataPromise.setValue(str);
                abstractC48671NGa.A0A = true;
            }
        }
    }

    @Override // com.facebook.cameracore.mediapipeline.dataproviders.location.interfaces.LocationDataProvider
    public LocationData getCurrentLocationData() {
        C48673NGf c48673NGfA03;
        AbstractC48671NGa abstractC48671NGa = this.mDataSource;
        if (abstractC48671NGa != null) {
            return (!abstractC48671NGa.A03() || (c48673NGfA03 = abstractC48671NGa.A06.A03("LocationDataSource", MJh.A03)) == null || c48673NGfA03.A03() == null) ? new LocationData(false, 0.0d, 0.0d, 0.0d) : AbstractC48671NGa.A00(abstractC48671NGa, c48673NGfA03);
        }
        return null;
    }

    public void onLocationDataUpdated(LocationData locationData) {
        onLocationDataUpdatedNative(locationData);
    }

    public void release() {
        AbstractC48671NGa abstractC48671NGa = this.mDataSource;
        if (abstractC48671NGa != null) {
            abstractC48671NGa.A02 = null;
        }
    }

    @Override // com.facebook.cameracore.mediapipeline.dataproviders.location.interfaces.LocationDataProvider
    public void setDataSource(AbstractC48671NGa abstractC48671NGa) {
        AbstractC48671NGa abstractC48671NGa2 = this.mDataSource;
        if (abstractC48671NGa != abstractC48671NGa2) {
            if (abstractC48671NGa2 != null) {
                abstractC48671NGa2.A02 = null;
            }
            this.mDataSource = abstractC48671NGa;
            abstractC48671NGa.A02 = this;
            if (abstractC48671NGa.A04 == null) {
                abstractC48671NGa.A02();
            }
        }
    }
}
