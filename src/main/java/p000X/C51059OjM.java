package p000X;

import android.media.AudioManager;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.OjM, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51059OjM implements AudioManager.OnAudioFocusChangeListener {
    public WeakReference A00;
    public final AtomicReference A01;

    public C51059OjM(AtomicReference atomicReference) {
        this.A01 = atomicReference;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int i) {
        if (i == -1) {
            WeakReference weakReference = this.A00;
            if (weakReference == null || weakReference.get() == null) {
                C18960nH.A0F("PlaybackControllerImpl", "onAudioFocusChange playbackController reference is null (probably GC'd). Ignoring..");
            } else {
                L6T l6t = (L6T) weakReference.get();
                if (l6t != null) {
                    l6t.Cgd(EnumC105054wK.A08);
                }
            }
            this.A01.set(EnumC51010OiU.A05);
        }
    }
}
