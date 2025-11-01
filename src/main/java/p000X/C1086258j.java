package p000X;

import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.58j */
/* loaded from: classes4.dex */
public final class C1086258j implements InterfaceC163557ke {
    public final int A00;
    public final View.OnClickListener A01;
    public final View.OnLongClickListener A02;
    public final InterfaceC90634Ku A03;
    public final EnumC45451zD A04;
    public final MigColorScheme A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final boolean A0A;
    public final long A0B;

    public C1086258j(View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener, InterfaceC90634Ku interfaceC90634Ku, EnumC45451zD enumC45451zD, MigColorScheme migColorScheme, String str, String str2, String str3, String str4, int i, long j, boolean z) {
        C24750yX.A0G(interfaceC90634Ku, 10);
        this.A0B = j;
        this.A09 = str;
        this.A06 = str2;
        this.A0A = z;
        this.A01 = onClickListener;
        this.A02 = onLongClickListener;
        this.A05 = migColorScheme;
        this.A08 = str3;
        this.A07 = str4;
        this.A03 = interfaceC90634Ku;
        this.A00 = i;
        this.A04 = enumC45451zD;
    }

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!C24750yX.areEqual(interfaceC163557ke != null ? interfaceC163557ke.getClass() : null, C1086258j.class)) {
            return false;
        }
        if (interfaceC163557ke == null) {
            C24750yX.A0K(interfaceC163557ke, "null cannot be cast to non-null type com.facebook.mig.header.MigSectionHeaderListItem");
            throw C0RU.createAndThrow();
        }
        C1086258j c1086258j = (C1086258j) interfaceC163557ke;
        return this.A0B == c1086258j.A0B && C24750yX.areEqual(this.A09, c1086258j.A09) && C24750yX.areEqual(this.A06, c1086258j.A06) && this.A0A == c1086258j.A0A && C24750yX.areEqual(this.A05, c1086258j.A05) && C24750yX.areEqual(this.A08, c1086258j.A08) && C24750yX.areEqual(this.A07, c1086258j.A07) && this.A03 == c1086258j.A03 && this.A00 == c1086258j.A00 && this.A04 == c1086258j.A04;
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return this.A0B;
    }
}
