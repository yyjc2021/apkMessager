package p000X;

import android.text.Spannable;
import com.facebook.privacy.zone.policy.ZonePolicy;
import java.util.List;

/* renamed from: X.7pI */
/* loaded from: classes5.dex */
public final class C166057pI implements InterfaceC22152Agc {
    public final C29W A00;
    public final InterfaceC22270Aiq A01;
    public final InterfaceC22036AeY A02;
    public final AnonymousClass709 A03;
    public final InterfaceC875945w A04;
    public final InterfaceC22290AjA A05;
    public final boolean A06;
    public final boolean A07;
    public final AbstractC187958sr A08;

    public C166057pI(C29W c29w, InterfaceC22270Aiq interfaceC22270Aiq, InterfaceC22036AeY interfaceC22036AeY, InterfaceC875945w interfaceC875945w, InterfaceC22290AjA interfaceC22290AjA, AbstractC187958sr abstractC187958sr, boolean z, boolean z2) {
        C24750yX.A0G(interfaceC22290AjA, 1);
        C24750yX.A0G(interfaceC22270Aiq, 2);
        this.A05 = interfaceC22290AjA;
        this.A01 = interfaceC22270Aiq;
        this.A02 = interfaceC22036AeY;
        this.A07 = z;
        this.A06 = z2;
        this.A00 = c29w;
        this.A08 = abstractC187958sr;
        this.A04 = interfaceC875945w;
        this.A03 = AnonymousClass709.A02;
    }

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A03;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        Object objAMf;
        AbstractC187088rA abstractC187088rAA01;
        C130956Dz c130956Dz;
        Spannable spannable;
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c6ba, 1);
        C24750yX.A0G(interfaceC21908AcS, 2);
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        C130856Dp c130856Dp = (C130856Dp) c131016Ek.A00;
        C130946Dy c130946Dy = C130946Dy.A00;
        C130956Dz c130956Dz2 = (C130956Dz) c130856Dp.B09(c130946Dy);
        if (c130956Dz2 == null || (objAMf = c130956Dz2.A00) == null) {
            objAMf = c6ba.AMf(c130856Dp.A02);
            C24750yX.A0C(objAMf);
        }
        AbstractC187958sr abstractC187958sr = this.A08;
        if (abstractC187958sr != null && (abstractC187088rAA01 = abstractC187958sr.A01(c131016Ek.A01.A00, c130856Dp)) != null && (c130956Dz = (C130956Dz) abstractC187088rAA01.B09(c130946Dy)) != null && (spannable = c130956Dz.A00) != null) {
            objAMf = spannable;
        }
        return (C1GB) C6E1.A00(AbstractC130916Dv.A00(new C188028sy(0, c44101wk, objAMf, c130856Dp, this), ZonePolicy.A0F), C0RG.A0H);
    }
}
