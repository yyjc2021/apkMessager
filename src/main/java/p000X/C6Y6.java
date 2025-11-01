package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.6Y6, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6Y6 implements InterfaceC165447ny, InterfaceC161587hM {
    public InterstitialTrigger A00;
    public LC1 A01;
    public QuickPromotionDefinition A02;
    public String A03;

    @Override // p000X.InterfaceC165447ny
    public Class Avz() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6Y6) {
                C6Y6 c6y6 = (C6Y6) obj;
                if (!C24750yX.areEqual(this.A00, c6y6.A00) || !C24750yX.areEqual(this.A03, c6y6.A03) || !C24750yX.areEqual(this.A02, c6y6.A02) || !C24750yX.areEqual(this.A01, c6y6.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A02, C2N6.A04(this.A03, C2N6.A03(this.A00) * 31)));
    }
}
