package p000X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;

/* renamed from: X.GbM, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34549GbM implements C0KA {

    /* renamed from: $t */
    public final int f1813$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C34549GbM(FragmentActivity fragmentActivity, HRJ hrj, InterfaceC36291HMr interfaceC36291HMr, int i) {
        this.f1813$t = i;
        this.A02 = hrj;
        this.A00 = interfaceC36291HMr;
        this.A01 = fragmentActivity;
    }

    @Override // p000X.C0KA
    public void Bpj(Fragment fragment, C0X0 c0x0) {
        ((HRJ) this.A02).A5R((InterfaceC36291HMr) this.A00);
        ((FragmentActivity) this.A01).BH4().A0Z.remove(this);
    }
}
