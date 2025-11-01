package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;

/* renamed from: X.GjR */
/* loaded from: classes7.dex */
public final class C35034GjR implements InterfaceC164207ll {
    public boolean A00;
    public final C0M4 A04;
    public final C273418w A02 = C273518x.A00(67647);
    public final C273418w A03 = C273318u.A00(98311);
    public final C273418w A01 = C273518x.A00(67665);

    public C35034GjR() {
        C18U c18u = FbInjector.A00;
        C24750yX.A0C(c18u);
        this.A04 = c18u;
    }

    @Override // p000X.InterfaceC164207ll
    public void BwC() {
        if (((C1UO) C273418w.A0D(this.A01)).A01() && ((C78233kH) C273418w.A0D(this.A03)).A00((Context) ECG.A0s(this.A04))) {
            this.A00 = false;
            ((C461120t) C273418w.A0D(this.A02)).A02();
        }
    }

    @Override // p000X.InterfaceC164207ll
    public void C0m() {
        if (((C1UO) C273418w.A0D(this.A01)).A01() && ((C78233kH) C273418w.A0D(this.A03)).A00((Context) ECG.A0s(this.A04)) && this.A00) {
            this.A00 = false;
            ((C461120t) C273418w.A0D(this.A02)).A02();
        }
    }

    @Override // p000X.InterfaceC164207ll
    public void C46() {
        if (((C1UO) C273418w.A0D(this.A01)).A01() && ((C78233kH) C273418w.A0D(this.A03)).A00((Context) ECG.A0s(this.A04))) {
            this.A00 = true;
        }
    }
}
