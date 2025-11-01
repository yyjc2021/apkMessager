package p000X;

import android.view.MotionEvent;
import android.view.View;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6Qc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C133776Qc {
    public MotionEvent A00;
    public View A01;

    @NeverInline
    public final MotionEvent A00() {
        MotionEvent motionEvent = this.A00;
        if (motionEvent != null) {
            return motionEvent;
        }
        C24750yX.A0O("motionEvent");
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public final View A01() {
        View view = this.A01;
        if (view != null) {
            return view;
        }
        C24750yX.A0O("view");
        throw C0RU.createAndThrow();
    }
}
