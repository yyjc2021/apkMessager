package p000X;

import android.media.AudioManager;
import android.media.AudioTrack;
import com.facebook.audiofiltercore.interfaces.AudioInput;
import java.util.HashMap;

/* loaded from: classes10.dex */
public final class QRF {
    public int A00;
    public AudioManager.OnAudioFocusChangeListener A01;
    public AudioManager A02;
    public AudioTrack A03;
    public QKA A04;
    public AudioInput A05;
    public PdX A06;
    public C209519xh A07;
    public C52373PmB A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    public static void A00(QRF qrf) {
        AudioTrack audioTrack = qrf.A03;
        if (audioTrack != null) {
            audioTrack.release();
        }
        qrf.A03 = new AudioTrack(qrf.A06 == PdX.A02 ? 3 : 0, 44100, 4, 2, qrf.A00, 1, 0);
    }

    public void A01() {
        C52373PmB c52373PmB;
        C209519xh c209519xh = this.A07;
        if (c209519xh != null) {
            c209519xh.A05 = this.A03.getUnderrunCount();
        }
        this.A0A = false;
        try {
            this.A03.pause();
            this.A03.flush();
        } catch (IllegalStateException e) {
            C18960nH.A0Q("AudioPlayer", e, "Failed to pause AudioPlayer");
        }
        QKA qka = this.A04;
        C55193RcF c55193RcF = qka.A01;
        if (c55193RcF != null && c55193RcF.isAlive()) {
            C55193RcF c55193RcF2 = qka.A01;
            c55193RcF2.A00.A05 = false;
            boolean z = false;
            while (true) {
                try {
                    c55193RcF2.join();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        AnonymousClass001.A16();
                    }
                    throw th;
                }
            }
            if (z) {
                AnonymousClass001.A16();
            }
            qka.A01 = null;
        }
        if (c209519xh != null) {
            float fA00 = c209519xh.A00();
            float f = c209519xh.A0N / 1000000.0f;
            long j = c209519xh.A0M;
            long j2 = c209519xh.A0E;
            HashMap map = new HashMap(6);
            if (j2 > 30 && (c52373PmB = this.A08) != null) {
                map.put("render_audio_avg_processing_time_ms", String.valueOf(fA00));
                long j3 = c209519xh.A05;
                if (j3 > -1) {
                    map.put("render_audio_num_deadline_missed", String.valueOf(j3));
                }
                map.put("render_audio_was_recording", String.valueOf(c209519xh.A0L));
                AbstractC50867Og2.A0x(c209519xh, map, f);
                map.put("render_audio_samples_per_frame", String.valueOf(j));
                long jA06 = AbstractC165607oQ.A06(this);
                InterfaceC56158Rwx interfaceC56158Rwx = c52373PmB.A00;
                if (interfaceC56158Rwx != null) {
                    interfaceC56158Rwx.BfD("audio_pipeline_effect_removed", "AudioPlayer", map, jA06);
                }
            }
            this.A07 = null;
        }
    }

    public void A02() {
        if (this.A0A) {
            A01();
        }
        if (this.A09) {
            this.A02.abandonAudioFocus(this.A01);
        }
        if (this.A05 != null) {
            this.A05 = null;
        }
        try {
            this.A03.setPlaybackRate(44100);
        } catch (IllegalStateException e) {
            C18960nH.A0Q("AudioPlayer", e, "Failed to set playback rate for AudioPlayer");
        }
    }

    public void A03(boolean z, boolean z2) {
        if (this.A05 != null) {
            if (this.A02.getStreamVolume(3) <= 0 && z) {
                this.A02.setStreamVolume(3, (int) (r4.getStreamMaxVolume(3) * 0.5d), 4);
            }
            this.A0B = z2;
            boolean zA1R = AbstractC93754aD.A1R(this.A02.requestAudioFocus(this.A01, 3, z2 ? 3 : 2));
            this.A09 = zA1R;
            if (!zA1R) {
                A01();
                if (this.A09) {
                    this.A02.abandonAudioFocus(this.A01);
                    return;
                }
                return;
            }
            try {
                this.A03.play();
            } catch (IllegalStateException unused) {
                A00(this);
                this.A03.play();
            }
            int i = this.A00;
            C209519xh c209519xh = new C209519xh(((((i / 2) / 1) * 1000000) / 44100) * 1000, i / 2);
            this.A07 = c209519xh;
            QKA qka = this.A04;
            AudioInput audioInput = this.A05;
            AudioTrack audioTrack = this.A03;
            qka.A02 = audioInput;
            qka.A00 = audioTrack;
            qka.A04 = new short[(i + 1) / 2];
            qka.A03 = c209519xh;
            if (qka.A01 == null) {
                qka.A05 = true;
                C209519xh c209519xh2 = qka.A03;
                c209519xh2.A01();
                c209519xh2.A0K = true;
                C55193RcF c55193RcF = new C55193RcF(qka);
                qka.A01 = c55193RcF;
                c55193RcF.start();
            }
            this.A0A = true;
        }
    }
}
