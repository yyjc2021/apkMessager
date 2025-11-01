package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.6Fb, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6Fb extends AbstractC187088rA {
    public final Capabilities A00;
    public final ImmutableList A01;
    public final Long A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final List A07;
    public final List A08;
    public final InterfaceC21902AcM A09;

    public C6Fb(C6FY c6fy) {
        super(c6fy);
        this.A09 = C5W3.A0V;
        this.A06 = c6fy.A06;
        this.A08 = c6fy.A07;
        this.A01 = c6fy.A01;
        this.A07 = AbstractC12100Xa.A0m(c6fy.A08);
        this.A03 = c6fy.A03;
        this.A00 = c6fy.A00;
        this.A05 = c6fy.A05;
        this.A04 = c6fy.A04;
        this.A02 = c6fy.A02;
    }

    @Override // p000X.AbstractC187088rA
    public /* bridge */ /* synthetic */ AbstractC187598s8 A05() {
        return new C6FY(this);
    }

    @Override // p000X.InterfaceC164647mX
    public InterfaceC21902AcM AzT() {
        return this.A09;
    }

    @Override // p000X.AbstractC187088rA
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C6Fb) {
                C6Fb c6Fb = (C6Fb) obj;
                if (!C24750yX.areEqual(this.A06, c6Fb.A06) || !C24750yX.areEqual(this.A08, c6Fb.A08) || !C24750yX.areEqual(this.A01, c6Fb.A01) || !C24750yX.areEqual(this.A07, c6Fb.A07) || !C24750yX.areEqual(this.A03, c6Fb.A03) || !C24750yX.areEqual(this.A05, c6Fb.A05) || !C24750yX.areEqual(this.A04, c6Fb.A04) || !C24750yX.areEqual(this.A02, c6Fb.A02) || !super.equals(obj)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC187088rA
    public int hashCode() {
        int iHashCode = (((((((super.hashCode() * 31) + this.A06.hashCode()) * 31) + this.A08.hashCode()) * 31) + this.A01.hashCode()) * 31) + this.A07.hashCode();
        String str = this.A03;
        if (str != null) {
            iHashCode = AbstractC93734aB.A05(str, iHashCode * 31);
        }
        String str2 = this.A05;
        if (str2 != null) {
            iHashCode = AbstractC93734aB.A05(str2, iHashCode * 31);
        }
        String str3 = this.A04;
        if (str3 != null) {
            iHashCode = AbstractC93734aB.A05(str3, iHashCode * 31);
        }
        Long l = this.A02;
        return l != null ? (iHashCode * 31) + C18O.A00(l.longValue()) : iHashCode;
    }

    @Override // p000X.AbstractC187088rA
    public String toString() {
        return AbstractC10760Rg.A0y("[ThreadHeaderMessage title=\"", this.A06, "\", super=", super.toString(), ')');
    }
}
