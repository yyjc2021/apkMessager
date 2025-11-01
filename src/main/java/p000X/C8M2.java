package p000X;

import android.database.ContentObserver;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Handler;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* renamed from: X.8M2, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8M2 extends ContentObserver {
    public int A00;
    public final C8C4 A01;
    public final /* synthetic */ C8C5 A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8M2(Handler handler, C8C4 c8c4, C8C5 c8c5) {
        super(handler);
        this.A02 = c8c5;
        this.A01 = c8c4;
        this.A00 = -1;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        onChange(z, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003e A[Catch: all -> 0x0045, TRY_LEAVE, TryCatch #0 {all -> 0x0045, blocks: (B:3:0x0007, B:5:0x0010, B:7:0x0016, B:9:0x002d, B:11:0x0031, B:13:0x0037, B:14:0x003e), top: B:20:0x0007 }] */
    @Override // android.database.ContentObserver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onChange(boolean z, Uri uri) {
        final C8C5 c8c5 = this.A02;
        AbstractC12320Yq.A01("VolumeChangeAnnouncer::onChange");
        try {
            Runnable runnable = new Runnable(this) { // from class: X.91L
                public static final String __redex_internal_original_name = "VolumeChangeAnnouncer$MyContentObserver$createOnVolumeChangeRunnable$1";
                public final /* synthetic */ C8M2 A00;

                {
                    this.A00 = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    AudioManager audioManager = c8c5.A04;
                    int i = audioManager.isBluetoothScoOn() ? 6 : 0;
                    int streamVolume = audioManager.getStreamVolume(i);
                    C8M2 c8m2 = this.A00;
                    if (streamVolume != c8m2.A00) {
                        c8m2.A00 = streamVolume;
                        int streamMaxVolume = audioManager.getStreamMaxVolume(i);
                        float f = streamMaxVolume > 0 ? streamVolume / streamMaxVolume : -1.0f;
                        AbstractC190368xq abstractC190368xq = c8m2.A01.A00;
                        abstractC190368xq.A07.AMZ("RtcAudioOutputManagerBase", "Volume level changed to %f", Float.valueOf(f));
                        abstractC190368xq.audioManagerQplLogger.Bin("set_volume", String.valueOf(f));
                    }
                }
            };
            ExecutorService executorService = c8c5.A06;
            if (executorService != null && (c8c5.A01 instanceof C174238Bq)) {
                AbstractC165637oT.A12(C18P.A0H());
                if (C18N.A1X(C1CO.A08(), 36320807550862179L)) {
                    Future future = c8c5.A02;
                    if (future == null || future.isDone()) {
                        c8c5.A02 = executorService.submit(runnable);
                    }
                }
            } else {
                runnable.run();
            }
        } finally {
            AbstractC12330Yr.A00();
        }
    }
}
