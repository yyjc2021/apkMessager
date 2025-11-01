package p000X;

/* loaded from: classes8.dex */
public final class KLJ implements InterfaceC44389Kvs {
    public JZN A00;
    public C41748Jmt A01;
    public Integer A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public boolean A07;

    @Override // p000X.InterfaceC44389Kvs
    public boolean BbX() {
        return this.A07;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KLJ) {
                KLJ klj = (KLJ) obj;
                if (this.A07 != klj.A07 || !C24750yX.areEqual(this.A00, klj.A00) || !C24750yX.areEqual(this.A03, klj.A03) || !C24750yX.areEqual(this.A05, klj.A05) || !C24750yX.areEqual(this.A06, klj.A06) || !C24750yX.areEqual(this.A01, klj.A01) || !C24750yX.areEqual(this.A04, klj.A04) || !C24750yX.areEqual(this.A02, klj.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((AbstractC93734aB.A06(this.A07) + AnonymousClass001.A00(this.A00)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A06)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + C18P.A05(this.A04)) * 31) + AbstractC93734aB.A02(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Active(isStreamFinished=");
        sbA0k.append(this.A07);
        sbA0k.append(", consumptionCardEntity=");
        sbA0k.append(this.A00);
        sbA0k.append(", bodyContent=");
        AbstractC36440HSv.A1M(sbA0k, this.A03);
        AbstractC36440HSv.A1N(sbA0k, this.A05);
        sbA0k.append(this.A06);
        sbA0k.append(", sources=");
        sbA0k.append(this.A01);
        sbA0k.append(", contextToken=");
        sbA0k.append(this.A04);
        sbA0k.append(", contextTokenType=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
