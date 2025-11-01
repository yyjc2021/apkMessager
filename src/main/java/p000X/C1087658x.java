package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.58x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1087658x implements InterfaceC163557ke {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public MigColorScheme A05;
    public String A06;
    public String A07;
    public List A08;
    public List A09;
    public boolean A0A;
    public boolean A0B;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!C24750yX.areEqual(AbstractC93754aD.A0i(interfaceC163557ke), C1087658x.class)) {
            return false;
        }
        C24750yX.A0K(interfaceC163557ke, "null cannot be cast to non-null type com.facebook.mig.input.MigMultiLineTextInputListItem");
        C1087658x c1087658x = (C1087658x) interfaceC163557ke;
        return C24750yX.areEqual(this.A05, c1087658x.A05) && C24750yX.areEqual(this.A07, c1087658x.A07) && C24750yX.areEqual(this.A06, c1087658x.A06) && this.A0A == c1087658x.A0A && this.A04 == c1087658x.A04 && this.A03 == c1087658x.A03 && this.A0B == c1087658x.A0B && this.A02 == c1087658x.A02 && this.A01 == c1087658x.A01 && this.A00 == c1087658x.A00 && C24750yX.areEqual(this.A08, c1087658x.A08) && C24750yX.areEqual(this.A09, c1087658x.A09);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return 0L;
    }
}
