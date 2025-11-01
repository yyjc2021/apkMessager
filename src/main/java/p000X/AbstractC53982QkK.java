package p000X;

import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceConfiguration;
import com.facebook.cameracore.mediapipeline.dataproviders.platformevents.implementation.PlatformEventsServiceObjectsWrapper;
import com.facebook.cameracore.mediapipeline.services.avatars.AvatarsDataProviderConfigurationHybrid;
import com.facebook.cameracore.mediapipeline.services.avatars.AvatarsDataProviderDelegateBridge;
import com.facebook.cameracore.mediapipeline.services.avatars.AvatarsNativeInputDelegate;
import com.facebook.cameracore.mediapipeline.services.cameracontrol.CameraControlServiceConfigurationHybrid;
import com.facebook.cameracore.mediapipeline.services.camerashare.CameraShareServiceConfigurationHybrid;
import com.facebook.cameracore.mediapipeline.services.captureevent.CaptureEventServiceConfigurationHybrid;
import com.facebook.cameracore.mediapipeline.services.deeplink.DeepLinkAssetProviderConfigurationHybrid;
import com.facebook.cameracore.mediapipeline.services.externalasset.ExternalAssetProviderConfigurationHybrid;
import com.facebook.cameracore.mediapipeline.services.gallerypicker.GalleryPickerServiceConfiguration;
import com.facebook.cameracore.mediapipeline.services.gallerypicker.GalleryPickerServiceConfigurationHybrid;
import com.facebook.cameracore.mediapipeline.services.haptic.HapticServiceConfigurationHybrid;
import com.facebook.cameracore.mediapipeline.services.haptic.HapticServiceDelegateWrapper;
import com.facebook.cameracore.mediapipeline.services.instruction.InstructionServiceConfigurationHybrid;
import com.facebook.cameracore.mediapipeline.services.intereffectlinking.InterEffectLinkingServiceConfigurationHybrid;
import com.facebook.cameracore.mediapipeline.services.locale.LocaleServiceConfigurationHybrid;
import com.facebook.cameracore.mediapipeline.services.touch.implementation.TouchGesturesDataProviderConfigurationHybrid;
import com.facebook.cameracore.mediapipeline.services.touch.implementation.TouchGesturesDelegateWrapper;
import com.facebook.cameracore.mediapipeline.services.uicontrol.UIControlServiceConfigurationHybrid;
import com.facebook.cameracore.mediapipeline.services.uicontrol.UIControlServiceDelegateWrapper;
import com.facebook.cameracore.mediapipeline.services.weather.WeatherServiceConfigurationHybrid;
import com.facebook.cameracore.mediapipeline.services.weather.WeatherServiceDataSource;
import com.facebook.compphoto.sdk.pipeline.graphs.arengine.asset.TreatmentExternalAssetLocalDataSource;
import com.facebook.jni.HybridData;
import com.google.common.collect.ImmutableMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.QkK */
/* loaded from: classes10.dex */
public abstract class AbstractC53982QkK {
    public static void A00(C48619NCr c48619NCr, QYq qYq, AbstractC53982QkK abstractC53982QkK) {
        qYq.A00(c48619NCr, abstractC53982QkK);
        C48619NCr c48619NCr2 = C51690OyH.A01;
        C58798Tcr c58798Tcr = new C58798Tcr();
        C51690OyH c51690OyH = new C51690OyH();
        c51690OyH.A00 = c58798Tcr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        qYq.A00(c48619NCr2, c51690OyH);
    }

    public static void A01(QYq qYq) {
        C48619NCr c48619NCr = C51684OyB.A01;
        R3K r3k = new R3K(0, 0, 0, 0);
        C51684OyB c51684OyB = new C51684OyB();
        c51684OyB.A00 = r3k;
        qYq.A00(c48619NCr, c51684OyB);
    }

    public static void A02(QYq qYq) {
        qYq.A00(C51697OyP.A01, new C51697OyP(new TMF()));
    }

