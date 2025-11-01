package p000X;

import android.os.Handler;
import android.os.Looper;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.LinkedList;
import java.util.Queue;

/* renamed from: X.6nJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C143526nJ implements EBH {
    public static final Thread A03;
    public final Queue A00 = new LinkedList();
    public final Handler A01 = new Handler(Looper.getMainLooper());
    public volatile C146846tF A02;

    static {
        Thread thread = Looper.getMainLooper().getThread();
        C24750yX.A0C(thread);
        A03 = thread;
    }

    @Override // p000X.EBH
    public void ARc(final ComposerEvent composerEvent) {
        C146846tF c146846tF = this.A02;
        if (c146846tF != null) {
            c146846tF.ARd(composerEvent);
            return;
        }
        C18960nH.A0F("ComposerEventQueueImpl", "Null composer controller.");
        if (Thread.currentThread() == A03) {
            this.A00.offer(composerEvent);
        } else {
            this.A01.post(new Runnable() { // from class: X.88R
                public static final String __redex_internal_original_name = "ComposerEventQueueImpl$enqueue$controller$1$1";

                @Override // java.lang.Runnable
                public final void run() {
                    C143526nJ c143526nJ = this.A00;
                    c143526nJ.A00.offer(composerEvent);
                }
            });
        }
    }
}
