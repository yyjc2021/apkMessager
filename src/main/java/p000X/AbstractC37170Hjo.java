package p000X;

import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.Hjo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC37170Hjo extends ClickableSpan {
    public void A00(View view, MotionEvent motionEvent) {
        if (this instanceof C39704ItW) {
            C39704ItW c39704ItW = (C39704ItW) this;
            if (motionEvent.getAction() == 0) {
                InterfaceC22272Ais.A00.A00(c39704ItW.A01, c39704ItW.A02, C0RG.A00, C0RG.A0Y, c39704ItW.A03.A00);
                return;
            }
            return;
        }
        C39703ItV c39703ItV = (C39703ItV) this;
        if (motionEvent.getAction() == 0) {
            C7MY c7my = c39703ItV.A02;
            InterfaceC44640Kzz interfaceC44640Kzz = c39703ItV.A01;
            if (interfaceC44640Kzz != null) {
                interfaceC44640Kzz.C9O(view, c39703ItV.A00, c7my, motionEvent.getRawX(), motionEvent.getRawY());
            }
        }
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
    }
}
