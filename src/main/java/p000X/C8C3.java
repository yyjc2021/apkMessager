package p000X;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.telephony.PhoneStateListener;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import org.json.JSONException;

/* renamed from: X.8C3, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8C3 extends AbstractC190368xq {
    public PhoneStateListener A00;
    public Integer A01;
    public Future A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public final Handler A06;
    public final C8C1 A07;
    public final AbstractC201729hk A08;
    public final C0K4 A09;
    public final InterfaceC09530Lf A0A;
    public volatile boolean A0B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8C3(Context context, AudioManager audioManager, C174278Bu c174278Bu, C8C1 c8c1, AbstractC201729hk abstractC201729hk, InterfaceC22175Ah3 interfaceC22175Ah3, InterfaceC22218Ahv interfaceC22218Ahv, C174328Bz c174328Bz, C174248Br c174248Br, ExecutorService executorService, InterfaceC09530Lf interfaceC09530Lf) {
        super(context, audioManager, c174278Bu, abstractC201729hk, interfaceC22175Ah3, interfaceC22218Ahv, c174328Bz, c174248Br, executorService);
        C24750yX.A0G(context, 1);
        C24750yX.A0G(c174248Br, 2);
        C24750yX.A0G(audioManager, 3);
        C24750yX.A0G(c8c1, 4);
        C24750yX.A0G(interfaceC22218Ahv, 5);
        C24750yX.A0G(interfaceC09530Lf, 11);
        this.A07 = c8c1;
        this.A08 = abstractC201729hk;
        this.A0A = interfaceC09530Lf;
        this.A06 = new Handler(Looper.getMainLooper());
        this.A09 = AnonymousClass016.A00(C0RG.A0C, new C186638qM(context, 32));
    }

    public static void A00(C8C3 c8c3) {
        C8C9 c8c9;
        C176488Lz c176488LzA01;
        C8C9 c8c92 = c8c3.aomCurrentAudioOutput;
        AbstractC201729hk abstractC201729hk = c8c3.A08;
        if (abstractC201729hk.A03()) {
            ((AbstractC190368xq) c8c3).A07.DLT("RtcAudioOutputManager", "WARP Audio enabled, defaulting to earpiece", new Object[0]);
            c8c9 = C8C9.A03;
        } else {
            C8C1 c8c1 = c8c3.A07;
            C174298Bw c174298Bw = c8c1.A06;
            int i = c174298Bw.A00;
            c8c9 = (i == 1 || i == 2 || (c174298Bw.A07.A04() && c8c1.A02)) ? C8C9.A02 : c8c3.A0B ? C8C9.A05 : c8c3.aomIsHeadsetAttached ? C8C9.A04 : C8C9.A03;
        }
        c8c3.aomCurrentAudioOutput = c8c9;
        if (c8c92 != c8c3.aomCurrentAudioOutput) {
            StringBuilder sb = new StringBuilder();
            sb.append("determineAndSetCurrentAudioOutput from ");
            sb.append(c8c92);
            sb.append(" to ");
            sb.append(c8c3.aomCurrentAudioOutput);
            String string = sb.toString();
            ((AbstractC190368xq) c8c3).A07.AMZ("RtcAudioOutputManager", string, new Object[0]);
            c8c3.audioManagerQplLogger.Bin("current_audio_output_changed", string);
            C174278Bu c174278Bu = ((AbstractC190368xq) c8c3).A05;
            if (c174278Bu != null && (c176488LzA01 = c174278Bu.A01()) != null) {
                c176488LzA01.A00(string);
            }
            if (abstractC201729hk instanceof C174238Bq) {
                AbstractC165637oT.A12(C18P.A0H());
                if (C18N.A1X(C1CO.A08(), 36324312243983848L)) {
                    c8c3.AES(c8c3.aomCurrentAudioOutput);
                }
            }
            c8c3.A04();
        }
    }

    public static final void A01(final C8C3 c8c3, final int i, final boolean z) {
        ExecutorService executorService;
        Runnable runnable = new Runnable() { // from class: X.8NK
            public static final String __redex_internal_original_name = "RtcAudioOutputManagerImpl$safeSetMode$$inlined$Runnable$1";

            @Override // java.lang.Runnable
            public final void run() {
                C8C3 c8c32;
                C176488Lz c176488LzA01;
                Integer num;
                try {
                    c8c32 = this.A01;
                    InterfaceC22218Ahv interfaceC22218Ahv = ((AbstractC190368xq) c8c32).A07;
                    int i2 = i;
                    Integer numValueOf = Integer.valueOf(i2);
                    interfaceC22218Ahv.AMZ("RtcAudioOutputManager", "safeSetMode to %d", numValueOf);
                    AudioManager audioManager = ((AbstractC190368xq) c8c32).A04;
                    int mode = audioManager.getMode();
                    if (i2 != mode || (num = c8c32.A01) == null || i2 != num.intValue()) {
                        audioManager.setMode(i2);
                        c8c32.A01 = numValueOf;
                        c8c32.audioManagerQplLogger.Bin("set_audio_mode", String.valueOf(i2));
                        C174278Bu c174278Bu = ((AbstractC190368xq) c8c32).A05;
                        if (c174278Bu != null && (c176488LzA01 = c174278Bu.A01()) != null) {
                            c176488LzA01.A00(AbstractC10760Rg.A0V("set_audio_mode to ", i2));
                        }
                        if (c8c32.aomSavedAudioMode == -2) {
                            c8c32.aomSavedAudioMode = mode;
                        }
                    }
                } catch (Exception e) {
                    c8c32 = this.A01;
                    ((AbstractC190368xq) c8c32).A07.AS7("RtcAudioOutputManager", "Failed to set audio mode", e, new Object[0]);
                }
                if (z) {
                    c8c32.aomSavedAudioMode = -2;
                }
            }
        };
        AbstractC201729hk abstractC201729hk = c8c3.A08;
        if (!(abstractC201729hk instanceof C174238Bq) || (executorService = (ExecutorService) C273418w.A0D(((C174238Bq) abstractC201729hk).A00)) == null) {
            runnable.run();
        } else {
            executorService.execute(runnable);
        }
    }

    public void A08() {
        A00(this);
        C8C6.A03(this.audioRecordMonitor, "recording_config_on_updating_audio_output", null);
        A07(this.aomCurrentAudioOutput);
    }

    @Override // p000X.InterfaceC186898qn
    public boolean AES(C8C9 c8c9) {
        int i;
        C176488Lz c176488LzA01;
        C176488Lz c176488LzA012;
        C24750yX.A0G(c8c9, 0);
        super.A07.AMZ("RtcAudioOutputManager", "changeAudio to %s", c8c9);
        this.audioManagerQplLogger.Bin("change_audio", String.valueOf(c8c9));
        C174278Bu c174278Bu = super.A05;
        if (c174278Bu != null && (c176488LzA012 = c174278Bu.A01()) != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("change_audio: ");
            sb.append(c8c9);
            String string = sb.toString();
            C24750yX.A0G(string, 0);
            c176488LzA012.A00.A00.markerPoint(887567994, AbstractC10760Rg.A0Z(string, "_start"));
        }
        int iOrdinal = this.aomAudioModeState.ordinal();
        int i2 = 1;
        if (iOrdinal != 1) {
            if (iOrdinal != 2 && iOrdinal != 0) {
                throw new IllegalStateException();
            }
            i2 = 3;
        }
        A01(this, i2, false);
        int iOrdinal2 = c8c9.ordinal();
        if (iOrdinal2 != 2) {
            if (iOrdinal2 != 0) {
                if (iOrdinal2 == 1) {
                    C8C1 c8c1 = this.A07;
                    int i3 = c8c1.A06.A00;
                    if (i3 == 1 || i3 == 2) {
                        C8C1.A01(c8c1, true);
                    }
                    super.A08.A02(true);
                    this.A0B = true;
                } else if (iOrdinal2 != 3) {
                    throw C18N.A16();
                }
            } else if (!this.aomIsHeadsetAttached && this.aomDisableEarpieceMode) {
                return false;
            }
            C8C1 c8c12 = this.A07;
            int i4 = c8c12.A06.A00;
            if (i4 == 1 || i4 == 2) {
                C8C1.A01(c8c12, true);
            }
            super.A08.A02(false);
            this.A0B = false;
        } else {
            C8C1 c8c13 = this.A07;
            C174298Bw c174298Bw = c8c13.A06;
            if (c174298Bw.A05() && (i = c174298Bw.A00) != 1 && i != 2) {
                C8C1.A00(c8c13);
            }
        }
        Thread threadCurrentThread = Thread.currentThread();
        Handler handler = this.A06;
        if (C24750yX.areEqual(threadCurrentThread, handler.getLooper().getThread())) {
            A08();
        } else {
            handler.post(new RunnableC21532AQi(this));
        }
        if (c174278Bu != null && (c176488LzA01 = c174278Bu.A01()) != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("change_audio: ");
            sb2.append(c8c9);
            String string2 = sb2.toString();
            C24750yX.A0G(string2, 0);
            c176488LzA01.A00.A00.markerPoint(887567994, AbstractC10760Rg.A0Z(string2, "_end"));
        }
        return true;
    }

    @Override // p000X.InterfaceC186898qn
    public void AF7(boolean z, boolean z2) {
        int i;
        C176488Lz c176488LzA01;
        C174278Bu c174278Bu = super.A05;
        if (c174278Bu != null && (c176488LzA01 = c174278Bu.A01()) != null) {
            c176488LzA01.A00("clean_audio_states");
        }
        Future future = this.A02;
        if (future != null) {
            future.cancel(false);
        }
        this.A02 = null;
        this.A07.A06.A02();
        if (z2) {
            setMicrophoneMute(false);
            super.A08.A02(false);
        }
        if (z && (i = this.aomSavedAudioMode) != -2) {
            A01(this, i, true);
        }
        A07(null);
        if (this.A00 != null && this.A03) {
            this.A03 = false;
            this.A06.post(new RunnableC21533AQj(this));
        }
        BroadcastReceiver broadcastReceiver = super.A00;
        if (broadcastReceiver != null) {
            super.A03.unregisterReceiver(broadcastReceiver);
            super.A00 = null;
        }
        super.A08.A01(super.A03);
    }

    @Override // p000X.InterfaceC186898qn
    public C23951BSo Afw() {
        List<BluetoothDevice> connectedDevices;
        BluetoothDevice bluetoothDevice;
        BluetoothHeadset bluetoothHeadset = this.A07.A06.A01;
        if (bluetoothHeadset == null || (connectedDevices = bluetoothHeadset.getConnectedDevices()) == null || (bluetoothDevice = (BluetoothDevice) AbstractC12100Xa.A0V(connectedDevices)) == null) {
            return null;
        }
        return new C23951BSo(bluetoothDevice.getAddress(), bluetoothDevice.getName(), bluetoothDevice.getBluetoothClass().toString(), String.valueOf(bluetoothDevice.getType()), 7);
    }

    @Override // p000X.InterfaceC186898qn
    public C8C9 AhZ() {
        return this.aomCurrentAudioOutput;
    }

    @Override // p000X.InterfaceC186898qn
    public boolean BVh() {
        return this.A07.A06.A05();
    }

    @Override // p000X.InterfaceC186898qn
    public boolean BWC() {
        return this.aomCurrentAudioOutput == C8C9.A02;
    }

    @Override // p000X.InterfaceC186898qn
    public boolean BWD() {
        return this.aomCurrentAudioOutput == C8C9.A03;
    }

    @Override // p000X.InterfaceC186898qn
    public boolean BWE() {
        return this.aomCurrentAudioOutput == C8C9.A05;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    @Override // p000X.AbstractC190368xq, p000X.InterfaceC186898qn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C9E(boolean z) throws JSONException {
        boolean z2;
        C176488Lz c176488LzA01;
        super.C9E(z);
        C174278Bu c174278Bu = super.A05;
        if (c174278Bu != null && (c176488LzA01 = c174278Bu.A01()) != null) {
            c176488LzA01.A00("setup_bluetooth");
        }
        Context context = super.A03;
        if (!C5VI.A01(context)) {
            if (this.A03) {
                super.A07.AS6("RtcAudioOutputManager", "Missed unregistering PhoneStateListener.", C18N.A1Z());
            } else {
                this.A03 = true;
                this.A06.post(new Runnable() { // from class: X.8NG
                    public static final String __redex_internal_original_name = "RtcAudioOutputManagerImpl$setupTelephonyManagerForBluetooth$$inlined$Runnable$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            C8C3 c8c3 = this.A00;
                            C56952gp c56952gp = (C56952gp) c8c3.A09.getValue();
                            if (c56952gp != null) {
                                PhoneStateListener c191498zt = c8c3.A00;
                                if (c191498zt == null) {
                                    c191498zt = new C191498zt(c8c3, 0);
                                    c8c3.A00 = c191498zt;
                                }
                                c56952gp.A09(c191498zt, 32);
                            }
                        } catch (IllegalStateException e) {
                            throw e;
                        }
                    }
                });
            }
        }
        C8C1 c8c1 = this.A07;
        c8c1.A01 = new C8NH(this);
        c8c1.A06.A03(c8c1.A05);
        C174328Bz c174328Bz = super.A08;
        c174328Bz.A00(context);
        if (this.aomDisableEarpieceMode) {
            z2 = this.aomIsHeadsetAttached ? false : true;
        }
        this.A0B = z2;
        c174328Bz.A02(this.A0B);
        A08();
        A06();
        A05();
        A04();
    }

    @Override // p000X.InterfaceC186898qn
    public void DGC() {
        ExecutorService executorService;
        Runnable runnable = new Runnable() { // from class: X.8CT
            public static final String __redex_internal_original_name = "RtcAudioOutputManagerImpl$turnOnVideoSpeakerphone$$inlined$Runnable$1";

            @Override // java.lang.Runnable
            public final void run() {
                C176488Lz c176488LzA01;
                C8C3 c8c3 = this.A00;
                C174278Bu c174278Bu = ((AbstractC190368xq) c8c3).A05;
                if (c174278Bu != null && (c176488LzA01 = c174278Bu.A01()) != null) {
                    c176488LzA01.A00("turn_on_video_speakerphone");
                }
                if (!c8c3.BWE() && !c8c3.BWC() && !c8c3.aomIsHeadsetAttached) {
                    c8c3.AES(C8C9.A05);
                }
                c8c3.aomShouldSpeakerOnHeadsetUnplug = true;
            }
        };
        AbstractC201729hk abstractC201729hk = this.A08;
        if (abstractC201729hk instanceof C174238Bq) {
            C174238Bq c174238Bq = (C174238Bq) abstractC201729hk;
            AbstractC165637oT.A12(C18P.A0H());
            if (C18N.A1X(C1CO.A08(), 36323406005686469L) && (executorService = (ExecutorService) C273418w.A0D(c174238Bq.A01)) != null) {
                Future future = this.A02;
                if (future != null) {
                    future.cancel(false);
                }
                this.A02 = null;
                this.A02 = executorService.submit(runnable);
                return;
            }
        }
        runnable.run();
    }

    @Override // p000X.AbstractC190368xq, p000X.InterfaceC186898qn
    public void reset() {
        C176488Lz c176488LzA01;
        C176488Lz c176488LzA012;
        C174278Bu c174278Bu = super.A05;
        if (c174278Bu != null && (c176488LzA012 = c174278Bu.A01()) != null) {
            c176488LzA012.A00("reset");
        }
        super.reset();
        this.A0B = false;
        if (c174278Bu == null || (c176488LzA01 = c174278Bu.A01()) == null) {
            return;
        }
        c176488LzA01.A00("finish_audio_route_self_healer");
    }
}
