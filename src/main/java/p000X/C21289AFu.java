package p000X;

import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.AFu, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21289AFu implements InterfaceC44335Kuv {
    @Override // p000X.InterfaceC44335Kuv
    public void CaT(ClickableSpan clickableSpan, MotionEvent motionEvent, View view) {
        C18P.A1I(motionEvent, view);
        if (clickableSpan instanceof AbstractC1930899b) {
            ((AbstractC1930899b) clickableSpan).A00(view, motionEvent);
        }
    }
}
