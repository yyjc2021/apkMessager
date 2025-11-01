package p000X;

import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Ewd, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31973Ewd extends C1H4 {
    public final int A00;
    public final View.OnClickListener A01;
    public final InterfaceC90634Ku A02;
    public final C29X A03;
    public final MigColorScheme A04;
    public final CharSequence A05;
    public final CharSequence A06;
    public final CharSequence A07;
    public final boolean A08;

    public C31973Ewd(View.OnClickListener onClickListener, InterfaceC90634Ku interfaceC90634Ku, C29X c29x, MigColorScheme migColorScheme, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, boolean z) {
        C18O.A1O(migColorScheme, 1, interfaceC90634Ku);
        this.A04 = migColorScheme;
        this.A07 = charSequence;
        this.A05 = charSequence2;
        this.A06 = charSequence3;
        this.A08 = z;
        this.A02 = interfaceC90634Ku;
        this.A00 = 1;
        this.A01 = onClickListener;
        this.A03 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C113425Ts c113425TsA05 = C113415Tr.A05(AbstractC22352AkD.A0N(c479229a));
        c113425TsA05.A2R(this.A04);
        c113425TsA05.A2S(this.A07);
        CharSequence charSequence = this.A05;
        C113415Tr c113415Tr = c113425TsA05.A01;
        c113415Tr.A05 = charSequence;
        c113415Tr.A06 = this.A06;
        c113415Tr.A08 = this.A08;
        c113415Tr.A03 = this.A02;
        c113415Tr.A00 = this.A00;
        c113415Tr.A01 = this.A01;
        AbstractC49322Fi.A00(c113425TsA05, this.A03);
        C113415Tr c113415TrA2N = c113425TsA05.A2N();
        C24750yX.A0C(c113415TrA2N);
        return c113415TrA2N;
    }
}
