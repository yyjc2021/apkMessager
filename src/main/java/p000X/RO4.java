package p000X;

import android.os.SystemClock;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes10.dex */
public final class RO4 implements Runnable {
    public static final String __redex_internal_original_name = "HeroPreloadManager$PreloadLruCache$ExpiredEntryRemover";
    public final /* synthetic */ C51371Orr A00;

    public RO4(C51371Orr c51371Orr) {
        this.A00 = c51371Orr;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C51371Orr c51371Orr = this.A00;
        C53571QOn c53571QOn = c51371Orr.A01;
        synchronized (c53571QOn.A08) {
            Iterator itA12 = AnonymousClass001.A12(c51371Orr.snapshot());
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                if (jElapsedRealtime - ((C52709Ps1) entryA13.getValue()).A00 > c51371Orr.A00) {
                    c51371Orr.remove(AnonymousClass001.A0j(entryA13));
                    if (entryA13.getValue() != null) {
                        c53571QOn.A02.A05(((C52709Ps1) entryA13.getValue()).A07.A08);
                    }
                }
            }
        }
        c53571QOn.A00.postDelayed(this, c53571QOn.A07.gen.preload_eviction_duration);
    }
}
