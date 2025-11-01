package p000X;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.facebook.rtc.audiolite.DefaultBluetoothManager$toggleBluetoothHeadset$1;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.8Bw */
/* loaded from: classes5.dex */
public final class C174298Bw {
    public int A00;
    public BluetoothHeadset A01;
    public BroadcastReceiver A02;
    public AudioDeviceCallback A03;
    public boolean A04;
    public BluetoothAdapter A05;
    public final Context A06;
    public final AbstractC201729hk A07;
    public final BluetoothProfile.ServiceListener A08;
    public final BroadcastReceiver A09;
    public final AudioManager A0A;
    public final C174278Bu A0B;
    public final InterfaceC22175Ah3 A0C;
    public final InterfaceC22218Ahv A0D;
    public final C174328Bz A0E;
    public final InterfaceC09530Lf A0F;
    public final C4D0 A0G;
    public volatile C8C2 A0H;

    public C174298Bw(Context context, AudioManager audioManager, C174278Bu c174278Bu, AbstractC201729hk abstractC201729hk, InterfaceC22175Ah3 interfaceC22175Ah3, final InterfaceC22218Ahv interfaceC22218Ahv, InterfaceC09530Lf interfaceC09530Lf) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(audioManager, 2);
        C24750yX.A0G(interfaceC22218Ahv, 3);
        C24750yX.A0G(abstractC201729hk, 5);
        C24750yX.A0G(interfaceC09530Lf, 7);
        this.A06 = context;
        this.A07 = abstractC201729hk;
        this.A0B = c174278Bu;
        this.A0F = interfaceC09530Lf;
        this.A08 = new BluetoothProfile.ServiceListener() { // from class: X.8Bx
            @Override // android.bluetooth.BluetoothProfile.ServiceListener
            public void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
                C24750yX.A0G(bluetoothProfile, 1);
                if (i == 1) {
                    C174298Bw c174298Bw = this.A00;
                    c174298Bw.A01 = (BluetoothHeadset) bluetoothProfile;
                    C8C2 c8c2 = c174298Bw.A0H;
                    if (c8c2 == null) {
                        interfaceC22218Ahv.AS6("DefaultBluetoothManager", "Bluetooth connected but listener is null", C18N.A1Z());
                        return;
                    }
                    C8C1 c8c1 = c8c2.A00;
                    boolean zA05 = c8c1.A06.A05();
                    InterfaceC22218Ahv interfaceC22218Ahv2 = c8c1.A08;
                    if (interfaceC22218Ahv2 != null) {
                        interfaceC22218Ahv2.AMZ("BluetoothConnectionStrategy", AbstractC10760Rg.A1D("onServiceConnected: turning bluetooth on: ", zA05), new Object[0]);
                    }
                    if (zA05) {
                        C8C1.A00(c8c1);
                    }
                    C8NH c8nh = c8c1.A01;
                    if (c8nh == null) {
                        C24750yX.A0O("callback");
                        throw C0RU.createAndThrow();
                    }
                    c8nh.A00.A08();
                }
            }

