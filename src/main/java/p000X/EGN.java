package p000X;

import android.view.MotionEvent;
import android.view.View;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class EGN implements View.OnTouchListener {

    /* renamed from: $t */
    public final int f1655$t;
    public final Object A00;

    @NeverInline
    public EGN(Object obj, int i) {
        this.f1655$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0032  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.f1655$t) {
            case 0:
                C24750yX.A0G(motionEvent, 1);
                if (motionEvent.getActionMasked() != 0) {
                    return false;
                }
                EW9 ew9 = (EW9) this.A00;
                ew9.A0I = "long_press";
                ew9.A1X();
                return false;
            case 1:
                EGO ego = (EGO) this.A00;
                if (motionEvent.getAction() == 0) {
                    C4Ib c4Ib = ego.A04;
                    if (c4Ib != null) {
                        boolean z = c4Ib.ADi(motionEvent);
                        ego.A0A = !z;
                        ego.A00 = motionEvent.getY();
                    }
                }
                if (ego.A00 == 0.0f || Math.abs(motionEvent.getY() - ego.A00) >= 0.0f) {
                    ego.A00 = 0.0f;
                    if (!ego.A0A) {
                        EGO.A00(motionEvent, ego);
                    }
                    if (Math.abs((int) ego.A0E.getTranslationY()) != 0) {
                        return true;
                    }
                } else if (motionEvent.getAction() == 0 && !ego.A0A) {
                    EGO.A00(motionEvent, ego);
                }
                return ego.A0E.dispatchTouchEvent(motionEvent);
            default:
                return false;
        }
    }
}
