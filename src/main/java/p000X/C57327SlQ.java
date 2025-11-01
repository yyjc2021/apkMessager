package p000X;

import androidx.compose.p002ui.unit.Constraints;
import java.util.List;

/* renamed from: X.SlQ */
/* loaded from: classes11.dex */
public final class C57327SlQ {
    public int A00;
    public int A01;
    public long A02;
    public C59557TsM A03;
    public TNE A04;
    public U6H A05;
    public InterfaceC60178UCi A06;
    public EnumC56738STv A07;
    public List A08;
    public boolean A09;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C57327SlQ) {
                C57327SlQ c57327SlQ = (C57327SlQ) obj;
                if (!C24750yX.areEqual(this.A03, c57327SlQ.A03) || !C24750yX.areEqual(this.A04, c57327SlQ.A04) || !C24750yX.areEqual(this.A08, c57327SlQ.A08) || this.A00 != c57327SlQ.A00 || this.A09 != c57327SlQ.A09 || this.A01 != c57327SlQ.A01 || !C24750yX.areEqual(this.A06, c57327SlQ.A06) || this.A07 != c57327SlQ.A07 || !C24750yX.areEqual(this.A05, c57327SlQ.A05) || this.A02 != c57327SlQ.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A05, AnonymousClass002.A03(this.A07, AnonymousClass002.A03(this.A06, (AbstractC56782gY.A01((AnonymousClass002.A03(this.A08, AnonymousClass002.A03(this.A04, C18N.A06(this.A03))) + this.A00) * 31, this.A09) + this.A01) * 31))) + C18O.A00(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TextLayoutInput(text=");
        sbA0k.append((Object) this.A03);
        sbA0k.append(AbstractC36434HSp.A00(70));
        sbA0k.append(this.A04);
        sbA0k.append(", placeholders=");
        sbA0k.append(this.A08);
        sbA0k.append(", maxLines=");
        sbA0k.append(this.A00);
        sbA0k.append(", softWrap=");
        sbA0k.append(this.A09);
        sbA0k.append(", overflow=");
        int i = this.A01;
        sbA0k.append((Object) (i == 1 ? "Clip" : i == 2 ? "Ellipsis" : i == 5 ? "MiddleEllipsis" : i == 3 ? "Visible" : i == 4 ? "StartEllipsis" : "Invalid"));
        sbA0k.append(", density=");
        sbA0k.append(this.A06);
        sbA0k.append(", layoutDirection=");
        sbA0k.append(this.A07);
        sbA0k.append(", fontFamilyResolver=");
        sbA0k.append(this.A05);
        sbA0k.append(", constraints=");
        return AnonymousClass001.A0a(Constraints.A04(this.A02), sbA0k);
    }
}
