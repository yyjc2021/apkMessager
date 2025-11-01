package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* loaded from: classes6.dex */
public final class D90 {
    public String A00;
    public boolean A01;
    public final C273418w A02 = AbstractC165607oQ.A0L();

    public static final QuickPerformanceLogger A00(D90 d90) {
        return C273418w.A0C(d90.A02);
    }

    @NeverInline
    public static final void A01(D90 d90, short s) {
        d90.A01 = false;
        d90.A00 = null;
        C273418w.A0C(d90.A02).markerEnd(755121316, s);
    }

    public final void A02(String str) {
        if (C273418w.A0C(this.A02).isMarkerOn(755121316)) {
            A01(this, (short) 4);
        }
        this.A00 = str;
        C273418w.A0C(this.A02).markerStart(755121316);
        C273418w.A0C(this.A02).markerAnnotate(755121316, "referral_source", str);
    }

    public final void A03(List list) {
        if (C273418w.A0C(this.A02).isMarkerOn(755121316)) {
            C273418w.A0C(this.A02).markerAnnotate(755121316, "quest_ids", C18N.A1b(list, 0));
        }
    }
}
