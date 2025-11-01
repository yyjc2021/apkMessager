package p000X;

import java.util.Arrays;

/* loaded from: classes10.dex */
public final class PP9 extends PPC {
    public PPC A00;
    public QN4 A01;
    public C53526QMr A02;
    public String A03;

    public boolean equals(Object o) {
        if (!(o instanceof PP9)) {
            return false;
        }
        PP9 pp9 = (PP9) o;
        return pp9.A01.equals(this.A01) && pp9.A00.equals(this.A00) && pp9.A03.equals(this.A03) && pp9.A02.equals(this.A02);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{PP9.class, this.A03, this.A01, this.A00, this.A02});
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LegacyKmsEnvelopeAead Parameters (kekUri: ");
        sbA0k.append(this.A03);
        sbA0k.append(", dekParsingStrategy: ");
        sbA0k.append(this.A01);
        sbA0k.append(", dekParametersForNewKeys: ");
        sbA0k.append(this.A00);
        sbA0k.append(", variant: ");
        return AbstractC50864Ofz.A15(this.A02, sbA0k);
    }
}
