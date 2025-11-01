package com.meta.wearable.applinks.sdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.facebook.wearable.applinks.AppLinkDeviceConnectionStatus;
import com.facebook.wearable.applinks.AppLinkDeviceHardwareState;
import com.facebook.wearable.applinks.AppLinkDeviceMountState;
import com.facebook.wearable.applinks.AppLinkDevicePeakPowerState;
import com.facebook.wearable.applinks.AppLinkDeviceStateResponse;
import com.facebook.wearable.applinks.AppLinkDeviceVideoCallingWifiDirectPeakPowerThrottlingInfo;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC51209Omj;
import p000X.AbstractC57230SjH;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C40307J9c;
import p000X.C51251OoY;
import p000X.QTK;
import p000X.ST3;
import p000X.ST4;
import p000X.ST5;
import p000X.ST6;
import p000X.ST7;
import p000X.ST8;
import p000X.ST9;
import p000X.STA;
import p000X.STB;
import p000X.STC;
import p000X.STD;
import p000X.STE;
import p000X.STF;
import p000X.STG;
import p000X.STH;
import p000X.STI;
import p000X.STJ;
import p000X.STK;
import p000X.STL;
import p000X.STM;
import p000X.STN;
import p000X.STO;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class LinkedAppManagerImpl$listenToDeviceConnectionState$1$1$1 extends Binder implements IInterface {
    public final /* synthetic */ C51251OoY A00;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkedAppManagerImpl$listenToDeviceConnectionState$1$1$1(C51251OoY c51251OoY) {
        this();
        this.A00 = c51251OoY;
        C0DX.A09(-1943109963, C0DX.A03(-1708886832));
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(1910149773, C0DX.A03(-2007379054));
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        int i3;
        AbstractC57230SjH abstractC57230SjH;
        int iA03 = C0DX.A03(-1610188636);
        if (i >= 1) {
            if (i <= 16777215) {
                parcel.enforceInterface("com.facebook.wearable.applinks.IAppLinkDeviceStateCallback");
                if (i == 2) {
                    AppLinkDeviceStateResponse appLinkDeviceStateResponse = (AppLinkDeviceStateResponse) (parcel.readInt() != 0 ? AppLinkDeviceStateResponse.CREATOR.createFromParcel(parcel) : null);
                    int iA032 = C0DX.A03(-1588738857);
                    C24750yX.A0G(appLinkDeviceStateResponse, 0);
                    byte[] bArr = appLinkDeviceStateResponse.serviceUUID;
                    C24750yX.A0B(bArr);
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    ByteBuffer byteBufferOrder = byteBufferWrap.order(byteOrder);
                    UUID uuid = new UUID(byteBufferOrder.getLong(), byteBufferOrder.getLong());
                    ByteBuffer byteBufferOrder2 = ByteBuffer.wrap(new byte[16]).order(byteOrder);
                    byteBufferOrder2.putLong(uuid.getMostSignificantBits());
                    byteBufferOrder2.putLong(uuid.getLeastSignificantBits());
                    byte[] bArrArray = byteBufferOrder2.array();
                    C24750yX.A0C(bArrArray);
                    UUID uuidA00 = QTK.A00(bArrArray);
                    C51251OoY c51251OoY = this.A00;
                    AppLinkDeviceHardwareState appLinkDeviceHardwareState = appLinkDeviceStateResponse.deviceHardwareState;
                    if (appLinkDeviceHardwareState != null) {
                        switch (appLinkDeviceHardwareState) {
                            case HINGE_OPEN:
                                abstractC57230SjH = ST7.A00;
                                break;
                            case HINGE_CLOSED:
                                abstractC57230SjH = ST6.A00;
                                break;
                            case IN_DEEP_SLEEP:
                                abstractC57230SjH = STE.A00;
                                break;
                            case OUT_OF_DEEP_SLEEP:
                                abstractC57230SjH = STG.A00;
                                break;
                            case STREAMING_ACTIVE:
                                abstractC57230SjH = STH.A00;
                                break;
                            case STREAMING_INACTIVE:
                                abstractC57230SjH = STI.A00;
                                break;
                            default:
                                throw C18N.A16();
                        }
                    } else {
                        AppLinkDevicePeakPowerState appLinkDevicePeakPowerState = appLinkDeviceStateResponse.devicePeakPowerState;
                        if (appLinkDevicePeakPowerState != null) {
                            switch (appLinkDevicePeakPowerState) {
                                case NORMAL:
                                    abstractC57230SjH = ST8.A00;
                                    break;
                                case THROTTLE_LEVEL_1:
                                    abstractC57230SjH = STA.A00;
                                    break;
                                case THROTTLE_LEVEL_2:
                                    abstractC57230SjH = STB.A00;
                                    break;
                                case THROTTLE_LEVEL_3:
                                    abstractC57230SjH = STC.A00;
                                    break;
                                case SHUTDOWN:
                                    abstractC57230SjH = ST9.A00;
                                    break;
                                case UNKNOWN:
                                    abstractC57230SjH = STD.A00;
                                    break;
                                default:
                                    throw C18N.A16();
                            }
                        } else {
                            AppLinkDeviceMountState appLinkDeviceMountState = appLinkDeviceStateResponse.deviceMountState;
                            if (appLinkDeviceMountState != null) {
                                int iOrdinal = appLinkDeviceMountState.ordinal();
                                if (iOrdinal == 0) {
                                    abstractC57230SjH = STF.A00;
                                } else {
                                    if (iOrdinal != 1) {
                                        throw C18N.A16();
                                    }
                                    abstractC57230SjH = STJ.A00;
                                }
                            } else {
                                AppLinkDeviceVideoCallingWifiDirectPeakPowerThrottlingInfo appLinkDeviceVideoCallingWifiDirectPeakPowerThrottlingInfo = appLinkDeviceStateResponse.videoCallingWifiDirectPeakPowerThrottlingInfo;
                                if (appLinkDeviceVideoCallingWifiDirectPeakPowerThrottlingInfo == null) {
                                    AppLinkDeviceConnectionStatus appLinkDeviceConnectionStatus = appLinkDeviceStateResponse.deviceConnectionStatus;
                                    if (appLinkDeviceConnectionStatus != null) {
                                        int iOrdinal2 = appLinkDeviceConnectionStatus.ordinal();
                                        if (iOrdinal2 == 0) {
                                            abstractC57230SjH = ST3.A00;
                                        } else if (iOrdinal2 == 1) {
                                            abstractC57230SjH = ST4.A00;
                                        } else if (iOrdinal2 == 2) {
                                            abstractC57230SjH = ST5.A00;
                                        } else if (iOrdinal2 == 3) {
                                            abstractC57230SjH = STK.A00;
                                        }
                                    }
                                    throw C18N.A16();
                                }
                                int iOrdinal3 = appLinkDeviceVideoCallingWifiDirectPeakPowerThrottlingInfo.ordinal();
                                if (iOrdinal3 == 0) {
                                    abstractC57230SjH = STO.A00;
                                } else if (iOrdinal3 == 1) {
                                    abstractC57230SjH = STM.A00;
                                } else if (iOrdinal3 == 2) {
                                    abstractC57230SjH = STL.A00;
                                } else {
                                    if (iOrdinal3 != 3) {
                                        throw C18N.A16();
                                    }
                                    abstractC57230SjH = STN.A00;
                                }
                            }
                        }
                    }
                    C40307J9c c40307J9c = new C40307J9c();
                    c40307J9c.A01 = uuidA00;
                    c40307J9c.A00 = abstractC57230SjH;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    String strA0Z = AnonymousClass001.A0Z(c40307J9c, "onDeviceStateUpdate: status=", AnonymousClass001.A0k());
                    String strA00 = AbstractC50862Ofx.A00(8);
                    AbstractC51209Omj.A00(strA00, strA0Z);
                    Function1 function1 = c51251OoY.A0J;
                    if (function1 != null) {
                        function1.invoke(c40307J9c);
                    }
                    if (appLinkDeviceStateResponse.deviceConnectionStatus == AppLinkDeviceConnectionStatus.CONNECTED) {
                        Function0 function0 = c51251OoY.A0C;
                        if (function0 != null) {
                            AbstractC51209Omj.A00(strA00, AnonymousClass001.A0Z(function0, "Retrying retry task ... ", AnonymousClass001.A0k()));
                        }
                        Function0 function02 = c51251OoY.A0C;
                        if (function02 != null) {
                            function02.invoke();
                        }
                        c51251OoY.A0C = null;
                    }
                    C0DX.A09(-1059006309, iA032);
                    i3 = -2038860952;
                    C0DX.A09(i3, iA03);
                    return true;
                }
            } else if (i == 1598968902) {
                parcel2.writeString("com.facebook.wearable.applinks.IAppLinkDeviceStateCallback");
                i3 = -832986149;
                C0DX.A09(i3, iA03);
                return true;
            }
        }
        boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
        C0DX.A09(143317714, iA03);
        return zOnTransact;
    }

    public LinkedAppManagerImpl$listenToDeviceConnectionState$1$1$1() {
        int iA03 = C0DX.A03(721693282);
        attachInterface(this, "com.facebook.wearable.applinks.IAppLinkDeviceStateCallback");
        C0DX.A09(-397752129, iA03);
    }
}
