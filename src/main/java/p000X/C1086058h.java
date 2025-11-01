package p000X;

import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.58h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1086058h implements InterfaceC163557ke {
    public int A00;
    public int A01;
    public long A02;
    public View.OnClickListener A03;
    public MigColorScheme A04;
    public CharSequence A05;
    public String A06;
    public String A07;
    public boolean A08;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!C24750yX.areEqual(AbstractC93754aD.A0i(interfaceC163557ke), C1086058h.class)) {
            return false;
        }
        C24750yX.A0K(interfaceC163557ke, "null cannot be cast to non-null type com.facebook.mig.header.large.MigLargeSectionHeaderListItem");
        C1086058h c1086058h = (C1086058h) interfaceC163557ke;
        return this.A02 == c1086058h.A02 && C24750yX.areEqual(this.A07, c1086058h.A07) && C24750yX.areEqual(this.A05, c1086058h.A05) && C24750yX.areEqual(this.A06, c1086058h.A06) && this.A08 == c1086058h.A08 && this.A01 == c1086058h.A01 && this.A00 == c1086058h.A00 && C24750yX.areEqual(this.A04, c1086058h.A04);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return this.A02;
    }
}
