package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.58e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1085758e implements InterfaceC163557ke {
    public S2B A00;
    public MigColorScheme A01;
    public CharSequence A02;
    public boolean A03;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!(interfaceC163557ke instanceof C1085758e)) {
            return false;
        }
        C1085758e c1085758e = (C1085758e) interfaceC163557ke;
        return C24750yX.areEqual(this.A02, c1085758e.A02) && this.A03 == c1085758e.A03 && C24750yX.areEqual(this.A01, c1085758e.A01);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return C0CV.A01(C1085758e.class, this.A02, this.A01);
    }
}
