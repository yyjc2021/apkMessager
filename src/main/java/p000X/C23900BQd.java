package p000X;

import android.content.Context;
import java.util.List;

/* renamed from: X.BQd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23900BQd extends C0JW {
    public long A00;
    public Context A01;
    public CUs A02;
    public BRT A03;
    public Long A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public List A0B;
    public List A0C;
    public C4D0 A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23900BQd) {
                C23900BQd c23900BQd = (C23900BQd) obj;
                if (this.A00 != c23900BQd.A00 || !C24750yX.areEqual(this.A0A, c23900BQd.A0A) || !C24750yX.areEqual(this.A01, c23900BQd.A01) || !C24750yX.areEqual(this.A0D, c23900BQd.A0D) || !C24750yX.areEqual(this.A09, c23900BQd.A09) || !C24750yX.areEqual(this.A02, c23900BQd.A02) || !C24750yX.areEqual(this.A03, c23900BQd.A03) || this.A0G != c23900BQd.A0G || this.A0E != c23900BQd.A0E || this.A0F != c23900BQd.A0F || !C24750yX.areEqual(this.A04, c23900BQd.A04) || !C24750yX.areEqual(this.A05, c23900BQd.A05) || !C24750yX.areEqual(this.A06, c23900BQd.A06) || !C24750yX.areEqual(this.A07, c23900BQd.A07) || !C24750yX.areEqual(this.A0B, c23900BQd.A0B) || !C24750yX.areEqual(this.A0C, c23900BQd.A0C) || !C24750yX.areEqual(this.A08, c23900BQd.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((AnonymousClass002.A03(this.A02, AnonymousClass001.A04(this.A09, AnonymousClass002.A03(this.A0D, AnonymousClass002.A03(this.A01, AnonymousClass001.A04(this.A0A, AbstractC22358AkJ.A03(this.A00)))))) + AnonymousClass001.A00(this.A03)) * 31, this.A0G), this.A0E), this.A0F) + AnonymousClass001.A00(this.A04)) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A07)) * 31) + AnonymousClass001.A00(this.A0B)) * 31) + AnonymousClass001.A00(this.A0C)) * 31 * 31) + C18P.A05(this.A08)) * 31 * 31) + AbstractC56782gY.A00();
    }
}
