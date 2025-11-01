package p000X;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3sD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C82513sD {
    public final AudioManager A00;

    public C82513sD(AudioManager audioManager) {
        C24750yX.A0G(audioManager, 1);
        this.A00 = audioManager;
    }

    @NeverInline
    public final int A00(C125335vC c125335vC) {
        C24750yX.A0G(c125335vC, 0);
        return this.A00.abandonAudioFocusRequest((AudioFocusRequest) c125335vC.A01);
    }

    public final int A01(C125335vC c125335vC) {
        return this.A00.requestAudioFocus((AudioFocusRequest) c125335vC.A01);
    }
}
