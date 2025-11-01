package p000X;

import java.util.List;

/* renamed from: X.SlS */
/* loaded from: classes11.dex */
public final class C57328SlS {
    public float A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public List A08;
    public boolean A09;
    public boolean A0A;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C57328SlS) {
                C57328SlS c57328SlS = (C57328SlS) obj;
                if (this.A02 != c57328SlS.A02 || this.A07 != c57328SlS.A07 || this.A05 != c57328SlS.A05 || this.A04 != c57328SlS.A04 || this.A0A != c57328SlS.A0A || Float.compare(this.A00, c57328SlS.A00) != 0 || this.A01 != c57328SlS.A01 || this.A09 != c57328SlS.A09 || !C24750yX.areEqual(this.A08, c57328SlS.A08) || this.A06 != c57328SlS.A06 || this.A03 != c57328SlS.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A02(this.A03, AnonymousClass002.A01(this.A06, AnonymousClass002.A03(this.A08, AbstractC56782gY.A01((C18N.A01(AbstractC56782gY.A01(AnonymousClass002.A01(this.A04, AnonymousClass002.A01(this.A05, AnonymousClass002.A01(this.A07, AnonymousClass002.A00(this.A02)))), this.A0A), this.A00) + this.A01) * 31, this.A09))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PointerInputEventData(id=");
        sbA0k.append((Object) AbstractC10760Rg.A0S("PointerId(value=", ')', this.A02));
        sbA0k.append(", uptime=");
        sbA0k.append(this.A07);
        sbA0k.append(", positionOnScreen=");
        C58570TUn.A04(this.A05, sbA0k);
        sbA0k.append(", position=");
        C58570TUn.A04(this.A04, sbA0k);
        sbA0k.append(", down=");
        sbA0k.append(this.A0A);
        sbA0k.append(", pressure=");
        sbA0k.append(this.A00);
        sbA0k.append(", type=");
        int i = this.A01;
        sbA0k.append((Object) (i != 1 ? i != 2 ? i != 3 ? i != 4 ? "Unknown" : "Eraser" : "Stylus" : "Mouse" : "Touch"));
        sbA0k.append(", activeHover=");
        sbA0k.append(this.A09);
        sbA0k.append(", historical=");
        sbA0k.append(this.A08);
        sbA0k.append(", scrollDelta=");
        C58570TUn.A04(this.A06, sbA0k);
        sbA0k.append(", originalEventPosition=");
        C58570TUn.A04(this.A03, sbA0k);
        return AnonymousClass001.A0g(sbA0k, ')');
    }
}
