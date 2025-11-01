package p000X;

import android.os.Bundle;

/* renamed from: X.Gtk, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35521Gtk implements InterfaceC30126E9m {
    public final /* synthetic */ C30446ENl A00;

    public C35521Gtk(C30446ENl c30446ENl) {
        this.A00 = c30446ENl;
    }

    @Override // p000X.InterfaceC30126E9m
    public void CZX(int i) {
        C30446ENl c30446ENl = this.A00;
        int i2 = C30446ENl.A0E;
        HPW hpw = c30446ENl.A03;
        if (hpw == null) {
            C24750yX.A0O("actionListener");
            throw C0RU.createAndThrow();
        }
        hpw.CZY(i, null);
    }

    @Override // p000X.InterfaceC30126E9m
    public void CZY(int i, Bundle bundle) {
        C30446ENl c30446ENl = this.A00;
        int i2 = C30446ENl.A0E;
        HPW hpw = c30446ENl.A03;
        if (hpw == null) {
            C24750yX.A0O("actionListener");
            throw C0RU.createAndThrow();
        }
        hpw.CZY(i, bundle);
    }
}
