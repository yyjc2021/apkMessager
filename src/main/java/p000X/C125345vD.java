package p000X;

import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import androidx.media.AudioAttributesCompat;

/* renamed from: X.5vD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C125345vD {
    public int A00;
    public AudioManager.OnAudioFocusChangeListener A01;
    public Handler A02;
    public AudioAttributesCompat A03 = C125335vC.A05;

    public C125345vD(int i) {
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            throw AbstractC10760Rg.A03("Illegal audio focus gain type ", i);
        }
        this.A00 = i;
    }

    public C125335vC A00() {
        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.A01;
        if (onAudioFocusChangeListener == null) {
            throw AnonymousClass001.A0P("Can't build an AudioFocusRequestCompat instance without a listener");
        }
        return new C125335vC(onAudioFocusChangeListener, this.A02, this.A03, this.A00);
    }

    public void A01(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener) {
        Handler handler = new Handler(Looper.getMainLooper());
        if (onAudioFocusChangeListener == null) {
            throw AnonymousClass001.A0L("OnAudioFocusChangeListener must not be null");
        }
        this.A01 = onAudioFocusChangeListener;
        this.A02 = handler;
    }
}
