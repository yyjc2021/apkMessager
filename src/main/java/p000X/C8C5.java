package p000X;

import android.content.ContentResolver;
import android.content.Context;
import android.media.AudioManager;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* renamed from: X.8C5 */
/* loaded from: classes5.dex */
public final class C8C5 {
    public C8M2 A00;
    public AbstractC201729hk A01;
    public Future A02;
    public final ContentResolver A03;
    public final AudioManager A04;
    public final InterfaceC22218Ahv A05;
    public final ExecutorService A06;

    public C8C5(Context context, AudioManager audioManager, AbstractC201729hk abstractC201729hk, InterfaceC22218Ahv interfaceC22218Ahv, ExecutorService executorService) {
        this.A04 = audioManager;
        this.A05 = interfaceC22218Ahv;
        ContentResolver contentResolver = context.getContentResolver();
        C24750yX.A0C(contentResolver);
        this.A03 = contentResolver;
        this.A01 = abstractC201729hk;
        this.A06 = executorService;
    }

    public final void A00() {
        AbstractC12320Yq.A01("VolumeChangeAnnouncer::unregisterVolumeObserver");
        try {
            C8M2 c8m2 = this.A00;
            if (c8m2 != null) {
                this.A03.unregisterContentObserver(c8m2);
            }
            this.A00 = null;
            this.A02 = null;
        } finally {
            AbstractC12330Yr.A00();
        }
    }
}
