package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5AC, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5AC implements InterfaceC163557ke {
    public FbUserSession A00;
    public C1GB A01;
    public G1Q A02;
    public GAP A03;
    public GGx A04;
    public MigColorScheme A05;
    public EnumC51172Oe A06;
    public String A07;
    public String A08;
    public String A09;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (interfaceC163557ke == null || !C24750yX.areEqual(interfaceC163557ke.getClass(), C5AC.class)) {
            return false;
        }
        C5AC c5ac = (C5AC) interfaceC163557ke;
        return this.A06 == c5ac.A06 && C24750yX.areEqual(this.A05, c5ac.A05) && C24750yX.areEqual(this.A01, c5ac.A01) && C24750yX.areEqual(this.A07, c5ac.A07) && C24750yX.areEqual(this.A08, c5ac.A08) && C24750yX.areEqual(this.A09, c5ac.A09);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return C5AC.class.hashCode();
    }
}
