package p000X;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class JY8 {
    public Interpolator A01;
    public C0VH A02;
    public boolean A03;
    public long A00 = -1;
    public final C0VI A05 = new C37411Hq4(this);
    public final ArrayList A04 = AnonymousClass001.A0t();

    public void A00() {
        if (this.A03) {
            Iterator it = this.A04.iterator();
            while (it.hasNext()) {
                ((C0VG) it.next()).A01();
            }
            this.A03 = false;
        }
    }

    public void A01() {
        if (this.A03) {
            return;
        }
        Iterator it = this.A04.iterator();
        while (it.hasNext()) {
            C0VG c0vg = (C0VG) it.next();
            long j = this.A00;
            if (j >= 0) {
                c0vg.A05(j);
            }
            Interpolator interpolator = this.A01;
            if (interpolator != null) {
                c0vg.A07(interpolator);
            }
            if (this.A02 != null) {
                c0vg.A08(this.A05);
            }
            c0vg.A02();
        }
        this.A03 = true;
    }
}