    public static void A03(QYq qYq, ImmutableMap immutableMap) {
        qYq.A00(C51700OyS.A03, new C51700OyS((String[]) immutableMap.keySet().toArray(new String[0]), (String[]) immutableMap.values().toArray(new String[0]), true));
        qYq.A00(C51694OyM.A01, new C51694OyM(new TreatmentExternalAssetLocalDataSource()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ServiceConfiguration A04() {
        int i;
        AvatarsDataProviderDelegateBridge avatarsDataProviderDelegateBridge;
        HybridData hybridDataInitHybrid;
        CameraControlServiceConfigurationHybrid cameraControlServiceConfigurationHybrid;
        CameraControlServiceConfigurationHybrid cameraControlServiceConfigurationHybrid2;
        if (this instanceof C51691OyI) {
            C51691OyI c51691OyI = (C51691OyI) this;
            WeatherServiceConfigurationHybrid weatherServiceConfigurationHybrid = new WeatherServiceConfigurationHybrid(WeatherServiceConfigurationHybrid.initHybrid(c51691OyI.A00));
            weatherServiceConfigurationHybrid.mConfiguration = c51691OyI;
            cameraControlServiceConfigurationHybrid2 = weatherServiceConfigurationHybrid;
        } else if (this instanceof C51699OyR) {
            C51699OyR c51699OyR = (C51699OyR) this;
            UIControlServiceDelegateWrapper uIControlServiceDelegateWrapper = c51699OyR.A01;
            UIControlServiceConfigurationHybrid uIControlServiceConfigurationHybrid = new UIControlServiceConfigurationHybrid(UIControlServiceConfigurationHybrid.initHybrid(uIControlServiceDelegateWrapper, 0.0f, -1));
            uIControlServiceConfigurationHybrid.mConfiguration = c51699OyR;
            uIControlServiceConfigurationHybrid.mWrapper = uIControlServiceDelegateWrapper;
            cameraControlServiceConfigurationHybrid2 = uIControlServiceConfigurationHybrid;
        } else {
            if (this instanceof C51697OyP) {
                C51697OyP c51697OyP = (C51697OyP) this;
                TouchGesturesDataProviderConfigurationHybrid touchGesturesDataProviderConfigurationHybrid = new TouchGesturesDataProviderConfigurationHybrid();
                touchGesturesDataProviderConfigurationHybrid.configuration = c51697OyP;
                TouchGesturesDelegateWrapper touchGesturesDelegateWrapper = new TouchGesturesDelegateWrapper();
                touchGesturesDataProviderConfigurationHybrid.delegate = touchGesturesDelegateWrapper;
                c51697OyP.A00.A03.add(touchGesturesDelegateWrapper);
                hybridDataInitHybrid = TouchGesturesDataProviderConfigurationHybrid.initHybrid(touchGesturesDelegateWrapper);
                cameraControlServiceConfigurationHybrid = touchGesturesDataProviderConfigurationHybrid;
            } else if (this instanceof C51687OyE) {
                C51687OyE c51687OyE = (C51687OyE) this;
                LocaleServiceConfigurationHybrid localeServiceConfigurationHybrid = new LocaleServiceConfigurationHybrid(LocaleServiceConfigurationHybrid.initHybrid(c51687OyE.A00));
                localeServiceConfigurationHybrid.mConfiguration = c51687OyE;
                cameraControlServiceConfigurationHybrid2 = localeServiceConfigurationHybrid;
            } else if (this instanceof C51696OyO) {
                C51696OyO c51696OyO = (C51696OyO) this;
                InterEffectLinkingServiceConfigurationHybrid interEffectLinkingServiceConfigurationHybrid = new InterEffectLinkingServiceConfigurationHybrid(InterEffectLinkingServiceConfigurationHybrid.initHybrid(c51696OyO.A00));
                interEffectLinkingServiceConfigurationHybrid.mConfiguration = c51696OyO;
                cameraControlServiceConfigurationHybrid2 = interEffectLinkingServiceConfigurationHybrid;
            } else if (this instanceof C51695OyN) {
                C51695OyN c51695OyN = (C51695OyN) this;
                InstructionServiceConfigurationHybrid instructionServiceConfigurationHybrid = new InstructionServiceConfigurationHybrid(InstructionServiceConfigurationHybrid.initHybrid(c51695OyN.A00));
                instructionServiceConfigurationHybrid.mConfiguration = c51695OyN;
                cameraControlServiceConfigurationHybrid2 = instructionServiceConfigurationHybrid;
            } else if (this instanceof C51686OyD) {
                HapticServiceConfigurationHybrid hapticServiceConfigurationHybrid = new HapticServiceConfigurationHybrid();
                QHI qhi = ((C51686OyD) this).A00;
                HapticServiceDelegateWrapper hapticServiceDelegateWrapper = new HapticServiceDelegateWrapper();
                hapticServiceDelegateWrapper.mDelegate = qhi;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                hapticServiceConfigurationHybrid.mDelegateWrapper = hapticServiceDelegateWrapper;
                hybridDataInitHybrid = HapticServiceConfigurationHybrid.initHybrid(hapticServiceDelegateWrapper);
                cameraControlServiceConfigurationHybrid = hapticServiceConfigurationHybrid;
            } else {
                if (this instanceof GalleryPickerServiceConfiguration) {
                    return new GalleryPickerServiceConfigurationHybrid((GalleryPickerServiceConfiguration) this);
                }
                if (this instanceof C51694OyM) {
                    return new ExternalAssetProviderConfigurationHybrid((C51694OyM) this);
                }
                if (this instanceof C51685OyC) {
                    C51685OyC c51685OyC = (C51685OyC) this;
                    DeepLinkAssetProviderConfigurationHybrid deepLinkAssetProviderConfigurationHybrid = new DeepLinkAssetProviderConfigurationHybrid(DeepLinkAssetProviderConfigurationHybrid.initHybrid(c51685OyC.A00));
                    deepLinkAssetProviderConfigurationHybrid.mConfiguration = c51685OyC;
                    cameraControlServiceConfigurationHybrid2 = deepLinkAssetProviderConfigurationHybrid;
                } else {
                    if (this instanceof C51684OyB) {
                        return new CaptureEventServiceConfigurationHybrid((C51684OyB) this);
                    }
                    if (this instanceof C51693OyL) {
                        C51693OyL c51693OyL = (C51693OyL) this;
                        CameraShareServiceConfigurationHybrid cameraShareServiceConfigurationHybrid = new CameraShareServiceConfigurationHybrid(CameraShareServiceConfigurationHybrid.initHybrid(c51693OyL.A00));
                        cameraShareServiceConfigurationHybrid.configuration = c51693OyL;
                        cameraControlServiceConfigurationHybrid2 = cameraShareServiceConfigurationHybrid;
                    } else {
                        if (!(this instanceof C51683OyA)) {
                            if (!(this instanceof C51701OyT)) {
                                return null;
                            }
                            C51701OyT c51701OyT = (C51701OyT) this;
                            AvatarsDataProviderConfigurationHybrid avatarsDataProviderConfigurationHybrid = AvatarsDataProviderConfigurationHybrid.$redex_init_class;
                            String str = c51701OyT.A04;
                            if (str == null) {
                                str = "";
                            }
                            String str2 = c51701OyT.A03;
                            String str3 = str2 != null ? str2 : "";
                            switch (c51701OyT.A02.intValue()) {
                                case 1:
                                    i = 1;
                                    break;
                                case 2:
                                    i = 2;
                                    break;
                                case 3:
                                    i = 3;
                                    break;
                                case 4:
                                    i = 4;
                                    break;
                                default:
                                    i = 0;
                                    break;
                            }
                            InterfaceC55859RrC interfaceC55859RrC = c51701OyT.A00;
                            if (interfaceC55859RrC != null) {
                                avatarsDataProviderDelegateBridge = new AvatarsDataProviderDelegateBridge();
                                avatarsDataProviderDelegateBridge.mDelegate = interfaceC55859RrC;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            } else {
                                avatarsDataProviderDelegateBridge = null;
                            }
                            AvatarsNativeInputDelegate avatarsNativeInputDelegate = c51701OyT.A01;
                            if (avatarsNativeInputDelegate == null) {
                                avatarsNativeInputDelegate = new AvatarsNativeInputDelegate();
                            }
                            return new AvatarsDataProviderConfigurationHybrid(AvatarsDataProviderConfigurationHybrid.initHybrid(str, str3, i, avatarsDataProviderDelegateBridge, avatarsNativeInputDelegate));
                        }
                        C51683OyA c51683OyA = (C51683OyA) this;
                        CameraControlServiceConfigurationHybrid cameraControlServiceConfigurationHybrid3 = new CameraControlServiceConfigurationHybrid(CameraControlServiceConfigurationHybrid.initHybrid(c51683OyA.A00));
                        cameraControlServiceConfigurationHybrid3.mConfiguration = c51683OyA;
                        cameraControlServiceConfigurationHybrid2 = cameraControlServiceConfigurationHybrid3;
                    }
                }
            }
            cameraControlServiceConfigurationHybrid.mHybridData = hybridDataInitHybrid;
            cameraControlServiceConfigurationHybrid2 = cameraControlServiceConfigurationHybrid;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return cameraControlServiceConfigurationHybrid2;
    }

    public void A05() {
        QN8 qn8;
        PlatformEventsServiceObjectsWrapper platformEventsServiceObjectsWrapper;
        if (this instanceof C51697OyP) {
            ((C51697OyP) this).A00.A03.clear();
            return;
        }
        if (this instanceof C51684OyB) {
            InterfaceC55534Rjz interfaceC55534Rjz = ((C51684OyB) this).A00;
            if (interfaceC55534Rjz != null) {
                ((R3K) interfaceC55534Rjz).A06.clear();
                return;
            }
            return;
        }
        if (this instanceof C51691OyI) {
            WeatherServiceDataSource weatherServiceDataSource = ((C51691OyI) this).A00;
            if (weatherServiceDataSource != null) {
                weatherServiceDataSource.stop();
                return;
            }
            return;
        }
        if (this instanceof C51701OyT) {
            ((C51701OyT) this).A01 = null;
        } else {
            if (!(this instanceof C51698OyQ) || (qn8 = ((C51698OyQ) this).A00) == null || (platformEventsServiceObjectsWrapper = qn8.A00) == null) {
                return;
            }
            platformEventsServiceObjectsWrapper._isAlive = false;
            platformEventsServiceObjectsWrapper.mHybridData.resetNative();
        }
    }
}
