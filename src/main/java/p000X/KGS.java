package p000X;

import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes8.dex */
public final class KGS implements InterfaceC44335Kuv {
    @Override // p000X.InterfaceC44335Kuv
    public void CaT(ClickableSpan clickableSpan, MotionEvent motionEvent, View view) {
        AbstractC37170Hjo abstractC37170Hjo;
        C18P.A1I(motionEvent, view);
        if (!(clickableSpan instanceof AbstractC37170Hjo) || (abstractC37170Hjo = (AbstractC37170Hjo) clickableSpan) == null) {
            return;
        }
        abstractC37170Hjo.A00(view, motionEvent);
    }
}
