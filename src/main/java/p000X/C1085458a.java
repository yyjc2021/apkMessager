package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.58a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1085458a implements InterfaceC163557ke {
    public MigColorScheme A00;
    public CharSequence A01;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!(interfaceC163557ke instanceof C1085458a) || this != interfaceC163557ke) {
            return false;
        }
        C1085458a c1085458a = (C1085458a) interfaceC163557ke;
        return C24750yX.areEqual(this.A01, c1085458a.A01) && C24750yX.areEqual(this.A00, c1085458a.A00);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return C1085458a.class.hashCode() + 31;
    }
}
