package com.facebook.cameracore.mediapipeline.arengineservices.interfaces;

import android.content.Context;
import android.util.Pair;
import com.facebook.cameracore.mediapipeline.dataproviders.facetracker.implementation.FaceTrackerDataProviderConfigurationHybrid;
import com.facebook.cameracore.mediapipeline.dataproviders.javascriptmodules.implementation.JavascriptModulesDataProviderConfigurationHybrid;
import com.facebook.cameracore.mediapipeline.dataproviders.motion.implementation.MotionDataProviderConfigurationHybrid;
import com.facebook.cameracore.mediapipeline.dataproviders.platformevents.implementation.PlatformEventsDataProviderConfigurationHybrid;
import com.facebook.cameracore.mediapipeline.dataproviders.platformevents.implementation.PlatformEventsServiceObjectsWrapper;
import com.facebook.cameracore.mediapipeline.services.audio.interfaces.AudioPlatformComponentHost;
import com.facebook.cameracore.mediapipeline.services.gallerypicker.GalleryPickerServiceConfiguration;
import com.facebook.cameracore.mediapipeline.services.messagechannel.implementation.ServiceMessageChannelHybrid;
import com.facebook.cameracore.mediapipeline.services.messagechannel.implementation.ServiceMessageDataSourceHybrid;
import com.facebook.cameracore.util.Reference;
import com.facebook.jni.HybridData;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import p000X.AbstractC51681Oy8;
import p000X.AbstractC51682Oy9;
import p000X.AbstractC53982QkK;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C18O;
import p000X.C199739cJ;
import p000X.C199749cK;
import p000X.C207259sZ;
import p000X.C207839te;
import p000X.C21139A9v;
import p000X.C24750yX;
import p000X.C47118Mce;
import p000X.C48619NCr;
import p000X.C51683OyA;
import p000X.C51684OyB;
import p000X.C51685OyC;
import p000X.C51686OyD;
import p000X.C51687OyE;
import p000X.C51691OyI;
import p000X.C51692OyK;
import p000X.C51693OyL;
import p000X.C51694OyM;
import p000X.C51695OyN;
import p000X.C51696OyO;
import p000X.C51697OyP;
import p000X.C51698OyQ;
import p000X.C51699OyR;
import p000X.C51700OyS;
import p000X.C51701OyT;
import p000X.C53496QKf;
import p000X.C53710QYr;
import p000X.C8Ea;
import p000X.EnumC198149Xs;
import p000X.QNV;
import p000X.QXQ;
import p000X.ThreadFactoryC51037Oiw;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class EffectServiceHost {
    public C8Ea mArExperimentUtil;
    public EffectAttribution mAttribution;
    public Context mContext;
    public boolean mDestroyed;
    public EffectManifest mEffectManifest;
    public EffectServiceHostConfig mEffectServiceHostConfig;
    public HybridData mHybridData;
    public String mProductSessionId;
    public C47118Mce mServiceConfigurationHybridBuilder;
    public List mServiceConfigurations;
    public List mServiceModules;
    public C53710QYr mServicesHostConfiguration;

    private native void nativeSetCameraSensorRotation(int i);

    private native void nativeSetCurrentOptimizationMode(int i);

    private native void nativeUpdateFrame(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, boolean z, int i10, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, long j, boolean z2, float[] fArr, float[] fArr2, float f, double d, double d2, Reference reference);

    private native void nativeUpdateFrame(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, boolean z, int i10, byte[] bArr, long j, boolean z2, float[] fArr, float[] fArr2, float f, double d, double d2, Reference reference);

    public static ScheduledExecutorService newSingleBackgroundThreadScheduledExecutor(String str) {
        return Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC51037Oiw(str, 1));
    }

    public native void cleanupServices();

    public List createServiceConfigurations(C53710QYr c53710QYr) {
        Iterator it = this.mServiceConfigurations.iterator();
        while (it.hasNext()) {
            ((ServiceConfiguration) it.next()).destroy();
        }
        this.mServiceConfigurations.clear();
        this.mServicesHostConfiguration = c53710QYr;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0v = AnonymousClass001.A0v(Arrays.asList(C51701OyT.A05, C51683OyA.A01, C51693OyL.A01, C51684OyB.A01, C51685OyC.A01, C51694OyM.A01, GalleryPickerServiceConfiguration.A01, C51686OyD.A01, C51695OyN.A01, C51696OyO.A01, C51687OyE.A01, AbstractC51682Oy9.A00, C51699OyR.A02, C51691OyI.A01, AbstractC51681Oy8.A00, C51697OyP.A01));
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator it2 = arrayListA0v.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            HashMap map = c53710QYr.A08;
            if (map.containsKey(next)) {
                arrayListA0t2.add(((AbstractC53982QkK) map.get(next)).A04());
            }
        }
        arrayListA0t.addAll(arrayListA0t2);
        C53496QKf c53496QKf = c53710QYr.A01;
        if (c53496QKf != null) {
            int i = c53496QKf.A01.intValue() != 0 ? 1 : 0;
            String[] strArr = c53496QKf.A06;
            C24750yX.A0C(strArr);
            String[] strArr2 = c53496QKf.A05;
            C24750yX.A0C(strArr2);
            FaceTrackerDataProviderConfigurationHybrid faceTrackerDataProviderConfigurationHybrid = new FaceTrackerDataProviderConfigurationHybrid(FaceTrackerDataProviderConfigurationHybrid.initHybrid(i, strArr, strArr2, c53496QKf.A04, c53496QKf.A00, c53496QKf.A07, c53496QKf.A02, c53496QKf.A03));
            faceTrackerDataProviderConfigurationHybrid.configuration = c53496QKf;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t.add(faceTrackerDataProviderConfigurationHybrid);
        }
        C48619NCr c48619NCr = C51692OyK.A01;
        HashMap map2 = c53710QYr.A08;
        if (map2.containsKey(c48619NCr)) {
            arrayListA0t.add(new MotionDataProviderConfigurationHybrid((C51692OyK) c53710QYr.A01(c48619NCr)));
        }
        C48619NCr c48619NCr2 = C51698OyQ.A02;
        if (map2.containsKey(c48619NCr2)) {
            C51698OyQ c51698OyQ = (C51698OyQ) c53710QYr.A01(c48619NCr2);
            C24750yX.A0G(c51698OyQ, 1);
            PlatformEventsDataProviderConfigurationHybrid platformEventsDataProviderConfigurationHybrid = new PlatformEventsDataProviderConfigurationHybrid();
            platformEventsDataProviderConfigurationHybrid.configuration = c51698OyQ;
            PlatformEventsServiceObjectsWrapper platformEventsServiceObjectsWrapper = new PlatformEventsServiceObjectsWrapper(c51698OyQ.A01, c51698OyQ.A00);
            platformEventsDataProviderConfigurationHybrid.objectsWrapper = platformEventsServiceObjectsWrapper;
            platformEventsDataProviderConfigurationHybrid.mHybridData = PlatformEventsDataProviderConfigurationHybrid.initHybrid(platformEventsServiceObjectsWrapper);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t.add(platformEventsDataProviderConfigurationHybrid);
        }
        C48619NCr c48619NCr3 = C51700OyS.A03;
        if (map2.containsKey(c48619NCr3)) {
            C51700OyS c51700OyS = (C51700OyS) c53710QYr.A01(c48619NCr3);
            C24750yX.A0G(c51700OyS, 1);
            HybridData hybridDataInitHybrid = JavascriptModulesDataProviderConfigurationHybrid.initHybrid(c51700OyS.A02, c51700OyS.A01, c51700OyS.A00);
            C24750yX.A0F(hybridDataInitHybrid);
            JavascriptModulesDataProviderConfigurationHybrid javascriptModulesDataProviderConfigurationHybrid = new JavascriptModulesDataProviderConfigurationHybrid(hybridDataInitHybrid);
            javascriptModulesDataProviderConfigurationHybrid.configuration = c51700OyS;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t.add(javascriptModulesDataProviderConfigurationHybrid);
        }
        Iterator itA0u = C18O.A0u(Collections.unmodifiableMap(c53710QYr.A00));
        while (itA0u.hasNext()) {
            C199749cK c199749cK = (C199749cK) itA0u.next();
            C24750yX.A0G(c199749cK, 1);
            QNV qnv = c199749cK.A01;
            C24750yX.A0C(qnv);
            ServiceMessageDataSourceHybrid serviceMessageDataSourceHybrid = new ServiceMessageDataSourceHybrid(qnv);
            qnv.A00 = serviceMessageDataSourceHybrid;
            C199739cJ c199739cJ = qnv.A01;
            if (c199739cJ != null) {
                int i2 = c199739cJ.A00;
                ByteBuffer byteBuffer = c199739cJ.A01;
                serviceMessageDataSourceHybrid.setConfiguration(i2, byteBuffer, byteBuffer.position());
            }
            HybridData hybridDataInitHybrid2 = ServiceMessageChannelHybrid.initHybrid(serviceMessageDataSourceHybrid, c199749cK.A00.mCppValue);
            C24750yX.A0F(hybridDataInitHybrid2);
            arrayListA0t.add(new ServiceMessageChannelHybrid(hybridDataInitHybrid2));
        }
        this.mServiceConfigurations = arrayListA0t;
        Iterator it3 = this.mServiceModules.iterator();
        while (it3.hasNext()) {
            ServiceConfiguration serviceConfigurationCreateConfiguration = ((ServiceModule) it3.next()).createConfiguration(c53710QYr);
            if (serviceConfigurationCreateConfiguration != null) {
                this.mServiceConfigurations.add(serviceConfigurationCreateConfiguration);
            }
        }
        return this.mServiceConfigurations;
    }

    public synchronized void destroy() {
        if (!this.mDestroyed) {
            this.mHybridData.resetNative();
            Iterator it = this.mServiceConfigurations.iterator();
            while (it.hasNext()) {
                ((ServiceConfiguration) it.next()).destroy();
            }
            this.mServiceConfigurations.clear();
            Iterator it2 = this.mServiceModules.iterator();
            while (it2.hasNext()) {
                ((ServiceModule) it2.next()).mHybridData.resetNative();
            }
            this.mServiceModules.clear();
            this.mDestroyed = true;
        }
    }

    public AudioPlatformComponentHost getAudioPlatformComponentHost() {
        C207839te c207839te;
        WeakReference weakReference;
        C53710QYr c53710QYr = this.mServicesHostConfiguration;
        if (c53710QYr == null || (c207839te = c53710QYr.A06) == null || (weakReference = c207839te.A02) == null) {
            return null;
        }
        return (AudioPlatformComponentHost) weakReference.get();
    }

    public native void resetServices();

    public void setAttribution(EffectAttribution effectAttribution) {
        this.mAttribution = effectAttribution;
    }

    public void setCameraSensorRotation(int i) {
        nativeSetCameraSensorRotation(i);
    }

    public void setCurrentOptimizationMode(EnumC198149Xs enumC198149Xs) {
        nativeSetCurrentOptimizationMode(enumC198149Xs.mCppValue);
    }

    public void setManifest(EffectManifest effectManifest) {
        this.mEffectManifest = effectManifest;
    }

    public native void stopEffect();

    /* JADX WARN: Removed duplicated region for block: B:67:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void updateFrame(C21139A9v c21139A9v, int i, boolean z) {
        int length;
        int i2;
        int i3;
        int i4;
        int i5;
        ByteBuffer byteBuffer;
        QXQ qxq = (QXQ) c21139A9v.get();
        int i6 = qxq.A04;
        int i7 = qxq.A02;
        C207259sZ[] c207259sZArr = qxq.A0C;
        Pair pair = qxq.A08;
        ByteBuffer byteBuffer2 = null;
        float[] fArr = pair != null ? new float[]{C18N.A00(pair.first), C18N.A00(pair.second)} : null;
        byte[] bArr = qxq.A0A;
        if (bArr != null) {
            nativeUpdateFrame(i6, i7, i6, 0, i6, 0, i6, 0, i, z, qxq.A03, bArr, qxq.A07, qxq.A09, qxq.A0B, fArr, qxq.A00, qxq.A06, qxq.A05, c21139A9v.A00());
            return;
        }
        if (c207259sZArr == null || (length = c207259sZArr.length) <= 0) {
            return;
        }
        C207259sZ c207259sZ = c207259sZArr[0];
        int i8 = c207259sZ.A01;
        int i9 = i6;
        if (i8 != 0) {
            i9 = i8;
        }
        int i10 = c207259sZ.A00;
        if (length > 1) {
            C207259sZ c207259sZ2 = c207259sZArr[1];
            i2 = c207259sZ2.A01;
            if (i2 == 0) {
                i2 = i6;
            }
            i3 = c207259sZ2.A00;
            if (length > 2) {
                C207259sZ c207259sZ3 = c207259sZArr[2];
                i4 = c207259sZ3.A01;
                if (i4 == 0) {
                    i4 = i6;
                }
                i5 = c207259sZ3.A00;
            }
            int i11 = qxq.A03;
            ByteBuffer byteBuffer3 = c207259sZ.A02;
            if (length <= 1) {
                byteBuffer = c207259sZArr[1].A02;
                if (length > 2) {
                    byteBuffer2 = c207259sZArr[2].A02;
                }
            } else {
                byteBuffer = null;
            }
            nativeUpdateFrame(i6, i7, i9, i10, i2, i3, i4, i5, i, z, i11, byteBuffer3, byteBuffer, byteBuffer2, qxq.A07, qxq.A09, qxq.A0B, fArr, qxq.A00, qxq.A06, qxq.A05, c21139A9v.A00());
        }
        i2 = i6;
        i3 = 0;
        i4 = i6;
        i5 = 0;
        int i112 = qxq.A03;
        ByteBuffer byteBuffer32 = c207259sZ.A02;
        if (length <= 1) {
        }
        nativeUpdateFrame(i6, i7, i9, i10, i2, i3, i4, i5, i, z, i112, byteBuffer32, byteBuffer, byteBuffer2, qxq.A07, qxq.A09, qxq.A0B, fArr, qxq.A00, qxq.A06, qxq.A05, c21139A9v.A00());
    }
}
