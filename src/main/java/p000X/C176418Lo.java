package p000X;

import android.media.AudioAttributes;
import android.media.AudioManager;
import android.util.SparseIntArray;
import androidx.media.AudioAttributesCompat;
import androidx.media.AudioAttributesImplApi26;
import com.facebook.forker.Process;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.8Lo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C176418Lo {
    public C125335vC A00;
    public C125335vC A01;
    public C125335vC A02;
    public final AudioManager.OnAudioFocusChangeListener A03;
    public final C82513sD A04;
    public final InterfaceC22175Ah3 A05;
    public final InterfaceC22218Ahv A06;
    public final InterfaceC22203Ahb A07;

    public C176418Lo(AudioManager audioManager, InterfaceC22175Ah3 interfaceC22175Ah3, InterfaceC22218Ahv interfaceC22218Ahv, InterfaceC22203Ahb interfaceC22203Ahb) {
        C24750yX.A0G(audioManager, 1);
        this.A07 = interfaceC22203Ahb;
        this.A06 = interfaceC22218Ahv;
        this.A04 = new C82513sD(audioManager);
        this.A05 = new C174318By(interfaceC22175Ah3);
        this.A03 = new AudioManager.OnAudioFocusChangeListener() { // from class: X.8Lp
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                String str;
                C176418Lo c176418Lo = this.A00;
                InterfaceC22218Ahv interfaceC22218Ahv2 = c176418Lo.A06;
                switch (i) {
                    case Process.SD_BLACK_HOLE /* -3 */:
                        str = "LOSS_TRANSIENT_CAN_DUCK";
                        break;
                    case -2:
                        str = "LOSS_TRANSIENT";
                        break;
                    case -1:
                        str = "LOSS";
                        break;
                    case 0:
                        str = "NONE";
                        break;
                    case 1:
                        str = "GAIN";
                        break;
                    case 2:
                        str = "GAIN_TRANSIENT";
                        break;
                    case 3:
                        str = "GAIN_TRANSIENT_MAY_DUCK";
                        break;
                    case 4:
                        str = "GAIN_TRANSIENT_EXCLUSIVE";
                        break;
                    default:
                        str = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                        break;
                }
                interfaceC22218Ahv2.AMZ("RtcAudioFocusHandler", "onAudioFocusChange: %s", str);
                c176418Lo.A05.Bin("on_audio_focus_change", str);
                if (i == -3 || i == -2) {
                    c176418Lo.A07.CbR();
                } else if (i == -1) {
                    c176418Lo.A07.CDc();
                } else if (i == 1) {
                    c176418Lo.A07.C7G();
                }
            }
        };
    }

    public static final boolean A00(C125335vC c125335vC, C176418Lo c176418Lo) {
        boolean z = c176418Lo.A04.A01(c125335vC) == 1;
        c176418Lo.A06.AMZ("RtcAudioFocusHandler", "audio focus request successful: %b", Boolean.valueOf(z));
        if (!z) {
            c176418Lo.A07.CPi();
        }
        return z;
    }

    public final void A01() {
        C125335vC c125335vC = this.A02;
        if (c125335vC != null) {
            this.A06.AMZ("RtcAudioFocusHandler", "releasing audio focus for call", new Object[0]);
            this.A04.A00(c125335vC);
        }
        this.A02 = null;
    }

    public final void A02() {
        C125335vC c125335vC = this.A01;
        if (c125335vC != null) {
            this.A06.AMZ("RtcAudioFocusHandler", "releasing audio focus for tones", C18N.A1Z());
            this.A04.A00(c125335vC);
        }
        this.A01 = null;
    }

    public final boolean A03() {
        this.A06.AMZ("RtcAudioFocusHandler", "requesting audio focus for call", new Object[0]);
        A01();
        A02();
        SparseIntArray sparseIntArray = AudioAttributesCompat.A01;
        C5v9 c5v9 = new C5v9();
        AudioAttributes.Builder builder = c5v9.A00;
        builder.setUsage(2);
        builder.setContentType(1);
        AudioAttributesImplApi26 audioAttributesImplApi26A00 = c5v9.A00();
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        audioAttributesCompat.A00 = audioAttributesImplApi26A00;
        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.A03;
        C125345vD c125345vD = new C125345vD(2);
        c125345vD.A01(onAudioFocusChangeListener);
        c125345vD.A03 = audioAttributesCompat;
        C125335vC c125335vCA00 = c125345vD.A00();
        this.A02 = c125335vCA00;
        return A00(c125335vCA00, this);
    }
}
