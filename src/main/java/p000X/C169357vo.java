package p000X;

import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.7vo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169357vo implements InterfaceC44335Kuv {
    public static final C169357vo A00 = new C169357vo();

    @Override // p000X.InterfaceC44335Kuv
    public void CaT(ClickableSpan clickableSpan, MotionEvent motionEvent, View view) {
        AbstractC1930899b abstractC1930899b;
        C18P.A1I(motionEvent, view);
        if (!(clickableSpan instanceof AbstractC1930899b) || (abstractC1930899b = (AbstractC1930899b) clickableSpan) == null) {
            return;
        }
        abstractC1930899b.A00(view, motionEvent);
    }
}
