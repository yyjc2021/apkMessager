package p000X;

import android.view.View;
import java.util.List;

/* renamed from: X.Fgu, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32995Fgu {
    public View.OnClickListener A00;
    public View.OnClickListener A01;
    public HOA A02;
    public HOB A03;
    public CharSequence A04;
    public String A05;
    public String A06;
    public String A07;
    public List A08;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C32995Fgu) {
                C32995Fgu c32995Fgu = (C32995Fgu) obj;
                if (!C24750yX.areEqual(this.A02, c32995Fgu.A02) || !C24750yX.areEqual(this.A03, c32995Fgu.A03) || !C24750yX.areEqual(this.A00, c32995Fgu.A00) || !C24750yX.areEqual(this.A05, c32995Fgu.A05) || !C24750yX.areEqual(this.A01, c32995Fgu.A01) || !C24750yX.areEqual(this.A06, c32995Fgu.A06) || !C24750yX.areEqual(this.A04, c32995Fgu.A04) || !C24750yX.areEqual(this.A07, c32995Fgu.A07) || !C24750yX.areEqual(this.A08, c32995Fgu.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A04, C2N6.A04(this.A06, C2N6.A04(this.A01, C2N6.A04(this.A05, C2N6.A04(this.A00, C2N6.A04(this.A03, C2N6.A03(this.A02)))))))));
    }
}
