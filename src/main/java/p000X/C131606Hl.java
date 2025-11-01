package p000X;

import android.view.View;

/* renamed from: X.6Hl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C131606Hl extends HTD {
    public int A00;
    public int A01;

    @Override // p000X.HTD
    public synchronized int A03() {
        return this.A00 == -1 ? super.A03() : super.A03() - this.A00;
    }

    public synchronized void A09() {
        try {
            HTD.A01(this, true);
        } finally {
        }
    }

    public void A0A(View view, InterfaceC44219Kt1 interfaceC44219Kt1) {
        if (this.A00 == -1) {
            view.setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC42186Jz5(new JPV(interfaceC44219Kt1, this)));
        } else if (interfaceC44219Kt1 != null) {
            interfaceC44219Kt1.Ct9();
        }
    }
}
