package p000X;

import android.net.Uri;
import java.util.List;

/* renamed from: X.5Wf */
/* loaded from: classes4.dex */
public final class C113955Wf extends AbstractC187088rA {
    public final int A00;
    public final Uri A01;
    public final C186328po A02;
    public final BTI A03;
    public final InterfaceC1519178w A04;
    public final C139816gW A05;
    public final InterfaceC22064Af0 A06;
    public final Integer A07;
    public final Integer A08;
    public final Integer A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final List A0G;
    public final InterfaceC21902AcM A0H;

    public C113955Wf(C6FQ c6fq) {
        super(c6fq);
        this.A0H = C5W3.A0Z;
        this.A09 = c6fq.A09;
        this.A0F = c6fq.A0F;
        this.A06 = c6fq.A06;
        this.A01 = c6fq.A01;
        this.A0E = c6fq.A0E;
        this.A0D = c6fq.A0D;
        this.A04 = c6fq.A04;
        this.A0G = c6fq.A0G;
        this.A0C = c6fq.A0C;
        this.A0B = c6fq.A0B;
        this.A00 = c6fq.A00;
        this.A05 = c6fq.A05;
        this.A03 = c6fq.A03;
        this.A0A = c6fq.A0A;
        this.A02 = c6fq.A02;
        this.A07 = c6fq.A07;
        this.A08 = c6fq.A08;
    }

    @Override // p000X.AbstractC187088rA
    public /* bridge */ /* synthetic */ AbstractC187598s8 A05() {
        return new C6FQ(this);
    }

    @Override // p000X.AbstractC187088rA
    public boolean A06(Object obj) {
        C24750yX.A0G(obj, 0);
        return obj instanceof C113955Wf;
    }

    @Override // p000X.InterfaceC164647mX
    public InterfaceC21902AcM AzT() {
        return this.A0H;
    }

    @Override // p000X.AbstractC187088rA
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C113955Wf) {
                C113955Wf c113955Wf = (C113955Wf) obj;
                if (!super.equals(obj) || !C24750yX.areEqual(this.A09, c113955Wf.A09) || !C24750yX.areEqual(this.A0F, c113955Wf.A0F) || !C24750yX.areEqual(this.A06, c113955Wf.A06) || !C24750yX.areEqual(this.A01, c113955Wf.A01) || !C24750yX.areEqual(this.A0E, c113955Wf.A0E) || !C24750yX.areEqual(this.A0D, c113955Wf.A0D) || !C24750yX.areEqual(this.A04, c113955Wf.A04) || !C24750yX.areEqual(this.A0G, c113955Wf.A0G) || !C24750yX.areEqual(this.A0C, c113955Wf.A0C) || !C24750yX.areEqual(this.A0B, c113955Wf.A0B) || this.A00 != c113955Wf.A00 || !C24750yX.areEqual(this.A05, c113955Wf.A05) || !C24750yX.areEqual(this.A03, c113955Wf.A03) || !C24750yX.areEqual(this.A0A, c113955Wf.A0A) || !C24750yX.areEqual(this.A02, c113955Wf.A02) || !C24750yX.areEqual(this.A07, c113955Wf.A07) || !C24750yX.areEqual(this.A08, c113955Wf.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC187088rA
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        Integer num = this.A09;
        int iHashCode2 = (((iHashCode + (num != null ? num.hashCode() : 0)) * 31) + this.A0F.hashCode()) * 31;
        InterfaceC22064Af0 interfaceC22064Af0 = this.A06;
        int iHashCode3 = (iHashCode2 + (interfaceC22064Af0 != null ? interfaceC22064Af0.hashCode() : 0)) * 31;
        Uri uri = this.A01;
        int iHashCode4 = (((((((((((iHashCode3 + (uri != null ? uri.hashCode() : 0)) * 31) + this.A0E.hashCode()) * 31) + this.A0D.hashCode()) * 31) + this.A04.hashCode()) * 31) + this.A0G.hashCode()) * 31) + this.A0C.hashCode()) * 31;
        C139816gW c139816gW = this.A05;
        int iHashCode5 = (iHashCode4 + (c139816gW != null ? c139816gW.hashCode() : 0)) * 31;
        BTI bti = this.A03;
        int iHashCode6 = (iHashCode5 + (bti != null ? bti.hashCode() : 0)) * 31;
        String str = this.A0A;
        int iHashCode7 = (((((iHashCode6 + (str != null ? str.hashCode() : 0)) * 31) + this.A0B.hashCode()) * 31) + this.A00) * 32;
        C186328po c186328po = this.A02;
        int iHashCode8 = (iHashCode7 + (c186328po != null ? c186328po.hashCode() : 0)) * 32;
        Integer num2 = this.A07;
        int iHashCode9 = (iHashCode8 + (num2 != null ? num2.hashCode() : 0)) * 32;
        Integer num3 = this.A08;
        return iHashCode9 + (num3 != null ? num3.hashCode() : 0);
    }

    @Override // p000X.AbstractC187088rA
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[XmaMessage title=");
        sbA0k.append(this.A0E);
        sbA0k.append(AbstractC22351AkC.A00(92));
        sbA0k.append(this.A0D);
        sbA0k.append(", media=");
        sbA0k.append(this.A06);
        sbA0k.append(", defaultCta=");
        sbA0k.append(this.A04);
        sbA0k.append(", ctas=");
        AbstractC93764aE.A1C(sbA0k, this.A0G);
        sbA0k.append(super.toString());
        return C18P.A0p(sbA0k);
    }
}
