package p000X;

import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.OutcomeReceiver;
import android.telecom.CallAudioState;
import android.telecom.CallEndpoint;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;

/* renamed from: X.8CL */
/* loaded from: classes5.dex */
public final class C8CL extends AbstractC190368xq {
    public boolean A00;
    public C8C9 A01;
    public final C174298Bw A02;
    public final AbstractC201729hk A03;
    public final C174218Bn A04;
    public final AtomicInteger A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8CL(Context context, AudioManager audioManager, C174278Bu c174278Bu, C174298Bw c174298Bw, AbstractC201729hk abstractC201729hk, InterfaceC22175Ah3 interfaceC22175Ah3, InterfaceC22218Ahv interfaceC22218Ahv, C174328Bz c174328Bz, C174248Br c174248Br, C174218Bn c174218Bn, ExecutorService executorService) {
        super(context, audioManager, c174278Bu, abstractC201729hk, interfaceC22175Ah3, interfaceC22218Ahv, c174328Bz, c174248Br, executorService);
        C24750yX.A0G(context, 1);
        C24750yX.A0G(c174248Br, 3);
        C24750yX.A0G(audioManager, 4);
        C24750yX.A0G(interfaceC22218Ahv, 6);
        C24750yX.A0G(c174218Bn, 8);
        C24750yX.A0G(abstractC201729hk, 11);
        this.A02 = c174298Bw;
        this.A04 = c174218Bn;
        this.A03 = abstractC201729hk;
        this.A05 = new AtomicInteger(1);
    }

    private final CallEndpoint A00(C8C9 c8c9) {
        Object next;
        Iterator it = this.A04.A05().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (A01((CallEndpoint) next) == c8c9) {
                break;
            }
        }
        return (CallEndpoint) next;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x001d, code lost:
    
        if (r2.aomDisableEarpieceMode != false) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C8C9 A01(CallEndpoint callEndpoint) {
        if (callEndpoint != null) {
            int endpointType = callEndpoint.getEndpointType();
            if (Integer.valueOf(endpointType) != null) {
                if (endpointType == 2) {
                    return C8C9.A02;
                }
                if (endpointType != 4) {
                    if (endpointType == 3) {
                        return C8C9.A04;
                    }
                    if (endpointType != 1) {
                    }
                    return C8C9.A03;
                }
                return C8C9.A05;
            }
        }
    }

    private final void A02() {
        C8C9 c8c9AhZ = AhZ();
        InterfaceC22218Ahv interfaceC22218Ahv = this.A07;
        StringBuilder sb = new StringBuilder();
        sb.append("onConnectionServiceAudioRouteUpdate got request to change audio route to: ");
        sb.append(c8c9AhZ);
        sb.append(", current: ");
        sb.append(this.aomCurrentAudioOutput);
        interfaceC22218Ahv.AMZ("ConnectionServiceAudioOutputManagerImpl", sb.toString(), new Object[0]);
        if (this.A03.A03()) {
            interfaceC22218Ahv.AMZ("ConnectionServiceAudioOutputManagerImpl", "onConnectionServiceAudioRouteUpdate Force changing audio output from %s to %s", this.aomCurrentAudioOutput, c8c9AhZ);
            this.A04.A0B(1);
            c8c9AhZ = C8C9.A03;
            A04();
            interfaceC22218Ahv.AMZ("ConnectionServiceAudioOutputManagerImpl", "onConnectionServiceAudioRouteUpdate, trigger changeAudio() to earpiece isExternalAudioEnabled", new Object[0]);
            AES(c8c9AhZ);
        }
        if (c8c9AhZ == C8C9.A05) {
            this.A00 = false;
        }
        if (this.aomCurrentAudioOutput != c8c9AhZ) {
            interfaceC22218Ahv.AMZ("ConnectionServiceAudioOutputManagerImpl", "onCallAudioStateChanged update audio output from %s to %s", this.aomCurrentAudioOutput, c8c9AhZ);
            C24750yX.A0G(c8c9AhZ, 0);
            this.aomCurrentAudioOutput = c8c9AhZ;
            A04();
        }
        interfaceC22218Ahv.AMZ("ConnectionServiceAudioOutputManagerImpl", "updateAudioOutput to %s", this.aomCurrentAudioOutput);
        A07(this.aomCurrentAudioOutput);
    }

