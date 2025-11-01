package p000X;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.mobileconfig.init.MobileConfigSessionlessInit;
import com.facebook.wearable.airshield.security.PublicKey;
import com.facebook.wearable.manifest.Manifest;
import com.facebook.wearable.manifest.ManifestDevice;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.common.monad.railway.Result;
import com.meta.mfa.credentials.SignalAllAcceptedCredentialsRequest;
import com.meta.mfa.credentials.SignalUnknownCredentialRequest;
import com.meta.mfa.platform.MfaPlatformCreateCredentialHandler;
import com.meta.trusteddevice.attestation.credentialstore.ExternalUser;
import com.meta.wearable.acdc.ACDCService;
import com.meta.wearable.acdc.BtcLeaseResponseSuccess;
import com.meta.wearable.acdc.WiFiLeaseResponse;
import com.meta.wearable.acdc.sdk.auth.ConstellationAuthentication;
import com.meta.wearable.warp.core.utils.proto.snappmanager.SnAppManagerProtos;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kkq */
/* loaded from: classes8.dex */
public final class C43768Kkq extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2582$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43768Kkq(Object obj, int i) {
        super(1);
        this.f2582$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:378:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x06f0  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws RemoteException {
        boolean z;
        Function2 function2;
        boolean z2;
        Object obj2;
        Object obj3;
        Result resultA02;
        Function1 c43768Kkq;
        C42889KPo c42889KPo;
        ArrayList arrayListA00;
        BluetoothAdapter bluetoothAdapterA00;
        String name;
        int length;
        InterfaceC44566Kym c42895KPv;
        C41877Jqx c41877Jqx;
        BluetoothAdapter bluetoothAdapterA002;
        ConstellationAuthentication constellationAuthentication;
        C39705ItX c39705ItX;
        StringBuilder sbA0w;
        String str;
        C39705ItX c39705ItXA00;
        StringBuilder sbA0w2;
        String str2;
        Object obj4;
        int i;
        String str3;
        Integer num;
        int i2;
        Function1 function1;
        BTQ btq;
        C0WC c0wc;
        C48M c48m;
        C39705ItX c39705ItXA002;
        StringBuilder sbA0k;
        Object obj5;
        C39705ItX c39705ItX2;
        String str4;
        String str5;
        Object obj6;
        Result resultA022;
        Object bt8 = obj;
        switch (this.f2582$t) {
            case 0:
                z = false;
                C24750yX.A0G(bt8, 0);
                function2 = ((MfaPlatformCreateCredentialHandler) this.A00).A0B;
                return function2.invoke(bt8, Boolean.valueOf(z));
            case 1:
                z = false;
                C24750yX.A0G(bt8, 0);
                function2 = ((C48071Mt6) this.A00).A02;
                return function2.invoke(bt8, Boolean.valueOf(z));
            case 2:
                ExternalUser externalUser = (ExternalUser) bt8;
                C24750yX.A0G(externalUser, 0);
                SignalAllAcceptedCredentialsRequest signalAllAcceptedCredentialsRequest = (SignalAllAcceptedCredentialsRequest) this.A00;
                if (!signalAllAcceptedCredentialsRequest.allAcceptedCredentialIds.contains(externalUser.attestedCredential.credentialId)) {
                    z2 = C24750yX.areEqual(externalUser.externalUserId, signalAllAcceptedCredentialsRequest.userId);
                }
                return Boolean.valueOf(z2);
            case 3:
                ExternalUser externalUser2 = (ExternalUser) bt8;
                C24750yX.A0G(externalUser2, 0);
                obj2 = externalUser2.attestedCredential.credentialId;
                obj3 = ((SignalUnknownCredentialRequest) this.A00).credentialId;
                return Boolean.valueOf(C24750yX.areEqual(obj2, obj3));
            case 4:
                return this.A00;
            case 5:
                BluetoothDevice bluetoothDevice = (BluetoothDevice) bt8;
                C24750yX.A0G(bluetoothDevice, 0);
                C42889KPo c42889KPo2 = (C42889KPo) this.A00;
                C39705ItX.A00.mo3i("LinkedAppManagerImpl", AbstractC10760Rg.A0Z("Bond removed for device ", bluetoothDevice.getAddress()));
                resultA02 = c42889KPo2.A09.A02();
                Result.A00(resultA02, c42889KPo2, 8);
                c43768Kkq = C43972KoP.A00;
                resultA02.A05(c43768Kkq);
                return C0Es.A00;
            case 6:
                Manifest manifest = (Manifest) bt8;
                C24750yX.A0G(manifest, 0);
                C39705ItX c39705ItX3 = C39705ItX.A00;
                c39705ItX3.mo3i("LinkedAppManagerImpl", AbstractC10760Rg.A0q("[version=", ", numDevices=", AbstractC22351AkC.A00(432), manifest.getVersion(), manifest.getDevicesSize()));
                c42889KPo = (C42889KPo) this.A00;
                boolean zA03 = C42889KPo.A03(c42889KPo);
                C42889KPo.A01(c42889KPo, zA03 ? EnumC39838Ivj.A06 : EnumC39838Ivj.A02);
                List devicesList = manifest.getDevicesList();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj7 : devicesList) {
                    byte[] bArr = ((ManifestDevice) obj7).vendorData;
                    int length2 = bArr.length;
                    if (length2 != 0) {
                        if (length2 == 4) {
                            byte[] bArrA0Q = C14O.A0Q(bArr, 0, 2);
                            byte[] bArrA0Q2 = C14O.A0Q(bArr, 2, 4);
                            if (Arrays.equals(bArrA0Q, JJT.A00)) {
                                if (((bArrA0Q2[1] & 255) | ((bArrA0Q2[0] & 255) << 8)) == 1537) {
                                }
                            }
                        }
                    }
                    arrayListA0t.add(obj7);
                }
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                Iterator it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    ManifestDevice manifestDevice = (ManifestDevice) next;
                    try {
                        UUID.fromString(manifestDevice.bleAddress);
                    } catch (IllegalArgumentException unused) {
                        if (!zA03 || (bluetoothAdapterA002 = c42889KPo.A04.A00()) == null || bluetoothAdapterA002.getRemoteDevice(manifestDevice.bleAddress).getBondState() == 12) {
                        }
                    }
                    arrayListA0t2.add(next);
                }
                boolean zA032 = C42889KPo.A03(c42889KPo);
                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                Iterator it2 = arrayListA0t2.iterator();
                while (it2.hasNext()) {
                    ManifestDevice manifestDevice2 = (ManifestDevice) it2.next();
                    Map map = c42889KPo.A0D;
                    if (!map.containsKey(manifestDevice2.publicKey)) {
                        String str6 = manifestDevice2.btcMacAddress;
                        try {
                            try {
                                UUID.fromString(manifestDevice2.bleAddress);
                                name = "Emulator";
                            } catch (IllegalArgumentException unused2) {
                                if (!zA032 || (bluetoothAdapterA00 = c42889KPo.A04.A00()) == null || ((name = bluetoothAdapterA00.getRemoteDevice(str6).getName()) == null && (name = bluetoothAdapterA00.getRemoteDevice(manifestDevice2.bleAddress).getName()) == null)) {
                                    name = "Unknown";
                                }
                            }
                        } catch (IllegalArgumentException unused3) {
                            name = "Unknown";
                            byte[] bArr2 = manifestDevice2.vendorData;
                            length = bArr2.length;
                            if (length == 0) {
                            }
                        }
                        byte[] bArr22 = manifestDevice2.vendorData;
                        length = bArr22.length;
                        if (length == 0) {
                            int i3 = 0;
                            if (length == 4) {
                                byte[] bArrA0Q3 = C14O.A0Q(bArr22, 0, 2);
                                byte[] bArrA0Q4 = C14O.A0Q(bArr22, 2, 4);
                                if (Arrays.equals(bArrA0Q3, JJT.A00)) {
                                    int i4 = (bArrA0Q4[1] & 255) | ((bArrA0Q4[0] & 255) << 8);
                                    if (i4 != 0) {
                                        if (i4 == 770) {
                                            i3 = 770;
                                        } else if (i4 == 1537) {
                                            i3 = 1537;
                                        } else if (i4 == 258) {
                                            i3 = 258;
                                        } else if (i4 == 259) {
                                            i3 = 259;
                                        } else if (i4 == 514) {
                                            i3 = 514;
                                        } else if (i4 != 515) {
                                            switch (i4) {
                                                case 261:
                                                    i3 = 261;
                                                    break;
                                                case 262:
                                                    i3 = 262;
                                                    break;
                                                case 263:
                                                    i3 = 263;
                                                    break;
                                                case 264:
                                                    i3 = 264;
                                                    break;
                                                case 265:
                                                    i3 = 265;
                                                    break;
                                                case 266:
                                                    i3 = 266;
                                                    break;
                                                case 267:
                                                    i3 = 267;
                                                    break;
                                                case 268:
                                                    i3 = 268;
                                                    break;
                                            }
                                        } else {
                                            i3 = 515;
                                        }
                                    }
                                }
                            }
                            byte[] bArr3 = manifestDevice2.stableId;
                            try {
                                UUID.fromString(manifestDevice2.bleAddress);
                                Context context = c42889KPo.A02;
                                String str7 = manifestDevice2.bleAddress;
                                PublicKey publicKey = manifestDevice2.publicKey;
                                C41798Jnl c41798Jnl = c42889KPo.A09;
                                IFF iff = new IFF(name, c41798Jnl.A05(publicKey), bArr3, i3);
                                C40989JaJ c40989JaJ = c42889KPo.A08;
                                InterfaceC12030Wt interfaceC12030WtA00 = c40989JaJ.A00(manifestDevice2.bleAddress);
                                InterfaceC12030Wt interfaceC12030WtA01 = c40989JaJ.A01(manifestDevice2.bleAddress);
                                C43081up c43081upA02 = AbstractC42831uN.A02(c42889KPo.A0E);
                                C40530JHx c40530JHx = c42889KPo.A07;
                                InterfaceC44499Kxg interfaceC44499Kxg = c42889KPo.A06;
                                C40526JHt c40526JHt = c42889KPo.A03;
                                JX7 jx7 = new JX7();
                                JY5 jy5 = new JY5();
                                c41877Jqx = c42889KPo.A05;
                                Map map2 = JJU.A00;
                                Integer numValueOf = Integer.valueOf(i3);
                                Object objA00 = map2.get(numValueOf);
                                if (objA00 == null) {
                                    objA00 = AbstractC07270Ab.A00(null);
                                    map2.put(numValueOf, objA00);
                                }
                                c42895KPv = new C42894KPu(context, iff, publicKey, c40526JHt, c41877Jqx, interfaceC44499Kxg, c40530JHx, jx7, jy5, c41798Jnl, str7, c43081upA02, interfaceC12030WtA00, interfaceC12030WtA01, (C0WC) objA00);
                            } catch (IllegalArgumentException unused4) {
                                Context context2 = c42889KPo.A02;
                                J70 j70 = c42889KPo.A04;
                                String str8 = manifestDevice2.bleAddress;
                                PublicKey publicKey2 = manifestDevice2.publicKey;
                                C41798Jnl c41798Jnl2 = c42889KPo.A09;
                                IFF iff2 = new IFF(name, c41798Jnl2.A05(publicKey2), bArr3, i3);
                                C40989JaJ c40989JaJ2 = c42889KPo.A08;
                                C0WF c0wf = c40989JaJ2.A02;
                                C0WF c0wf2 = c40989JaJ2.A03;
                                InterfaceC12030Wt interfaceC12030WtA002 = c40989JaJ2.A00(manifestDevice2.bleAddress);
                                InterfaceC12030Wt interfaceC12030WtA012 = c40989JaJ2.A01(manifestDevice2.bleAddress);
                                C43081up c43081upA022 = AbstractC42831uN.A02(c42889KPo.A0E);
                                C43081up c43081upA023 = AbstractC42831uN.A02(c42889KPo.A0F);
                                C40530JHx c40530JHx2 = c42889KPo.A07;
                                InterfaceC44499Kxg interfaceC44499Kxg2 = c42889KPo.A06;
                                C40526JHt c40526JHt2 = c42889KPo.A03;
                                JX7 jx72 = new JX7();
                                JY5 jy52 = new JY5();
                                c41877Jqx = c42889KPo.A05;
                                c42895KPv = new C42895KPv(context2, iff2, publicKey2, c40526JHt2, j70, c41877Jqx, interfaceC44499Kxg2, c40530JHx2, jx72, jy52, c41798Jnl2, c42889KPo.A0A, str6, str8, c43081upA022, c43081upA023, interfaceC12030WtA002, interfaceC12030WtA012, c0wf, c0wf2);
                            }
                            map.put(manifestDevice2.publicKey, c42895KPv);
                            arrayListA0t3.add(c42895KPv);
                            AbstractC42362K4q.A02(c39705ItX3, c42895KPv, "Discovered new device ", "LinkedAppManagerImpl", AnonymousClass001.A0k());
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            IFF iffB02 = c42895KPv.B02();
                            UUID uuid = (UUID) iffB02.A02;
                            int i5 = iffB02.A00;
                            C24750yX.A0G(uuid, 2);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C41877Jqx.A00(EnumC40071Izl.DEVICE_DISCOVERED, c41877Jqx, null, null, uuid, i5, jCurrentTimeMillis);
                        }
                    }
                }
                arrayListA00 = C42889KPo.A00(new BT8(C0RG.A00, "App received a new manifest version, and this device no-longer exists in this version", MobileConfigSessionlessInit.SYNC_UPDATE_WAIT_TIME_MS), c42889KPo, arrayListA0t2);
                StringBuilder sbA0n = AnonymousClass001.A0n("[version=");
                sbA0n.append(manifest.getVersion());
                sbA0n.append(", added=");
                sbA0n.append(arrayListA0t3.size());
                sbA0n.append(", removed=");
                sbA0n.append(arrayListA00.size());
                sbA0n.append("] New list of devices: ");
                c39705ItX3.mo3i("LinkedAppManagerImpl", AnonymousClass001.A0b(c42889KPo.A0D.values(), sbA0n));
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("Notifying that ");
                sbA0k2.append(arrayListA0t3.size());
                AbstractC42362K4q.A02(c39705ItX3, arrayListA0t3, " new devices have been discovered: ", "LinkedAppManagerImpl", sbA0k2);
                Iterator it3 = arrayListA0t3.iterator();
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    Iterator it4 = c42889KPo.A0C.iterator();
                    while (it4.hasNext()) {
                        AbstractC22354AkF.A1Y(next2, (Function2) it4.next(), true);
                    }
                }
                C42889KPo.A02(c42889KPo, arrayListA00);
                return C0Es.A00;
            case 7:
                EnumC39846Ivr enumC39846Ivr = (EnumC39846Ivr) bt8;
                AbstractC42362K4q.A00(enumC39846Ivr).mo1e("LinkedAppManagerImpl", AnonymousClass001.A0Z(enumC39846Ivr, "Manifest file cannot be loaded, changing to CORRUPT_MANIFEST state: ", AnonymousClass001.A0k()));
                switch (enumC39846Ivr.ordinal()) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        C42889KPo.A01((C42889KPo) this.A00, EnumC39838Ivj.A03);
                        break;
                    default:
                        throw C18N.A16();
                }
                return C0Es.A00;
            case 8:
                Manifest manifest2 = (Manifest) bt8;
                C24750yX.A0G(manifest2, 0);
                List devicesList2 = manifest2.getDevicesList();
                c42889KPo = (C42889KPo) this.A00;
                ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                for (Object obj8 : devicesList2) {
                    ManifestDevice manifestDevice3 = (ManifestDevice) obj8;
                    try {
                        UUID.fromString(manifestDevice3.bleAddress);
                    } catch (IllegalArgumentException unused5) {
                        BluetoothAdapter bluetoothAdapterA003 = c42889KPo.A04.A00();
                        if (bluetoothAdapterA003 == null || bluetoothAdapterA003.getRemoteDevice(manifestDevice3.bleAddress).getBondState() == 12) {
                        }
                    }
                    arrayListA0t4.add(obj8);
                }
                arrayListA00 = C42889KPo.A00(new BT8(C0RG.A00, "Device was unbonded from the Android OS Settings", 3002), c42889KPo, arrayListA0t4);
                C42889KPo.A02(c42889KPo, arrayListA00);
                return C0Es.A00;
            case 9:
            case 10:
                byte[] bArr4 = (byte[]) bt8;
                C24750yX.A0G(bArr4, 0);
                C42889KPo c42889KPo3 = (C42889KPo) this.A00;
                C39705ItX c39705ItX4 = C39705ItX.A00;
                int length3 = bArr4.length;
                c39705ItX4.mo3i("LinkedAppManagerImpl", AbstractC10760Rg.A0i("[sizeInBytes=", "] Manifest file changed", length3));
                synchronized (c42889KPo3.A0B) {
                    if (length3 == 0) {
                        c39705ItX4.mo3i("LinkedAppManagerImpl", "Manifest file is empty, changing to UNREGISTERED state");
                        C42889KPo.A01(c42889KPo3, EnumC39838Ivj.A08);
                        C42889KPo.A02(c42889KPo3, C42889KPo.A00(new BT8(C0RG.A00, "App is unregistered from ACDC, so all devices are removed.", 3001), c42889KPo3, C17700kr.A00));
                    } else {
                        Result resultA023 = c42889KPo3.A09.A02();
                        Result.A00(resultA023, c42889KPo3, 6);
                        resultA023.A05(new C43768Kkq(c42889KPo3, 7));
                    }
                }
                return C0Es.A00;
            case 11:
                C79433mZ c79433mZ = (C79433mZ) bt8;
                C24750yX.A0G(c79433mZ, 0);
                ((ConstellationAuthentication) this.A00).onError(c79433mZ);
                return C0Es.A00;
            case 12:
                constellationAuthentication = (ConstellationAuthentication) this.A00;
                constellationAuthentication.sendEnableTrust(constellationAuthentication.getChannel());
                return C0Es.A00;
            case 13:
                C39705ItX c39705ItX5 = C39705ItX.A00;
                StringBuilder sbA0w3 = AbstractC36438HSt.A0w();
                constellationAuthentication = (ConstellationAuthentication) this.A00;
                AbstractC36435HSq.A1W(constellationAuthentication, sbA0w3);
                AbstractC42362K4q.A08(c39705ItX5, "] Successfully re-registered app upon manifest load devices failed due to key missing", sbA0w3);
                constellationAuthentication.sendEnableTrust(constellationAuthentication.getChannel());
                return C0Es.A00;
            case 14:
                c39705ItX = C39705ItX.A00;
                sbA0w = AbstractC36438HSt.A0w();
                AbstractC36435HSq.A1W((ConstellationAuthentication) this.A00, sbA0w);
                str = "] Successfully unregistered app upon invalid manifest error from peer";
                AbstractC42362K4q.A08(c39705ItX, str, sbA0w);
                return C0Es.A00;
            case 15:
                c39705ItXA00 = AbstractC42362K4q.A00(bt8);
                sbA0w2 = AbstractC36438HSt.A0w();
                AbstractC36435HSq.A1W((ConstellationAuthentication) this.A00, sbA0w2);
                str2 = "] Failed to unregister app upon invalid manifest error from peer: ";
                c39705ItXA00.mo1e(ConstellationAuthentication.TAG, AnonymousClass001.A0Z(bt8, str2, sbA0w2));
                return C0Es.A00;
            case 16:
                resultA02 = AbstractC36437HSs.A0q(bt8);
                obj4 = this.A00;
                Result.A00(resultA02, obj4, 14);
                i = 15;
                c43768Kkq = new C43768Kkq(obj4, i);
                resultA02.A05(c43768Kkq);
                return C0Es.A00;
            case 17:
                c39705ItX = C39705ItX.A00;
                sbA0w = AbstractC36438HSt.A0w();
                AbstractC36435HSq.A1W((ConstellationAuthentication) this.A00, sbA0w);
                str = "] Successfully unregistered app upon invalid peer error from peer";
                AbstractC42362K4q.A08(c39705ItX, str, sbA0w);
                return C0Es.A00;
            case 18:
                c39705ItXA00 = AbstractC42362K4q.A00(bt8);
                sbA0w2 = AbstractC36438HSt.A0w();
                AbstractC36435HSq.A1W((ConstellationAuthentication) this.A00, sbA0w2);
                str2 = "] Failed to unregister app upon invalid peer error from peer: ";
                c39705ItXA00.mo1e(ConstellationAuthentication.TAG, AnonymousClass001.A0Z(bt8, str2, sbA0w2));
                return C0Es.A00;
            case 19:
                resultA02 = AbstractC36437HSs.A0q(bt8);
                obj4 = this.A00;
                Result.A00(resultA02, obj4, 17);
                i = 18;
                c43768Kkq = new C43768Kkq(obj4, i);
                resultA02.A05(c43768Kkq);
                return C0Es.A00;
            case 20:
                EnumC39846Ivr enumC39846Ivr2 = (EnumC39846Ivr) bt8;
                C39705ItX c39705ItXA003 = AbstractC42362K4q.A00(enumC39846Ivr2);
                StringBuilder sbA0w4 = AbstractC36438HSt.A0w();
                ConstellationAuthentication constellationAuthentication2 = (ConstellationAuthentication) this.A00;
                AbstractC36435HSq.A1W(constellationAuthentication2, sbA0w4);
                c39705ItXA003.mo1e(ConstellationAuthentication.TAG, AnonymousClass001.A0Z(enumC39846Ivr2, "] Manifest file cannot be loaded: ", sbA0w4));
                switch (enumC39846Ivr2.ordinal()) {
                    case 0:
                        str3 = "ACDC failed to construct an EnableTrust message for the wearable during authentication\nsince the manifest could not be properly loaded from disk. This is because the public\nauthority key is missing on disk. This can occur if the app's disk space was cleared\nor this app did not register properly.";
                        num = C0RG.A01;
                        i2 = SnAppManagerProtos.SNAPP_STOP_RESPONSE_MSGTYPE;
                        break;
                    case 1:
                        str3 = "ACDC failed to construct an EnableTrust message for the wearable during authentication\nsince the manifest's data could not be verified due to an invalid format.";
                        num = C0RG.A01;
                        i2 = 2004;
                        break;
                    case 2:
                        str3 = "ACDC failed to construct an EnableTrust message for the wearable during authentication\nsince the manifest's data could not be verified. This is because the manifest's content\ndoes not match the manifest's signature when verifying with this app's public key.";
                        num = C0RG.A01;
                        i2 = 2005;
                        break;
                    case 3:
                        str3 = "ACDC failed to construct an EnableTrust message for the wearable during authentication\nsince the manifest's data could not be verified due to a missing key error. This should\nnever happen.";
                        num = C0RG.A01;
                        i2 = 2006;
                        break;
                    case 4:
                        str3 = "ACDC failed to construct an EnableTrust message for the wearable during authentication \nsince the manifest's data could not be verified due to an invalid key error. This should\nnever happen.";
                        num = C0RG.A01;
                        i2 = 2007;
                        break;
                    case 5:
                        str3 = "ACDC failed to construct an EnableTrust message for the wearable during authentication \nsince the manifest's data could not be verified due to an insufficient access error.\nThis should never happen.";
                        num = C0RG.A01;
                        i2 = 2008;
                        break;
                    case 6:
                        str3 = "ACDC failed to construct an EnableTrust message for the wearable during authentication \nsince the manifest's data could not be verified due to an unknown error.";
                        num = C0RG.A01;
                        i2 = 2009;
                        break;
                    case 7:
                        str3 = "ACDC failed to construct an EnableTrust message for the wearable during authentication\nsince the manifest could not be properly loaded from disk. This was because the app's\nprivate key is missing on disk. This can occur if the app's disk space was cleared\nor this app did not register properly.";
                        num = C0RG.A01;
                        i2 = 2010;
                        break;
                    case 8:
                        str3 = "ACDC failed to construct an EnableTrust message for the wearable during authentication\nsince the manifest's devices section could not be loaded properly due to an invalid format.";
                        num = C0RG.A01;
                        i2 = 2011;
                        break;
                    case 9:
                        str3 = "ACDC failed to construct an EnableTrust message for the wearable during authentication\nsince the manifest's devices section could not be loaded properly due to an invalid signature.\nThis should never happen.";
                        num = C0RG.A01;
                        i2 = 2012;
                        break;
                    case 10:
                        str3 = "ACDC failed to construct an EnableTrust message for the wearable during authentication\nsince the manifest's devices section could not be loaded properly since this\napp cannot be found in the manifest using it's private key.";
                        num = C0RG.A01;
                        i2 = 2013;
                        break;
                    case 11:
                        str3 = "ACDC failed to construct an EnableTrust message for the wearable during authentication\nsince the manifest's devices section could not be loaded properly since this\napp's private key cannot decrypt the devices section. ";
                        num = C0RG.A01;
                        i2 = 2014;
                        break;
                    case 12:
                        str3 = "ACDC failed to construct an EnableTrust message for the wearable during authentication\nsince the manifest's devices section could not be loaded properly due to an\ninsufficient access error. This should never happen when loading devices. ";
                        num = C0RG.A01;
                        i2 = 2015;
                        break;
                    case 13:
                        str3 = "ACDC failed to construct an EnableTrust message for the wearable during authentication\nsince the manifest's devices section could not be loaded properly due to an\nunknown error. ";
                        num = C0RG.A01;
                        i2 = 2016;
                        break;
                    default:
                        throw C18N.A16();
                }
                bt8 = new BT8(num, str3, i2);
                function1 = constellationAuthentication2.onTrustEnabledCallback;
                resultA022 = AbstractC42006Jte.A01(bt8);
                function1.invoke(resultA022);
                return C0Es.A00;
            case 21:
                C39705ItX c39705ItXA004 = AbstractC42362K4q.A00(bt8);
                StringBuilder sbA0w5 = AbstractC36438HSt.A0w();
                AbstractC36435HSq.A1W((ConstellationAuthentication) this.A00, sbA0w5);
                c39705ItXA004.mo1e(ConstellationAuthentication.TAG, AnonymousClass001.A0Z(bt8, "] handleEnableTrustReceived(): Failed to load existing manifest from disk, so request it from peer: ", sbA0w5));
                return AbstractC42006Jte.A01(EnumC39893Iwc.A06);
            case 22:
            case 25:
            case 26:
            case 29:
                C194999Ho c194999Ho = (C194999Ho) bt8;
                C24750yX.A0G(c194999Ho, 0);
                obj2 = c194999Ho.A02;
                obj3 = ((C194999Ho) this.A00).A02;
                return Boolean.valueOf(C24750yX.areEqual(obj2, obj3));
            case 23:
            case 24:
            case 27:
            case 28:
                ((C0BN) this.A00).element = true;
                return C0Es.A00;
            case 30:
                C03R c03r = (C03R) bt8;
                C24750yX.A0G(c03r, 0);
                btq = (BTQ) c03r.first;
                C42893KPs c42893KPs = (C42893KPs) this.A00;
                c0wc = c42893KPs.A0K;
                c48m = c42893KPs.A0X;
                C42893KPs.A01(btq, c0wc, c48m);
                return C0Es.A00;
            case 31:
            case 32:
                C03R c03r2 = (C03R) bt8;
                C24750yX.A0G(c03r2, 0);
                btq = (BTQ) c03r2.first;
                C42893KPs c42893KPs2 = (C42893KPs) this.A00;
                c0wc = c42893KPs2.A0S;
                c48m = c42893KPs2.A0Y;
                C42893KPs.A01(btq, c0wc, c48m);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                AbstractC42362K4q.A03(AbstractC42362K4q.A00(bt8), bt8, "Switch event: ", ((C42893KPs) this.A00).A08, AnonymousClass001.A0k());
                return C0Es.A00;
            case 34:
                IBinder iBinder = (IBinder) bt8;
                if (iBinder != null) {
                    iBinder.linkToDeath(((J67) this.A00).A01, 0);
                }
                ACDCService aCDCServiceA00 = ACDCService.Stub.A00(iBinder);
                C24750yX.A0C(aCDCServiceA00);
                return aCDCServiceA00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                BtcLeaseResponseSuccess btcLeaseResponseSuccess = (BtcLeaseResponseSuccess) bt8;
                c39705ItXA002 = AbstractC42362K4q.A00(btcLeaseResponseSuccess);
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("createMwaBtcLinkLease: btcLeaseResponse=");
                sbA0k.append(btcLeaseResponseSuccess.leaseId);
                obj5 = btcLeaseResponseSuccess;
                c39705ItXA002.mo3i("MwaLinkLeaseClient", sbA0k.toString());
                function1 = (Function1) this.A00;
                obj6 = obj5;
                resultA022 = AbstractC42006Jte.A02(obj6);
                function1.invoke(resultA022);
                return C0Es.A00;
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case 45:
            default:
                C24750yX.A0G(bt8, 0);
                function1 = (Function1) this.A00;
                resultA022 = AbstractC42006Jte.A01(bt8);
                function1.invoke(resultA022);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                resultA02 = AbstractC36437HSs.A0q(bt8);
                obj4 = this.A00;
                Result.A00(resultA02, obj4, 35);
                i = 36;
                c43768Kkq = new C43768Kkq(obj4, i);
                resultA02.A05(c43768Kkq);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                WiFiLeaseResponse wiFiLeaseResponse = (WiFiLeaseResponse) bt8;
                c39705ItXA002 = AbstractC42362K4q.A00(wiFiLeaseResponse);
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("createMwaWiFiDirectLinkLease: wiFiLeaseResponse=");
                sbA0k.append(wiFiLeaseResponse.peerPort);
                obj5 = wiFiLeaseResponse;
                c39705ItXA002.mo3i("MwaLinkLeaseClient", sbA0k.toString());
                function1 = (Function1) this.A00;
                obj6 = obj5;
                resultA022 = AbstractC42006Jte.A02(obj6);
                function1.invoke(resultA022);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                resultA02 = AbstractC36437HSs.A0q(bt8);
                obj4 = this.A00;
                Result.A00(resultA02, obj4, 38);
                i = 39;
                c43768Kkq = new C43768Kkq(obj4, i);
                resultA02.A05(c43768Kkq);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                c39705ItX2 = C39705ItX.A00;
                str4 = "MwaLinkLeaseClient";
                str5 = "disposeBtcLinkLeaseInMwa: success";
                c39705ItX2.mo3i(str4, str5);
                function1 = (Function1) this.A00;
                obj6 = C0Es.A00;
                resultA022 = AbstractC42006Jte.A02(obj6);
                function1.invoke(resultA022);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                resultA02 = AbstractC36437HSs.A0q(bt8);
                obj4 = this.A00;
                Result.A00(resultA02, obj4, 41);
                i = 42;
                c43768Kkq = new C43768Kkq(obj4, i);
                resultA02.A05(c43768Kkq);
                return C0Es.A00;
            case 44:
                c39705ItX2 = C39705ItX.A00;
                str4 = "MwaLinkLeaseClient";
                str5 = "disposeWiFiDirectLinkLeaseInMwa: success";
                c39705ItX2.mo3i(str4, str5);
                function1 = (Function1) this.A00;
                obj6 = C0Es.A00;
                resultA022 = AbstractC42006Jte.A02(obj6);
                function1.invoke(resultA022);
                return C0Es.A00;
            case 46:
                resultA02 = AbstractC36437HSs.A0q(bt8);
                obj4 = this.A00;
                Result.A00(resultA02, obj4, 44);
                i = 45;
                c43768Kkq = new C43768Kkq(obj4, i);
                resultA02.A05(c43768Kkq);
                return C0Es.A00;
            case 47:
                return AbstractC42006Jte.A02(this.A00);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C24750yX.A0G(bt8, 0);
                ((InterfaceC44567Kyn) this.A00).close();
                return AbstractC42006Jte.A01(bt8);
            case 49:
                C03R c03r3 = (C03R) bt8;
                C24750yX.A0G(c03r3, 0);
                return AbstractC42006Jte.A02(new C0MK(this.A00, Integer.valueOf(AbstractC22357AkI.A04(c03r3)), c03r3.second));
        }
    }
}