            @Override // android.bluetooth.BluetoothProfile.ServiceListener
            public void onServiceDisconnected(int i) {
                if (i == 1) {
                    C174298Bw c174298Bw = this.A00;
                    c174298Bw.A01 = null;
                    C8C2 c8c2 = c174298Bw.A0H;
                    if (c8c2 != null) {
                        C8C1 c8c1 = c8c2.A00;
                        InterfaceC22218Ahv interfaceC22218Ahv2 = c8c1.A08;
                        if (interfaceC22218Ahv2 != null) {
                            interfaceC22218Ahv2.AMZ("BluetoothConnectionStrategy", "onServiceDisconnected: turning bluetooth off", C18N.A1Z());
                        }
                        C8C1.A01(c8c1, true);
                        C8NH c8nh = c8c1.A01;
                        if (c8nh == null) {
                            C24750yX.A0O("callback");
                            throw C0RU.createAndThrow();
                        }
                        c8nh.A00.A08();
                    }
                }
            }
        };
        this.A09 = new C191278zQ(this, 0);
        this.A0A = audioManager;
        this.A0D = interfaceC22218Ahv;
        this.A0C = new C174318By(interfaceC22175Ah3);
        this.A0G = AbstractC42831uN.A02(interfaceC09530Lf);
        this.A0E = new C174328Bz(audioManager, null);
    }

    public static final void A00(C174298Bw c174298Bw, boolean z) {
        C176488Lz c176488LzA01;
        C174278Bu c174278Bu = c174298Bw.A0B;
        if (c174278Bu != null && (c176488LzA01 = c174278Bu.A01()) != null) {
            c176488LzA01.A00(AbstractC10760Rg.A1D("toggle_bluetooth_headset: ", z));
        }
        if (!z) {
            AudioManager audioManager = c174298Bw.A0A;
            audioManager.setBluetoothScoOn(false);
            audioManager.stopBluetoothSco();
            return;
        }
        try {
            AudioManager audioManager2 = c174298Bw.A0A;
            audioManager2.startBluetoothSco();
            audioManager2.setBluetoothScoOn(true);
        } catch (NullPointerException e) {
            c174298Bw.A0D.AS7("DefaultBluetoothManager", "AudioManager#startBluetoothSco failed", e, new Object[0]);
            c174298Bw.A04 = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x006d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0071, code lost:
    
        throw r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x002d A[Catch: all -> 0x0068, Merged into TryCatch #1 {all -> 0x006d, all -> 0x0068, blocks: (B:36:0x0007, B:43:0x003e, B:44:0x0045, B:46:0x004b, B:48:0x0058, B:55:0x0069, B:56:0x006c, B:37:0x000c, B:39:0x0012, B:41:0x0028, B:42:0x002d), top: B:61:0x0007 }, TRY_LEAVE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A01(C174298Bw c174298Bw) {
        List<AudioDeviceInfo> listAsList;
        AbstractC12320Yq.A01("DefaultBluetoothManager.isBluetoothEnabledViaAudioManager");
        try {
            AbstractC12320Yq.A01("DefaultBluetoothManager.isBluetoothEnabledViaAudioManager.getDevices");
            if (c174298Bw.A07 instanceof C174238Bq) {
                AbstractC165637oT.A12(C18P.A0H());
                if (C18N.A1X(C1CO.A08(), 36320807550468957L)) {
                    listAsList = c174298Bw.A0E.A01;
                } else {
                    AudioDeviceInfo[] devices = c174298Bw.A0A.getDevices(2);
                    C24750yX.A0C(devices);
                    listAsList = Arrays.asList(devices);
                    C24750yX.A0C(listAsList);
                }
            }
            AbstractC12330Yr.A00();
            for (AudioDeviceInfo audioDeviceInfo : listAsList) {
                if (audioDeviceInfo.getType() == 7 || audioDeviceInfo.getType() == 8) {
                    return true;
                }
            }
            return false;
        } finally {
        }
    }

    public void A02() {
        BluetoothAdapter bluetoothAdapter;
        A04(false);
        BroadcastReceiver broadcastReceiver = this.A02;
        if (broadcastReceiver != null) {
            try {
                this.A06.unregisterReceiver(broadcastReceiver);
            } catch (IllegalArgumentException unused) {
            }
        }
        try {
            this.A06.unregisterReceiver(this.A09);
        } catch (IllegalArgumentException unused2) {
        }
        BluetoothHeadset bluetoothHeadset = this.A01;
        if (bluetoothHeadset != null && (bluetoothAdapter = this.A05) != null) {
            bluetoothAdapter.closeProfileProxy(1, bluetoothHeadset);
        }
        C174328Bz c174328Bz = this.A0E;
        AudioDeviceCallback audioDeviceCallback = c174328Bz.A00;
        if (audioDeviceCallback != null) {
            this.A0A.unregisterAudioDeviceCallback(audioDeviceCallback);
        }
        AudioDeviceCallback audioDeviceCallback2 = this.A03;
        if (audioDeviceCallback2 != null) {
            this.A0A.unregisterAudioDeviceCallback(audioDeviceCallback2);
        }
        c174328Bz.A00 = null;
        this.A03 = null;
        this.A05 = null;
    }

    public void A03(C8C2 c8c2) {
        C24750yX.A0G(c8c2, 0);
        A02();
        this.A0H = c8c2;
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        this.A05 = defaultAdapter;
        if (defaultAdapter != null) {
            Context context = this.A06;
            defaultAdapter.getProfileProxy(context, this.A08, 1);
            if (Build.VERSION.SDK_INT < 31) {
                BroadcastReceiver c191278zQ = this.A02;
                if (c191278zQ == null) {
                    c191278zQ = new C191278zQ(this, 1);
                    this.A02 = c191278zQ;
                }
                C03Z.A00(c191278zQ, context, new IntentFilter("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED"));
            } else {
                C174328Bz c174328Bz = this.A0E;
                AudioManager audioManager = this.A0A;
                C24750yX.A0G(audioManager, 0);
                if (c174328Bz.A00 == null) {
                    C8Qc c8Qc = new C8Qc(c174328Bz);
                    c174328Bz.A00 = c8Qc;
                    audioManager.registerAudioDeviceCallback(c8Qc, new Handler(Looper.getMainLooper()));
                }
                if (this.A03 == null) {
                    AudioDeviceCallback audioDeviceCallback = new AudioDeviceCallback() { // from class: X.8Qd
                        public String A00;
                        public boolean A01;

                        @Override // android.media.AudioDeviceCallback
                        public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
                            C24750yX.A0G(audioDeviceInfoArr, 0);
                            super.onAudioDevicesAdded(audioDeviceInfoArr);
                            if (this.A01) {
                                return;
                            }
                            for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                                if (audioDeviceInfo.getType() == 7 || audioDeviceInfo.getType() == 26) {
                                    this.A01 = true;
                                    this.A00 = audioDeviceInfo.getAddress();
                                    C8C2 c8c22 = this.A02.A0H;
                                    if (c8c22 != null) {
                                        c8c22.A00(2);
                                        return;
                                    }
                                    return;
                                }
                            }
                        }

                        @Override // android.media.AudioDeviceCallback
                        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
                            C24750yX.A0G(audioDeviceInfoArr, 0);
                            super.onAudioDevicesRemoved(audioDeviceInfoArr);
                            if (this.A01) {
                                for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                                    if (C24750yX.areEqual(audioDeviceInfo.getAddress(), this.A00)) {
                                        C8C2 c8c22 = this.A02.A0H;
                                        if (c8c22 != null) {
                                            c8c22.A00(0);
                                        }
                                        this.A01 = false;
                                        this.A00 = null;
                                        return;
                                    }
                                }
                            }
                        }
                    };
                    this.A03 = audioDeviceCallback;
                    audioManager.registerAudioDeviceCallback(audioDeviceCallback, new Handler(Looper.getMainLooper()));
                }
            }
            Intent intentA00 = C03Z.A00(this.A09, context, new IntentFilter("android.media.ACTION_SCO_AUDIO_STATE_UPDATED"));
            if (intentA00 != null) {
                this.A00 = intentA00.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -1);
            }
        }
    }

    public void A04(boolean z) {
        this.A0C.Bin("toggle_bluetooth_headset", String.valueOf(z));
        if (this.A04 != z) {
            this.A04 = z;
            if (!(this.A07 instanceof C174238Bq)) {
                A00(this, z);
            } else {
                AbstractC42681u7.A02(null, null, new DefaultBluetoothManager$toggleBluetoothHeadset$1(this, null, z), this.A0G, 3);
            }
        }
    }

    public boolean A05() {
        BluetoothAdapter bluetoothAdapter = this.A05;
        BluetoothHeadset bluetoothHeadset = this.A01;
        if ((!(this.A07 instanceof C174238Bq) && (bluetoothAdapter == null || !bluetoothAdapter.isEnabled() || !this.A0A.isBluetoothScoAvailableOffCall())) || bluetoothHeadset == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT <= 30) {
            List<BluetoothDevice> connectedDevices = bluetoothHeadset.getConnectedDevices();
            C24750yX.A0C(connectedDevices);
            if (connectedDevices.isEmpty()) {
                return false;
            }
        } else if (!A01(this)) {
            return false;
        }
        return true;
    }
}
