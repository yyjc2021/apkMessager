package p000X;

import android.media.AudioManager;
import android.media.AudioRecordingConfiguration;
import android.os.Handler;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function1;

/* renamed from: X.924 */
/* loaded from: classes5.dex */
public final class AnonymousClass924 {
    public static AnonymousClass924 A07;
    public boolean A00;
    public final InterfaceC22218Ahv A02;
    public final AudioManager A05;
    public final Handler A01 = AnonymousClass001.A09();
    public final Set A03 = new CopyOnWriteArraySet();
    public final ReentrantLock A06 = new ReentrantLock();
    public final C0K4 A04 = AnonymousClass016.A00(C0RG.A0C, new C191228zL(this, 41));

    public AnonymousClass924(AudioManager audioManager, InterfaceC22218Ahv interfaceC22218Ahv) {
        this.A05 = audioManager;
        this.A02 = interfaceC22218Ahv;
    }

    public static final void A00(final AnonymousClass924 anonymousClass924) {
        int i;
        InterfaceC22218Ahv interfaceC22218Ahv = anonymousClass924.A02;
        AudioManager audioManager = anonymousClass924.A05;
        int size = audioManager.getActiveRecordingConfigurations().size();
        List<AudioRecordingConfiguration> activeRecordingConfigurations = audioManager.getActiveRecordingConfigurations();
        C24750yX.A0C(activeRecordingConfigurations);
        boolean z = false;
        if ((activeRecordingConfigurations instanceof Collection) && activeRecordingConfigurations.isEmpty()) {
            i = 0;
        } else {
            Iterator<AudioRecordingConfiguration> it = activeRecordingConfigurations.iterator();
            i = 0;
            while (it.hasNext()) {
                if (it.next().isClientSilenced() && (i = i + 1) < 0) {
                    AbstractC16250gj.A1K();
                    throw C0RU.createAndThrow();
                }
            }
        }
        interfaceC22218Ahv.AMZ("AudioRecordingStateTracker", AbstractC10760Rg.A0C(size, i, "updateIsAudioDisabledBySystem - size: ", ", numIsClientSilenced: "), new Object[0]);
        List<AudioRecordingConfiguration> activeRecordingConfigurations2 = audioManager.getActiveRecordingConfigurations();
        C24750yX.A0C(activeRecordingConfigurations2);
        if (!(activeRecordingConfigurations2 instanceof Collection) || !activeRecordingConfigurations2.isEmpty()) {
            for (AudioRecordingConfiguration audioRecordingConfiguration : activeRecordingConfigurations2) {
                if (!audioRecordingConfiguration.isClientSilenced() && (audioRecordingConfiguration.getClientAudioSource() == 7 || audioRecordingConfiguration.getClientAudioSource() == 6)) {
                    z = true;
                    break;
                }
            }
        }
        final boolean z2 = !z;
        boolean z3 = anonymousClass924.A00;
        anonymousClass924.A00 = z2;
        if (z3 != z2) {
            anonymousClass924.A01.postDelayed(new Runnable() { // from class: X.92J
                public static final String __redex_internal_original_name = "AudioRecordingStateTracker$isAudioDisabledBySystem$1";

                @Override // java.lang.Runnable
                public final void run() {
                    AnonymousClass924 anonymousClass9242 = this.A00;
                    Set<Function1> set = anonymousClass9242.A03;
                    boolean z4 = z2;
                    for (Function1 function1 : set) {
                        anonymousClass9242.A02.AMZ("AudioRecordingStateTracker", AbstractC10760Rg.A1D("isAudioDisabledBySystem - callback ", z4), C18N.A1Z());
                        AbstractC165617oR.A1Z(function1, anonymousClass9242.A00);
                    }
                }
            }, 500L);
        }
    }

    public final void A01(Function1 function1) {
        C24750yX.A0G(function1, 0);
        ReentrantLock reentrantLock = this.A06;
        reentrantLock.lock();
        try {
            Set set = this.A03;
            if (set.add(function1)) {
                if (set.size() == 1) {
                    this.A02.AMZ("AudioRecordingStateTracker", "addIsAudioDisabledBySystemListener: %s", function1.toString());
                    AudioManager audioManager = this.A05;
                    C0K4 c0k4 = this.A04;
                    audioManager.registerAudioRecordingCallback((AudioManager.AudioRecordingCallback) c0k4.getValue(), this.A01);
                    ((AudioManager.AudioRecordingCallback) c0k4.getValue()).onRecordingConfigChanged(audioManager.getActiveRecordingConfigurations());
                }
                AbstractC165617oR.A1Z(function1, this.A00);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void A02(Function1 function1) {
        C24750yX.A0G(function1, 0);
        ReentrantLock reentrantLock = this.A06;
        reentrantLock.lock();
        try {
            Set set = this.A03;
            if (set.remove(function1) && set.isEmpty()) {
                this.A05.unregisterAudioRecordingCallback((AudioManager.AudioRecordingCallback) this.A04.getValue());
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
