package p000X;

import android.view.View;

/* loaded from: classes8.dex */
public final class K0B implements View.OnFocusChangeListener {
    public InterfaceC44271Kts A00;

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        C24750yX.A0G(view, 0);
        if (!z) {
            view.setFocusable(false);
            view.setFocusableInTouchMode(false);
        }
        InterfaceC44271Kts interfaceC44271Kts = this.A00;
        if (interfaceC44271Kts != null) {
            interfaceC44271Kts.C6R(z);
        }
    }
}
