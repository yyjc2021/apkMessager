package p000X;

import android.content.Context;
import com.facebook.cameracore.mediapipeline.arclass.common.ARClass;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.EffectServiceHostConfig;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.WorldTrackerDataProviderConfigWithSlam;
import com.facebook.cameracore.mediapipeline.arengineservices.messengereffectservicehost.MessengerEffectServiceHost;
import com.facebook.cameracore.mediapipeline.dataproviders.facetracker.interfaces.FaceTrackerDataProviderConfig;
import com.facebook.cameracore.mediapipeline.dataproviders.framebrightness.interfaces.FrameBrightnessDataProviderConfig;
import com.facebook.cameracore.mediapipeline.dataproviders.worldtracker.interfaces.WorldTrackerDataProviderConfig;
import redex.C$StoreFenceHelper;

/* renamed from: X.8Ek */
/* loaded from: classes5.dex */
public final class C174888Ek {
    public C174898El A00;
    public final ARClass A01;
    public final C174918En A02;
    public final C174838Ec A03;
    public final C8Ea A04;
    public final C0NH A05;
    public final String A06;

    public C174888Ek(ARClass aRClass, FaceTrackerDataProviderConfig faceTrackerDataProviderConfig, FrameBrightnessDataProviderConfig frameBrightnessDataProviderConfig, C174838Ec c174838Ec, C8Ea c8Ea, C0NH c0nh, String str, String str2) {
        C174898El c174898El = new C174898El(str);
        this.A06 = str2;
        this.A03 = c174838Ec;
        this.A04 = c8Ea;
        this.A01 = aRClass;
        this.A05 = c0nh;
        this.A00 = c174898El;
        C174918En c174918En = new C174918En();
        c174918En.A01 = faceTrackerDataProviderConfig;
        c174918En.A02 = frameBrightnessDataProviderConfig;
        this.A02 = c174918En;
    }

    public MessengerEffectServiceHost A00(Context context) {
        C174918En c174918En = this.A02;
        C21128A9k c21128A9k = new C21128A9k();
        c174918En.A03 = c21128A9k;
        WorldTrackerDataProviderConfig worldTrackerDataProviderConfig = new WorldTrackerDataProviderConfig();
        WorldTrackerDataProviderConfigWithSlam worldTrackerDataProviderConfigWithSlam = new WorldTrackerDataProviderConfigWithSlam();
        worldTrackerDataProviderConfigWithSlam.config = worldTrackerDataProviderConfig;
        worldTrackerDataProviderConfigWithSlam.isARCoreEnabled = false;
        worldTrackerDataProviderConfigWithSlam.useFirstframe = false;
        worldTrackerDataProviderConfigWithSlam.slamFactoryProvider = null;
        c174918En.A00 = worldTrackerDataProviderConfigWithSlam;
        C174838Ec c174838Ec = this.A03;
        C8Ea c8Ea = this.A04;
        ARClass aRClass = this.A01;
        C0NH c0nh = this.A05;
        EffectServiceHostConfig effectServiceHostConfig = new EffectServiceHostConfig();
        effectServiceHostConfig.mFaceTrackerDataProviderConfig = c174918En.A01;
        effectServiceHostConfig.mFrameBrightnessDataProviderConfig = c174918En.A02;
        effectServiceHostConfig.mWorldTrackerDataProviderConfigWithSlam = worldTrackerDataProviderConfigWithSlam;
        effectServiceHostConfig.mSlamLibraryProvider = c21128A9k;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new MessengerEffectServiceHost(context, c174838Ec, c8Ea, aRClass, c0nh, effectServiceHostConfig, this.A06, this.A00, null);
    }
}
