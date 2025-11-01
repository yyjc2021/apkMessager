package p000X;

import com.facebook.messaging.montage.composer.magicmod.viewmodel.MagicModBackdropFragmentViewModel;
import java.util.Set;

/* loaded from: classes6.dex */
public final class BSY extends C0JW {
    public final BTS A00;
    public final EnumC25921CJt A01;
    public final EnumC25901CIz A02;
    public final Set A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;

    public BSY(BTS bts, EnumC25921CJt enumC25921CJt, EnumC25901CIz enumC25901CIz, Set set, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        C24750yX.A0G(set, 3);
        this.A06 = z;
        this.A07 = z2;
        this.A03 = set;
        this.A00 = bts;
        this.A02 = enumC25901CIz;
        this.A01 = enumC25921CJt;
        this.A05 = z3;
        this.A04 = z4;
        this.A08 = z5;
    }

    public static void A00(MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel) {
        C2D2 c2d2;
        BTS bts = ((C22379Akf) magicModBackdropFragmentViewModel.A0L.getValue()).A05.A00;
        if (bts == null || (c2d2 = (C2D2) bts.A00) == null) {
            return;
        }
        c2d2.close();
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BSY) {
                BSY bsy = (BSY) obj;
                if (this.A06 != bsy.A06 || this.A07 != bsy.A07 || !C24750yX.areEqual(this.A03, bsy.A03) || !C24750yX.areEqual(this.A00, bsy.A00) || this.A02 != bsy.A02 || this.A01 != bsy.A01 || this.A05 != bsy.A05 || this.A04 != bsy.A04 || this.A08 != bsy.A08) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AbstractC56782gY.A01((((((AnonymousClass002.A03(this.A03, AbstractC56782gY.A01(AbstractC93734aB.A06(this.A06), this.A07)) + AnonymousClass001.A00(this.A00)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AbstractC93734aB.A02(this.A01)) * 31, this.A05), this.A04), this.A08);
    }

    public BSY() {
        this(null, null, null, AbstractC165607oQ.A1B(), true, false, false, false, false);
    }
}
