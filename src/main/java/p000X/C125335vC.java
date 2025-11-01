package p000X;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import androidx.media.AudioAttributesCompat;
import androidx.media.AudioAttributesImplApi26;
import java.util.Arrays;

/* renamed from: X.5vC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C125335vC {
    public static final AudioAttributesCompat A05;
    public final AudioAttributesCompat A00;
    public final Object A01;
    public final int A02;
    public final AudioManager.OnAudioFocusChangeListener A03;
    public final Handler A04;

    static {
        C5v9 c5v9 = new C5v9(0);
        c5v9.A00.setUsage(1);
        AudioAttributesImplApi26 audioAttributesImplApi26A00 = c5v9.A00();
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        audioAttributesCompat.A00 = audioAttributesImplApi26A00;
        A05 = audioAttributesCompat;
    }

    public C125335vC(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler, AudioAttributesCompat audioAttributesCompat, int i) {
        this.A02 = i;
        this.A04 = handler;
        this.A00 = audioAttributesCompat;
        this.A03 = onAudioFocusChangeListener;
        this.A01 = new AudioFocusRequest.Builder(i).setAudioAttributes((AudioAttributes) audioAttributesCompat.A00.AZu()).setWillPauseWhenDucked(false).setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).build();
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C125335vC) {
                C125335vC c125335vC = (C125335vC) obj;
                if (this.A02 != c125335vC.A02 || !C0FU.A00(this.A03, c125335vC.A03) || !C0FU.A00(this.A04, c125335vC.A04) || !C0FU.A00(this.A00, c125335vC.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.A02), this.A03, this.A04, this.A00, C18N.A0g()});
    }
}