    public void A08() {
        if (Build.VERSION.SDK_INT < 34) {
            A02();
        }
    }

    public void A09(CallEndpoint callEndpoint) {
        if (Build.VERSION.SDK_INT >= 34) {
            InterfaceC22218Ahv interfaceC22218Ahv = this.A07;
            StringBuilder sb = new StringBuilder();
            sb.append("onCallEndpointChanged: ");
            sb.append(callEndpoint);
            interfaceC22218Ahv.AMZ("ConnectionServiceAudioOutputManagerImpl", sb.toString(), new Object[0]);
            A02();
            C8C9 c8c9 = this.A01;
            if (c8c9 != null) {
                if (callEndpoint.getEndpointType() == 2 || callEndpoint.getEndpointType() == 3) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Not setting routeRequestedBeforeEndpointsAvailable because initial route is preferred: ");
                    interfaceC22218Ahv.AMZ("ConnectionServiceAudioOutputManagerImpl", AnonymousClass001.A0b(callEndpoint.getEndpointName(), sbA0k), new Object[0]);
                } else {
                    interfaceC22218Ahv.AMZ("ConnectionServiceAudioOutputManagerImpl", AbstractC10760Rg.A0Z("Setting routeRequestedBeforeEndpointsAvailable: ", c8c9.name()), new Object[0]);
                    AES(c8c9);
                }
            }
            this.A01 = null;
        }
    }

    @Override // p000X.InterfaceC186898qn
    public boolean AES(C8C9 c8c9) {
        C174288Bv c174288Bv;
        C174288Bv c174288Bv2;
        InterfaceC22218Ahv interfaceC22218Ahv = this.A07;
        interfaceC22218Ahv.AMZ("ConnectionServiceAudioOutputManagerImpl", "changeAudio to %s", c8c9);
        this.audioManagerQplLogger.Bin("change_audio", String.valueOf(c8c9));
        C174278Bu c174278Bu = super.A05;
        if (c174278Bu != null && (c174288Bv2 = c174278Bu.A01) != null) {
            int i = this.A05.get();
            QuickPerformanceLogger quickPerformanceLogger = c174288Bv2.A00.A00;
            quickPerformanceLogger.markerAnnotate(887563892, i, "failure_reason", "new_route_change_started");
            quickPerformanceLogger.markerEnd(887563892, i, (short) 4);
        }
        final int iIncrementAndGet = this.A05.incrementAndGet();
        if (c174278Bu != null && (c174288Bv = c174278Bu.A01) != null) {
            String string = c8c9.toString();
            QuickPerformanceLogger quickPerformanceLogger2 = c174288Bv.A00.A00;
            quickPerformanceLogger2.markerStart(887563892, iIncrementAndGet, false);
            quickPerformanceLogger2.markerAnnotate(887563892, iIncrementAndGet, "route", string);
        }
        if (Build.VERSION.SDK_INT < 34) {
            C174218Bn c174218Bn = this.A04;
            int iOrdinal = c8c9.ordinal();
            int i2 = 2;
            if (iOrdinal != 2) {
                if (iOrdinal != 0) {
                    i2 = 8;
                    if (iOrdinal != 1) {
                        i2 = 4;
                        if (iOrdinal != 3) {
                            throw C18N.A16();
                        }
                    }
                } else {
                    i2 = 1;
                }
            }
            return c174218Bn.A0B(i2);
        }
        final CallEndpoint callEndpointA00 = A00(c8c9);
        if (callEndpointA00 != null) {
            this.A04.A06(new OutcomeReceiver() { // from class: X.8NB
                @Override // android.os.OutcomeReceiver
                public /* bridge */ /* synthetic */ void onError(Throwable th) {
                    C174288Bv c174288Bv3;
                    C24750yX.A0G(th, 0);
                    C8CL c8cl = this;
                    c8cl.A07.AS6("ConnectionServiceAudioOutputManagerImpl", "Endpoint request failed due to exception", th);
                    C174278Bu c174278Bu2 = ((AbstractC190368xq) c8cl).A05;
                    if (c174278Bu2 != null && (c174288Bv3 = c174278Bu2.A01) != null) {
                        int i3 = iIncrementAndGet;
                        String message = th.getMessage();
                        if (message == null) {
                            message = XplatRemoteAsset.UNKNOWN;
                        }
                        QuickPerformanceLogger quickPerformanceLogger3 = c174288Bv3.A00.A00;
                        quickPerformanceLogger3.markerAnnotate(887563892, i3, "failure_reason", message);
                        quickPerformanceLogger3.markerEnd(887563892, i3, (short) 3);
                    }
                    if (callEndpointA00.getEndpointType() == 4) {
                        c8cl.A00 = false;
                    }
                }

                @Override // android.os.OutcomeReceiver
                public /* bridge */ /* synthetic */ void onResult(Object obj) {
                    C174288Bv c174288Bv3;
                    C8CL c8cl = this;
                    c8cl.A07.AMZ("ConnectionServiceAudioOutputManagerImpl", "Endpoint request successful", new Object[0]);
                    C174278Bu c174278Bu2 = ((AbstractC190368xq) c8cl).A05;
                    if (c174278Bu2 == null || (c174288Bv3 = c174278Bu2.A01) == null) {
                        return;
                    }
                    c174288Bv3.A00.A00.markerEnd(887563892, iIncrementAndGet, (short) 2);
                }
            }, callEndpointA00);
            return true;
        }
        C174218Bn c174218Bn2 = this.A04;
        if (c174218Bn2.A05().isEmpty()) {
            this.A01 = c8c9;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("No matching endpoint found for output: ");
        sb.append(c8c9.name());
        sb.append(" | available endpoints: ");
        sb.append(c174218Bn2.A05());
        interfaceC22218Ahv.AS6("ConnectionServiceAudioOutputManagerImpl", sb.toString(), new Object[0]);
        return false;
    }

    @Override // p000X.InterfaceC186898qn
    public void AF7(boolean z, boolean z2) {
        if (z2) {
            super.A04.setMicrophoneMute(false);
        }
        if (super.A04.isSpeakerphoneOn()) {
            AES(C8C9.A03);
        }
        A07(null);
        BroadcastReceiver broadcastReceiver = super.A00;
        if (broadcastReceiver != null) {
            super.A03.unregisterReceiver(broadcastReceiver);
            super.A00 = null;
        }
    }

    @Override // p000X.InterfaceC186898qn
    public C23951BSo Afw() {
        CallAudioState callAudioState;
        Collection<BluetoothDevice> supportedBluetoothDevices;
        BluetoothDevice bluetoothDevice;
        Object next;
        CharSequence endpointName;
        boolean zA1U = C18O.A1U(Build.VERSION.SDK_INT, 34);
        String string = null;
        C174218Bn c174218Bn = this.A04;
        if (!zA1U) {
            C8CK c8ck = c174218Bn.A03;
            if (c8ck == null) {
                C24750yX.A0O("selfManagedConnectionManager");
                throw C0RU.createAndThrow();
            }
            C8SN c8snA00 = C8CK.A00(c8ck, c174218Bn.A07);
            if (c8snA00 == null || (callAudioState = c8snA00.getCallAudioState()) == null || (supportedBluetoothDevices = callAudioState.getSupportedBluetoothDevices()) == null || (bluetoothDevice = (BluetoothDevice) AbstractC12100Xa.A0O(supportedBluetoothDevices)) == null) {
                return null;
            }
            return new C23951BSo(bluetoothDevice.getAddress(), bluetoothDevice.getName(), bluetoothDevice.getBluetoothClass().toString(), String.valueOf(bluetoothDevice.getType()), 7);
        }
        Iterator it = c174218Bn.A05().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((CallEndpoint) next).getEndpointType() == 2) {
                break;
            }
        }
        CallEndpoint callEndpoint = (CallEndpoint) next;
        if (callEndpoint != null && (endpointName = callEndpoint.getEndpointName()) != null) {
            string = endpointName.toString();
        }
        return new C23951BSo((String) null, string, (String) null, 13, 7);
    }

    @Override // p000X.InterfaceC186898qn
    public C8C9 AhZ() {
        boolean z = Build.VERSION.SDK_INT >= 34;
        C174218Bn c174218Bn = this.A04;
        if (z) {
            return A01(c174218Bn.A04());
        }
        int iA03 = c174218Bn.A03();
        if (iA03 != 1) {
            if (iA03 == 2) {
                return C8C9.A02;
            }
            if (iA03 == 4) {
                return C8C9.A04;
            }
            if (iA03 != 5 && iA03 == 8) {
                return C8C9.A05;
            }
        }
        return C8C9.A03;
    }

    @Override // p000X.InterfaceC186898qn
    public boolean BVh() {
        CallAudioState callAudioState;
        Collection<BluetoothDevice> supportedBluetoothDevices;
        if (this.A03.A03()) {
            this.A07.AMZ("ConnectionServiceAudioOutputManagerImpl", "isBluetoothAvailableAndAllowed false, using WARP external audio", new Object[0]);
        } else {
            boolean z = Build.VERSION.SDK_INT >= 34;
            C174218Bn c174218Bn = this.A04;
            if (z) {
                List listA05 = c174218Bn.A05();
                if ((listA05 instanceof Collection) && listA05.isEmpty()) {
                    return false;
                }
                Iterator it = listA05.iterator();
                while (it.hasNext()) {
                    if (((CallEndpoint) it.next()).getEndpointType() == 2) {
                        return true;
                    }
                }
            } else {
                C8CK c8ck = c174218Bn.A03;
                if (c8ck == null) {
                    C24750yX.A0O("selfManagedConnectionManager");
                    throw C0RU.createAndThrow();
                }
                C8SN c8snA00 = C8CK.A00(c8ck, c174218Bn.A07);
                if (c8snA00 != null && (callAudioState = c8snA00.getCallAudioState()) != null && (supportedBluetoothDevices = callAudioState.getSupportedBluetoothDevices()) != null && (!supportedBluetoothDevices.isEmpty())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC186898qn
    public boolean BWC() {
        int iA03;
        boolean z = Build.VERSION.SDK_INT >= 34;
        C174218Bn c174218Bn = this.A04;
        if (z) {
            CallEndpoint callEndpointA04 = c174218Bn.A04();
            if (callEndpointA04 == null) {
                return false;
            }
            iA03 = callEndpointA04.getEndpointType();
        } else {
            iA03 = c174218Bn.A03();
        }
        return iA03 == 2;
    }

    @Override // p000X.InterfaceC186898qn
    public boolean BWD() {
        int iA03;
        boolean z = Build.VERSION.SDK_INT >= 34;
        C174218Bn c174218Bn = this.A04;
        if (z) {
            CallEndpoint callEndpointA04 = c174218Bn.A04();
            if (callEndpointA04 != null) {
                iA03 = callEndpointA04.getEndpointType();
            }
        }
        iA03 = c174218Bn.A03();
        return iA03 == 1;
    }

    @Override // p000X.InterfaceC186898qn
    public boolean BWE() {
        int iA03;
        int i;
        boolean z = Build.VERSION.SDK_INT >= 34;
        C174218Bn c174218Bn = this.A04;
        if (z) {
            CallEndpoint callEndpointA04 = c174218Bn.A04();
            if (callEndpointA04 == null) {
                return false;
            }
            iA03 = callEndpointA04.getEndpointType();
            i = 4;
        } else {
            iA03 = c174218Bn.A03();
            i = 8;
        }
        return iA03 == i;
    }

    @Override // p000X.AbstractC190368xq, p000X.InterfaceC186898qn
    public void BsZ() throws JSONException {
        this.A07.AMZ("ConnectionServiceAudioOutputManagerImpl", "onCallEnded", C18N.A1Z());
        super.BsZ();
        this.A04.A0E.remove(this);
    }

    @Override // p000X.AbstractC190368xq, p000X.InterfaceC186898qn
    public void C9E(boolean z) throws JSONException {
        InterfaceC22218Ahv interfaceC22218Ahv = this.A07;
        interfaceC22218Ahv.AMZ("ConnectionServiceAudioOutputManagerImpl", "onInitCall", new Object[0]);
        super.C9E(z);
        C174218Bn c174218Bn = this.A04;
        c174218Bn.A09(this);
        if (this.aomDisableEarpieceMode && !this.aomIsHeadsetAttached) {
            if (Build.VERSION.SDK_INT >= 34) {
                this.A01 = C8C9.A05;
            } else {
                c174218Bn.A0B(8);
            }
        }
        C8C9 c8c9AhZ = AhZ();
        C24750yX.A0G(c8c9AhZ, 0);
        this.aomCurrentAudioOutput = c8c9AhZ;
        StringBuilder sb = new StringBuilder();
        sb.append("Current audio output on onInitCall: ");
        sb.append(this.aomCurrentAudioOutput);
        interfaceC22218Ahv.AMZ("ConnectionServiceAudioOutputManagerImpl", sb.toString(), new Object[0]);
        if (this.A03.A03()) {
            interfaceC22218Ahv.AMZ("ConnectionServiceAudioOutputManagerImpl", "Custom audio enabled, forcing audio to earpiece during onInitCall", new Object[0]);
            c174218Bn.A0B(1);
            this.aomCurrentAudioOutput = C8C9.A03;
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Custom audio disabled, using: audio output ");
            sb2.append(this.aomCurrentAudioOutput);
            sb2.append(" at onInitCall");
            interfaceC22218Ahv.AMZ("ConnectionServiceAudioOutputManagerImpl", sb2.toString(), new Object[0]);
        }
        interfaceC22218Ahv.AMZ("ConnectionServiceAudioOutputManagerImpl", "updateAudioOutput to %s", this.aomCurrentAudioOutput);
        A07(this.aomCurrentAudioOutput);
        A06();
        A05();
        A04();
    }

    @Override // p000X.InterfaceC186898qn
    public void DGC() {
        InterfaceC22218Ahv interfaceC22218Ahv = this.A07;
        interfaceC22218Ahv.AMZ("ConnectionServiceAudioOutputManagerImpl", "turnOnVideoSpeakerphone", new Object[0]);
        if (this.A00) {
            interfaceC22218Ahv.AMZ("ConnectionServiceAudioOutputManagerImpl", "Video speakerphone is already turning on", new Object[0]);
        }
        if (!this.A00 && !BWE() && !BWC() && !this.aomIsHeadsetAttached) {
            this.A00 = AES(C8C9.A05);
        }
        this.aomShouldSpeakerOnHeadsetUnplug = true;
    }

    @Override // p000X.AbstractC190368xq, p000X.InterfaceC186898qn
    public void reset() {
        super.reset();
        this.A01 = null;
        this.aomCurrentAudioOutput = C8C9.A03;
        this.A00 = false;
    }
}
