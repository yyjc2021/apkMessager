package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceCallback;
import android.media.AudioManager;
import android.os.Build;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.8Bz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C174328Bz {
    public AudioDeviceCallback A00;
    public List A01;
    public boolean A02;
    public boolean A03;
    public final AudioManager A04;
    public final C174278Bu A05;
    public final BroadcastReceiver A06;
    public final String A07;

    public C174328Bz(AudioManager audioManager, C174278Bu c174278Bu) {
        C24750yX.A0G(audioManager, 1);
        this.A04 = audioManager;
        this.A05 = c174278Bu;
        this.A06 = new BroadcastReceiver() { // from class: X.8C0
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                C176488Lz c176488LzA01;
                int iA01 = C0DX.A01(-168906908);
                C24750yX.A0G(context, 0);
                C24750yX.A0G(intent, 1);
                C174328Bz c174328Bz = this.A00;
                AbstractC12320Yq.A01("FbAudioManager::SpeakerphoneChangedReceiver");
                try {
                    boolean zIsSpeakerphoneOn = c174328Bz.A04.isSpeakerphoneOn();
                    c174328Bz.A02 = zIsSpeakerphoneOn;
                    C174278Bu c174278Bu2 = c174328Bz.A05;
                    if (c174278Bu2 != null && (c176488LzA01 = c174278Bu2.A01()) != null) {
                        c176488LzA01.A00(AbstractC10760Rg.A1D("system_speakerphone_changed: ", zIsSpeakerphoneOn));
                    }
                    AbstractC12330Yr.A00();
                    C0DX.A0D(-910608618, iA01, intent);
                } catch (Throwable th) {
                    AbstractC12330Yr.A00();
                    C0DX.A0D(312273477, iA01, intent);
                    throw th;
                }
            }
        };
        this.A07 = "FbAudioManager";
        this.A01 = new ArrayList();
    }

    public final synchronized void A00(Context context) {
        if (Build.VERSION.SDK_INT >= 29 && !this.A03) {
            this.A02 = this.A04.isSpeakerphoneOn();
            C03Z.A00(this.A06, context, new IntentFilter("android.media.action.SPEAKERPHONE_STATE_CHANGED"));
            this.A03 = true;
        }
    }

    public final synchronized void A01(Context context) {
        if (Build.VERSION.SDK_INT >= 29 && this.A03) {
            context.unregisterReceiver(this.A06);
            this.A03 = false;
        }
    }

    public final synchronized void A02(boolean z) {
        C176488Lz c176488LzA01;
        C176488Lz c176488LzA012;
        C174278Bu c174278Bu = this.A05;
        if (c174278Bu != null && (c176488LzA012 = c174278Bu.A01()) != null) {
            String strA1D = AbstractC10760Rg.A1D("system_set_speakerphone: ", z);
            C24750yX.A0G(strA1D, 0);
            c176488LzA012.A00.A00.markerPoint(887567994, AbstractC10760Rg.A0Z(strA1D, "_start"));
        }
        this.A04.setSpeakerphoneOn(z);
        this.A02 = z;
        if (c174278Bu != null && (c176488LzA01 = c174278Bu.A01()) != null) {
            String strA1D2 = AbstractC10760Rg.A1D("system_set_speakerphone: ", z);
            C24750yX.A0G(strA1D2, 0);
            c176488LzA01.A00.A00.markerPoint(887567994, AbstractC10760Rg.A0Z(strA1D2, "_end"));
        }
    }

    public final synchronized boolean A03() {
        boolean zIsSpeakerphoneOn;
        if (Build.VERSION.SDK_INT < 29 || !this.A03) {
            try {
                zIsSpeakerphoneOn = this.A04.isSpeakerphoneOn();
            } catch (Exception e) {
                C18960nH.A0H(this.A07, "audioManager.isSpeakerphoneOn failed with exception", e);
                zIsSpeakerphoneOn = false;
            }
        } else {
            zIsSpeakerphoneOn = this.A02;
        }
        return zIsSpeakerphoneOn;
    }
}
