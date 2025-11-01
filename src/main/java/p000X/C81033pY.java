package p000X;

import android.view.MotionEvent;
import com.google.common.base.Optional;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3pY */
/* loaded from: classes3.dex */
public final class C81033pY implements C44G, OZS {
    public String A00;
    public String A01;
    public final C273418w A03 = C273518x.A00(65750);
    public final C273418w A02 = C273518x.A00(16795);
    public volatile long A05 = -1;
    public volatile long A04 = -1;

    @NeverInline
    public C81033pY() {
    }

    public static final void A00(C81033pY c81033pY, long j) {
        c81033pY.A05 = j;
        c81033pY.A04 = ((C0Js) c81033pY.A03.A00.get()).now();
        C0M4 c0m4 = c81033pY.A02.A00;
        c81033pY.A01 = ((C2TX) c0m4.get()).A02();
        Optional optionalA00 = ((C2TX) c0m4.get()).A00();
        c81033pY.A00 = optionalA00.isPresent() ? optionalA00.get().toString() : null;
    }

    @Override // p000X.OZS
    public String BKV() {
        return this.A00;
    }

    @Override // p000X.OZS
    public long BKW() {
        return this.A05;
    }

    @Override // p000X.C44G
    public void Caf(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 1);
        if (motionEvent.getAction() == 1) {
            A00(this, motionEvent.getEventTime());
        } else if (motionEvent.getAction() == 0) {
            motionEvent.getEventTime();
        }
    }
}
