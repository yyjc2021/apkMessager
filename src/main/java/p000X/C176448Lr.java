package p000X;

import android.content.Context;
import android.media.AudioManager;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.8Lr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C176448Lr {
    public int A00;
    public Ringtone A01;
    public Uri A02;
    public final Context A03;
    public final AudioManager A04;
    public final InterfaceC22218Ahv A06;
    public final Runnable A08 = new Runnable() { // from class: X.8Ls
        public static final String __redex_internal_original_name = "RingtonePlayer$loopRingtoneRunnable$1";

        @Override // java.lang.Runnable
        public void run() {
            C176448Lr c176448Lr = this.A00;
            Ringtone ringtone = c176448Lr.A01;
            if (ringtone != null) {
                if (!ringtone.isPlaying()) {
                    Ringtone ringtone2 = c176448Lr.A01;
                    if (ringtone2 != null) {
                        ringtone2.stop();
                    }
                    Uri uri = c176448Lr.A02;
                    if (uri == null) {
                        return;
                    }
                    Ringtone ringtone3 = RingtoneManager.getRingtone(c176448Lr.A03, uri);
                    c176448Lr.A01 = ringtone3;
                    c176448Lr.A09.set(AnonymousClass001.A1S(ringtone3));
                    Ringtone ringtone4 = c176448Lr.A01;
                    if (ringtone4 != null) {
                        ringtone4.play();
                    }
                }
                c176448Lr.A05.postDelayed(c176448Lr.A08, 1000L);
            }
        }
    };
    public final Runnable A07 = new Runnable() { // from class: X.8Lt
        public static final String __redex_internal_original_name = "RingtonePlayer$deferredRingtoneRunnable$1";

        @Override // java.lang.Runnable
        public final void run() {
            C176448Lr c176448Lr = this.A00;
            Ringtone ringtone = c176448Lr.A01;
            if (ringtone == null || !ringtone.isPlaying()) {
                int i = c176448Lr.A00;
                if (i >= 3) {
                    c176448Lr.A06.AMZ("RingtonePlayer", "Ringtone failed to play after %d tries", AnonymousClass001.A1Z(3));
                    return;
                }
                c176448Lr.A00 = i + 1;
                Ringtone ringtone2 = c176448Lr.A01;
                if (ringtone2 != null) {
                    ringtone2.play();
                }
                c176448Lr.A05.postDelayed(c176448Lr.A07, 450L);
            }
        }
    };
    public final Handler A05 = new Handler(Looper.getMainLooper());
    public final AtomicBoolean A09 = new AtomicBoolean(false);

    public C176448Lr(Context context, AudioManager audioManager, InterfaceC22218Ahv interfaceC22218Ahv) {
        this.A03 = context;
        this.A04 = audioManager;
        this.A06 = interfaceC22218Ahv;
    }
}
