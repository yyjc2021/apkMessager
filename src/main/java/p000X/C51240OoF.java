package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.wearable.common.comms.hera.shared.uiextension.DeviceStateConversionKt;
import com.facebook.wearable.mediastream.model.SUPToggleState;
import com.meta.hera.engine.device.DevicePeripheralState;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.OoF, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51240OoF {
    public SUPToggleState A00;
    public DevicePeripheralState A01;
    public AbstractC51233Onv A02;
    public Function0 A03;
    public InterfaceC880948m A04;
    public boolean A05;
    public InterfaceC880948m A06;
    public final C273418w A07;
    public final QZV A08;
    public final C51243OoJ A09;
    public final C4D0 A0A;
    public final FbUserSession A0B;

    public C51240OoF(FbUserSession fbUserSession, C4D0 c4d0) {
        C24750yX.A0G(c4d0, 2);
        this.A0B = fbUserSession;
        this.A0A = c4d0;
        this.A08 = new QZV();
        this.A00 = C51242OoI.A00;
        this.A03 = C51246OoM.A00;
        this.A07 = C273318u.A00(67683);
        this.A02 = C51241OoH.A00;
        this.A09 = new C51243OoJ(new C30379EKm(this, 18), new C30379EKm(this, 19), new C30379EKm(this, 20), new ECa(this, 4), C51245OoL.A00);
        SUPToggleState.deviceIsReadyToConnect = C18N.A0g();
    }

    public static final void A00(C51240OoF c51240OoF) {
        InterfaceC880948m interfaceC880948m = c51240OoF.A04;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        SUPToggleState updatedStatusIndicatorAttributes = c51240OoF.A00.getUpdatedStatusIndicatorAttributes(true, null, null, null, null);
        if (updatedStatusIndicatorAttributes != null) {
            c51240OoF.A05(updatedStatusIndicatorAttributes);
            A01(c51240OoF);
            c51240OoF.A04 = AbstractC42681u7.A02(null, null, new C22689App(c51240OoF, null, 3), c51240OoF.A0A, 3);
        }
    }

    @NeverInline
    public static final void A01(C51240OoF c51240OoF) {
        AnonymousClass001.A09().post(new RunnableC54765RMj(new C30379EKm(c51240OoF, 21)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A02(C51240OoF c51240OoF) {
        AbstractC52479Po3 abstractC52479Po3;
        P7E p7e;
        SUPToggleState p7g;
        AbstractC51233Onv abstractC51233Onv = c51240OoF.A02;
        if (abstractC51233Onv instanceof C51241OoH) {
            p7g = C51242OoI.A00;
        } else {
            if (abstractC51233Onv instanceof Pbd) {
                P7E p7e2 = new P7E();
                p7e2.A00 = false;
                p7e = p7e2;
            } else {
                if (!(abstractC51233Onv instanceof Pba)) {
                    if (abstractC51233Onv instanceof Pbc) {
                        c51240OoF.A09.A02.removeIf(new C50220OHg((Function1) Rg0.A00, 4));
                        Throwable th = ((Pbc) abstractC51233Onv).A00;
                        if (th instanceof J0B) {
                            int iOrdinal = ((J0B) th).error.ordinal();
                            if (iOrdinal == 0) {
                                abstractC52479Po3 = P7Q.A00;
                            } else if (iOrdinal == 1) {
                                abstractC52479Po3 = P7S.A00;
                            } else {
                                if (iOrdinal != 2) {
                                    throw C18N.A16();
                                }
                                abstractC52479Po3 = P7R.A00;
                            }
                        } else {
                            abstractC52479Po3 = P7K.A00;
                        }
                        c51240OoF.A05(new P7G(new BTG(abstractC52479Po3, 27, false), false));
                        A00(c51240OoF);
                    } else if ((abstractC51233Onv instanceof PbZ) || (abstractC51233Onv instanceof Pbb)) {
                        c51240OoF.A09.A02.removeIf(new C50220OHg((Function1) Rg0.A00, 4));
                        C0M4 c0m4 = AbstractC53322QCe.A00.A00;
                        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m4.get();
                        C0M4 c0m42 = AbstractC53322QCe.A01.A00;
                        if (fbSharedPreferences.Ac7(((GC3) c0m42.get()).A01(), false)) {
                            p7g = new P7G(new BTG(null, 15, abstractC51233Onv.A00), abstractC51233Onv instanceof Pbb);
                        } else {
                            C18P.A0U(c0m4).putBoolean(((GC3) c0m42.get()).A01(), true).commitImmediately();
                            P7E p7e3 = new P7E();
                            p7e3.A00 = true;
                            p7e = p7e3;
                        }
                    }
                    A01(c51240OoF);
                }
                boolean z = abstractC51233Onv.A00;
                BTG btg = new BTG(null, 15, z);
                P7F p7f = new P7F();
                p7f.A01 = z;
                p7f.A00 = btg;
                p7e = p7f;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            p7g = p7e;
        }
        c51240OoF.A05(p7g);
        A01(c51240OoF);
    }

    public static final void A03(C51240OoF c51240OoF, AbstractC51233Onv abstractC51233Onv) {
        WarpLog.Companion.m478d("Warp.WarpToggleButton", AnonymousClass001.A0Z(abstractC51233Onv, "Updating device state to ", AnonymousClass001.A0k()));
        c51240OoF.A02 = abstractC51233Onv;
    }

    public static final void A04(C51240OoF c51240OoF, boolean z) {
        InterfaceC880948m interfaceC880948m = c51240OoF.A06;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        SUPToggleState updatedStatusIndicatorAttributes = c51240OoF.A00.getUpdatedStatusIndicatorAttributes(null, null, false, null, null);
        if (!z) {
            if (updatedStatusIndicatorAttributes != null) {
                c51240OoF.A05(updatedStatusIndicatorAttributes);
                A01(c51240OoF);
                return;
            }
            return;
        }
        if (updatedStatusIndicatorAttributes != null) {
            c51240OoF.A05(updatedStatusIndicatorAttributes);
            A01(c51240OoF);
            c51240OoF.A06 = AbstractC42681u7.A02(null, null, new C22689App(c51240OoF, null, 4), c51240OoF.A0A, 3);
        }
    }

    @NeverInline
    public final void A05(SUPToggleState sUPToggleState) {
        WarpLog.Companion.m478d("Warp.WarpToggleButton", AnonymousClass001.A0Z(sUPToggleState, "Updating supToggleState to ", AnonymousClass001.A0k()));
        this.A00 = sUPToggleState;
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x0256  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A06(DevicePeripheralState devicePeripheralState) {
        boolean z;
        EnumC52266PjY enumC52266PjYForNumber;
        P7G p7g;
        EnumC52265PjX enumC52265PjXForNumber;
        EnumC52272Pje enumC52272PjeForNumber;
        EnumC52264PjW enumC52264PjWForNumber;
        EnumC52274Pjg enumC52274PjgForNumber;
        EnumC52274Pjg enumC52274PjgForNumber2;
        EnumC52271Pjd enumC52271PjdForNumber;
        if (devicePeripheralState != null) {
            WarpLog.Companion companion = WarpLog.Companion;
            companion.m478d("Warp.WarpToggleButton", AnonymousClass001.A0Z(devicePeripheralState, "Received new device peripheral state: ", AnonymousClass001.A0k()));
            DevicePeripheralState devicePeripheralState2 = this.A01;
            if ((devicePeripheralState.bitField0_ & 8) == 0) {
                z = false;
            } else {
                if (devicePeripheralState2 != null) {
                    enumC52271PjdForNumber = EnumC52271Pjd.forNumber(devicePeripheralState2.deviceBatteryState_);
                    if (enumC52271PjdForNumber == null) {
                        enumC52271PjdForNumber = EnumC52271Pjd.UNRECOGNIZED;
                    }
                } else {
                    enumC52271PjdForNumber = null;
                }
                EnumC52271Pjd enumC52271PjdForNumber2 = EnumC52271Pjd.forNumber(devicePeripheralState.deviceBatteryState_);
                if (enumC52271PjdForNumber2 == null) {
                    enumC52271PjdForNumber2 = EnumC52271Pjd.UNRECOGNIZED;
                }
                if (enumC52271PjdForNumber != enumC52271PjdForNumber2 || (enumC52271PjdForNumber2 != EnumC52271Pjd.DEVICE_BATTERY_STATE_HIGH && enumC52271PjdForNumber2 != EnumC52271Pjd.DEVICE_BATTERY_STATE_NORMAL)) {
                    z = true;
                }
            }
            EnumC52273Pjf enumC52273PjfForNumber = null;
            if (z) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Device battery state changed: ");
                EnumC52271Pjd enumC52271PjdForNumber3 = EnumC52271Pjd.forNumber(devicePeripheralState.deviceBatteryState_);
                if (enumC52271PjdForNumber3 == null) {
                    enumC52271PjdForNumber3 = EnumC52271Pjd.UNRECOGNIZED;
                }
                companion.m478d("Warp.WarpToggleButton", AnonymousClass001.A0b(enumC52271PjdForNumber3, sbA0k));
                EnumC52271Pjd enumC52271PjdForNumber4 = EnumC52271Pjd.forNumber(devicePeripheralState.deviceBatteryState_);
                if (enumC52271PjdForNumber4 == null) {
                    enumC52271PjdForNumber4 = EnumC52271Pjd.UNRECOGNIZED;
                }
                AbstractC52479Po3 statusIndicatorState = DeviceStateConversionKt.toStatusIndicatorState(enumC52271PjdForNumber4, null);
                if (statusIndicatorState != null) {
                    this.A09.A03(statusIndicatorState);
                }
            }
            if ((devicePeripheralState.bitField0_ & 4) != 0) {
                if (devicePeripheralState2 != null) {
                    enumC52274PjgForNumber = EnumC52274Pjg.forNumber(devicePeripheralState2.deviceThermalState_);
                    if (enumC52274PjgForNumber == null) {
                        enumC52274PjgForNumber = EnumC52274Pjg.UNRECOGNIZED;
                    }
                } else {
                    enumC52274PjgForNumber = null;
                }
                EnumC52274Pjg enumC52274PjgForNumber3 = EnumC52274Pjg.forNumber(devicePeripheralState.deviceThermalState_);
                EnumC52274Pjg enumC52274Pjg = enumC52274PjgForNumber3;
                if (enumC52274PjgForNumber3 == null) {
                    enumC52274PjgForNumber3 = EnumC52274Pjg.UNRECOGNIZED;
                }
                if (enumC52274PjgForNumber != enumC52274PjgForNumber3 || (enumC52274PjgForNumber3 != EnumC52274Pjg.DEVICE_THERMAL_STATE_LIGHT && enumC52274PjgForNumber3 != EnumC52274Pjg.DEVICE_THERMAL_STATE_NORMAL && enumC52274PjgForNumber3 != EnumC52274Pjg.DEVICE_THERMAL_STATE_MODERATE)) {
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append("Device thermal state changed: ");
                    if (enumC52274Pjg == null) {
                        enumC52274Pjg = EnumC52274Pjg.UNRECOGNIZED;
                    }
                    sbA0k2.append(enumC52274Pjg);
                    sbA0k2.append(". prevState: ");
                    if (devicePeripheralState2 != null) {
                        enumC52274PjgForNumber2 = EnumC52274Pjg.forNumber(devicePeripheralState2.deviceThermalState_);
                        if (enumC52274PjgForNumber2 == null) {
                            enumC52274PjgForNumber2 = EnumC52274Pjg.UNRECOGNIZED;
                        }
                    } else {
                        enumC52274PjgForNumber2 = null;
                    }
                    companion.m478d("Warp.WarpToggleButton", AnonymousClass001.A0b(enumC52274PjgForNumber2, sbA0k2));
                    EnumC52274Pjg enumC52274PjgForNumber4 = EnumC52274Pjg.forNumber(devicePeripheralState.deviceThermalState_);
                    if (enumC52274PjgForNumber4 == null) {
                        enumC52274PjgForNumber4 = EnumC52274Pjg.UNRECOGNIZED;
                    }
                    AbstractC52479Po3 statusIndicatorState2 = DeviceStateConversionKt.toStatusIndicatorState(enumC52274PjgForNumber4);
                    if (statusIndicatorState2 != null) {
                        this.A09.A03(statusIndicatorState2);
                    }
                }
            }
            if ((devicePeripheralState.bitField0_ & 128) != 0) {
                if (devicePeripheralState2 != null) {
                    enumC52264PjWForNumber = EnumC52264PjW.forNumber(devicePeripheralState2.deviceConnectivityQualityState_);
                    if (enumC52264PjWForNumber == null) {
                        enumC52264PjWForNumber = EnumC52264PjW.UNRECOGNIZED;
                    }
                } else {
                    enumC52264PjWForNumber = null;
                }
                EnumC52264PjW enumC52264PjWForNumber2 = EnumC52264PjW.forNumber(devicePeripheralState.deviceConnectivityQualityState_);
                if (enumC52264PjWForNumber2 == null) {
                    enumC52264PjWForNumber2 = EnumC52264PjW.UNRECOGNIZED;
                }
                if (enumC52264PjWForNumber != enumC52264PjWForNumber2) {
                    companion.m478d("Warp.WarpToggleButton", AnonymousClass001.A0Z(enumC52264PjWForNumber2, "Device connectivity quality state changed: ", AnonymousClass001.A0k()));
                    EnumC52264PjW enumC52264PjWForNumber3 = EnumC52264PjW.forNumber(devicePeripheralState.deviceConnectivityQualityState_);
                    if (enumC52264PjWForNumber3 == null) {
                        enumC52264PjWForNumber3 = EnumC52264PjW.UNRECOGNIZED;
                    }
                    AbstractC52479Po3 statusIndicatorState3 = DeviceStateConversionKt.toStatusIndicatorState(enumC52264PjWForNumber3);
                    if (statusIndicatorState3 != null) {
                        this.A09.A03(statusIndicatorState3);
                    }
                }
            }
            if ((devicePeripheralState.bitField0_ & 32) != 0) {
                if (devicePeripheralState2 != null) {
                    enumC52272PjeForNumber = EnumC52272Pje.forNumber(devicePeripheralState2.deviceCameraErrorState_);
                    if (enumC52272PjeForNumber == null) {
                        enumC52272PjeForNumber = EnumC52272Pje.UNRECOGNIZED;
                    }
                } else {
                    enumC52272PjeForNumber = null;
                }
                EnumC52272Pje enumC52272PjeForNumber2 = EnumC52272Pje.forNumber(devicePeripheralState.deviceCameraErrorState_);
                if (enumC52272PjeForNumber2 == null) {
                    enumC52272PjeForNumber2 = EnumC52272Pje.UNRECOGNIZED;
                }
                if (enumC52272PjeForNumber != enumC52272PjeForNumber2) {
                    companion.m478d("Warp.WarpToggleButton", AnonymousClass001.A0Z(enumC52272PjeForNumber2, "Device camera error state changed: ", AnonymousClass001.A0k()));
                    EnumC52272Pje enumC52272PjeForNumber3 = EnumC52272Pje.forNumber(devicePeripheralState.deviceCameraErrorState_);
                    if (enumC52272PjeForNumber3 == null) {
                        enumC52272PjeForNumber3 = EnumC52272Pje.UNRECOGNIZED;
                    }
                    AbstractC52479Po3 statusIndicatorState4 = DeviceStateConversionKt.toStatusIndicatorState(enumC52272PjeForNumber3);
                    if (statusIndicatorState4 != null) {
                        this.A09.A03(statusIndicatorState4);
                    }
                }
            }
            if ((devicePeripheralState.bitField0_ & 1) != 0) {
                if (devicePeripheralState2 != null) {
                    enumC52265PjXForNumber = EnumC52265PjX.forNumber(devicePeripheralState2.glassesHingeState_);
                    if (enumC52265PjXForNumber == null) {
                        enumC52265PjXForNumber = EnumC52265PjX.UNRECOGNIZED;
                    }
                } else {
                    enumC52265PjXForNumber = null;
                }
                EnumC52265PjX enumC52265PjXForNumber2 = EnumC52265PjX.forNumber(devicePeripheralState.glassesHingeState_);
                if (enumC52265PjXForNumber2 == null) {
                    enumC52265PjXForNumber2 = EnumC52265PjX.UNRECOGNIZED;
                }
                if (enumC52265PjXForNumber != enumC52265PjXForNumber2) {
                    companion.m478d("Warp.WarpToggleButton", AnonymousClass001.A0Z(enumC52265PjXForNumber2, "Device hinge state changed: ", AnonymousClass001.A0k()));
                    EnumC52265PjX enumC52265PjXForNumber3 = EnumC52265PjX.forNumber(devicePeripheralState.glassesHingeState_);
                    if (enumC52265PjXForNumber3 == null) {
                        enumC52265PjXForNumber3 = EnumC52265PjX.UNRECOGNIZED;
                    }
                    AbstractC52479Po3 statusIndicatorState5 = DeviceStateConversionKt.toStatusIndicatorState(enumC52265PjXForNumber3);
                    if (statusIndicatorState5 != null) {
                        this.A09.A03(statusIndicatorState5);
                    }
                }
            }
            if ((devicePeripheralState.bitField0_ & 2) != 0) {
                if (devicePeripheralState2 != null) {
                    enumC52266PjYForNumber = EnumC52266PjY.forNumber(devicePeripheralState2.glassesMountState_);
                    if (enumC52266PjYForNumber == null) {
                        enumC52266PjYForNumber = EnumC52266PjY.UNRECOGNIZED;
                    }
                } else {
                    enumC52266PjYForNumber = null;
                }
                EnumC52266PjY enumC52266PjYForNumber2 = EnumC52266PjY.forNumber(devicePeripheralState.glassesMountState_);
                if (enumC52266PjYForNumber2 == null) {
                    enumC52266PjYForNumber2 = EnumC52266PjY.UNRECOGNIZED;
                }
                if (enumC52266PjYForNumber != enumC52266PjYForNumber2) {
                    companion.m478d("Warp.WarpToggleButton", AnonymousClass001.A0Z(enumC52266PjYForNumber2, "Device mount state changed: ", AnonymousClass001.A0k()));
                    EnumC52266PjY enumC52266PjYForNumber3 = EnumC52266PjY.forNumber(devicePeripheralState.glassesMountState_);
                    if (enumC52266PjYForNumber3 == null) {
                        enumC52266PjYForNumber3 = EnumC52266PjY.UNRECOGNIZED;
                    }
                    AbstractC52479Po3 statusIndicatorState6 = DeviceStateConversionKt.toStatusIndicatorState(enumC52266PjYForNumber3);
                    if (statusIndicatorState6 != null) {
                        if (statusIndicatorState6.equals(P7X.A00)) {
                            SUPToggleState sUPToggleState = this.A00;
                            if ((sUPToggleState instanceof P7G) && (p7g = (P7G) sUPToggleState) != null && p7g.A01) {
                                A04(this, false);
                            }
                        }
                        this.A09.A03(statusIndicatorState6);
                    }
                }
            }
            if ((devicePeripheralState.bitField0_ & 16) != 0) {
                if (devicePeripheralState2 != null && (enumC52273PjfForNumber = EnumC52273Pjf.forNumber(devicePeripheralState2.devicePeakPowerState_)) == null) {
                    enumC52273PjfForNumber = EnumC52273Pjf.UNRECOGNIZED;
                }
                EnumC52273Pjf enumC52273PjfForNumber2 = EnumC52273Pjf.forNumber(devicePeripheralState.devicePeakPowerState_);
                if (enumC52273PjfForNumber2 == null) {
                    enumC52273PjfForNumber2 = EnumC52273Pjf.UNRECOGNIZED;
                }
                if (enumC52273PjfForNumber != enumC52273PjfForNumber2) {
                    companion.m483i("Warp.WarpToggleButton", AnonymousClass001.A0Z(enumC52273PjfForNumber2, "Device peak power state changed: ", AnonymousClass001.A0k()));
                    EnumC52273Pjf enumC52273PjfForNumber3 = EnumC52273Pjf.forNumber(devicePeripheralState.devicePeakPowerState_);
                    if (enumC52273PjfForNumber3 == null) {
                        enumC52273PjfForNumber3 = EnumC52273Pjf.UNRECOGNIZED;
                    }
                    AbstractC52479Po3 statusIndicatorState7 = DeviceStateConversionKt.toStatusIndicatorState(enumC52273PjfForNumber3);
                    if (statusIndicatorState7 != null) {
                        companion.m483i("Warp.WarpToggleButton", AnonymousClass001.A0Z(statusIndicatorState7, "Updating status indicator for peak power: ", AnonymousClass001.A0k()));
                        this.A09.A03(statusIndicatorState7);
                    }
                }
            }
            this.A01 = devicePeripheralState;
        }
    }

    public final void A07(boolean z) {
        WarpLog.Companion.m478d("Warp.WarpToggleButton", AbstractC10760Rg.A1D("Device connected, isWifi = ", z));
        if (this.A05) {
            A03(this, new Pbb(z));
            this.A05 = false;
        } else {
            A03(this, new PbZ(z));
        }
        C51243OoJ c51243OoJ = this.A09;
        c51243OoJ.A02.removeIf(new C50220OHg((Function1) Rg0.A00, 4));
        c51243OoJ.A03(P7X.A00);
        A02(this);
        DevicePeripheralState devicePeripheralState = this.A01;
        this.A01 = null;
        A06(devicePeripheralState);
    }
}
