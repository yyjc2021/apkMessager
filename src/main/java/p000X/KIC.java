package p000X;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes8.dex */
public final class KIC implements InterfaceC44473KxF {
    public InterfaceC44473KxF A00 = null;

    @Override // p000X.InterfaceC44473KxF
    public void BnJ(View view, int i) {
        C24750yX.A0G(view, 0);
        InterfaceC44473KxF interfaceC44473KxF = this.A00;
        if (interfaceC44473KxF != null) {
            interfaceC44473KxF.BnJ(view, i);
        }
    }

    @Override // p000X.InterfaceC44473KxF
    public boolean CaS(MotionEvent motionEvent, View view, int i) {
        C24750yX.A0G(motionEvent, 2);
        InterfaceC44473KxF interfaceC44473KxF = this.A00;
        return interfaceC44473KxF != null && interfaceC44473KxF.CaS(motionEvent, view, i);
    }
}
