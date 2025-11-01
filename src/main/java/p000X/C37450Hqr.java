package p000X;

import androidx.lifecycle.AndroidViewModel;
import java.io.File;

/* renamed from: X.Hqr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37450Hqr extends AndroidViewModel {
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public File A05;
    public C4D0 A06;
    public InterfaceC880948m A07;
    public InterfaceC12030Wt A08;
    public C0WC A09;
    public C0WF A0A;
    public boolean A0B;

    public static final void A00(C37450Hqr c37450Hqr) {
        Object value;
        JZY jzy;
        long j = c37450Hqr.A04;
        boolean z = false;
        boolean zA1T = C18O.A1T((j > c37450Hqr.A00 ? 1 : (j == c37450Hqr.A00 ? 0 : -1)));
        if (j < c37450Hqr.A01 && !c37450Hqr.A0B) {
            z = true;
            c37450Hqr.A0B = true;
        }
        if (zA1T || z) {
            C0WC c0wc = c37450Hqr.A09;
            do {
                value = c0wc.getValue();
                jzy = (JZY) value;
            } while (!c0wc.AH4(value, JZY.A00(jzy.A04, jzy.A01, jzy.A00, jzy.A02, c37450Hqr.A01, jzy.A05)));
            c37450Hqr.A01++;
        }
    }

    public final void A01() {
        Object value;
        JZY jzy;
        C0WC c0wc = this.A09;
        do {
            value = c0wc.getValue();
            jzy = (JZY) value;
        } while (!c0wc.AH4(value, JZY.A00(jzy.A04, jzy.A01, jzy.A00, jzy.A02, 0L, jzy.A05)));
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        InterfaceC880948m interfaceC880948m = this.A07;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        this.A07 = null;
        this.A05 = null;
    }
}
