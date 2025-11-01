package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.AmS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22488AmS {
    public int A00;
    public final int A02;
    public final WeakReference A04;
    public final AnonymousClass546 A05;
    public volatile boolean A06 = true;
    public volatile boolean A07 = true;
    public final C0SJ A03 = new C0SJ(0);
    public boolean A01 = true;

    public C22488AmS(AnonymousClass643 anonymousClass643, AnonymousClass546 anonymousClass546, int i) {
        this.A05 = anonymousClass546;
        this.A02 = i;
        this.A04 = AbstractC93734aB.A1C(anonymousClass643);
    }

    public static final void A00(C22488AmS c22488AmS, boolean z) {
        int i;
        c22488AmS.A06 = false;
        AnonymousClass643 anonymousClass643 = (AnonymousClass643) c22488AmS.A04.get();
        if (anonymousClass643 != null) {
            synchronized (anonymousClass643) {
                if (AnonymousClass643.A01(anonymousClass643).isMarkerOn(5510782)) {
                    AnonymousClass643.A01(anonymousClass643).markerAnnotate(5510782, "tray_image_count_to_load", c22488AmS.A01().size());
                    QuickPerformanceLogger quickPerformanceLoggerA01 = AnonymousClass643.A01(anonymousClass643);
                    synchronized (c22488AmS) {
                        i = c22488AmS.A00;
                    }
                    quickPerformanceLoggerA01.markerAnnotate(5510782, "tray_image_count_outstanding", i);
                    if (z) {
                        AnonymousClass643.A01(anonymousClass643).markerPoint(5510782, "tray_images_visible");
                        AnonymousClass643.A01(anonymousClass643).markerAnnotate(5510782, "end_reason", "non_empty_with_images");
                        AnonymousClass643.A01(anonymousClass643).markerEnd(5510782, (short) 2);
                    } else {
                        Iterator it = c22488AmS.A01().iterator();
                        int i2 = 0;
                        while (it.hasNext()) {
                            if (((C7BE) it.next()).A05) {
                                i2++;
                            }
                        }
                        AnonymousClass643.A01(anonymousClass643).markerAnnotate(5510782, "tray_image_count_outstanding", i2);
                        anonymousClass643.A06("tray_images_not_rendered");
                    }
                    anonymousClass643.A02.set(false);
                    anonymousClass643.A06 = null;
                    AnonymousClass643.A02(anonymousClass643);
                } else {
                    C18960nH.A0E("PeopleMontageTrayRenderTTILogger", "onTrackedImagesComplete called before starting marker");
                }
            }
        }
        c22488AmS.A05.A00.A04(c22488AmS);
    }

    public final synchronized ArrayList A01() {
        ArrayList arrayListA0u;
        C0SJ c0sj = this.A03;
        int size = c0sj.size();
        arrayListA0u = AnonymousClass001.A0u(size);
        for (int i = 0; i < size; i++) {
            arrayListA0u.add(c0sj.A06(i));
        }
        return arrayListA0u;
    }
}
