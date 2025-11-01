package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.597, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass597 implements InterfaceC163557ke {
    public long A00;
    public InterfaceC163557ke A01;
    public C30461EOj A02;
    public C34211GCr A03;
    public C27543Cx4 A04;
    public C27289Cs3 A05;
    public MigColorScheme A06;
    public EnumC681038m A07;
    public Integer A08;
    public Integer A09;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!(interfaceC163557ke instanceof AnonymousClass597)) {
            return false;
        }
        AnonymousClass597 anonymousClass597 = (AnonymousClass597) interfaceC163557ke;
        return this.A00 == anonymousClass597.A00 && C24750yX.areEqual(this.A01, anonymousClass597.A01) && C24750yX.areEqual(this.A06, anonymousClass597.A06);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return AnonymousClass597.class.hashCode();
    }
}
