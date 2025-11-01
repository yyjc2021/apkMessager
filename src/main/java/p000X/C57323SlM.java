package p000X;

/* renamed from: X.SlM, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57323SlM {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public InterfaceC60095U7p A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C57323SlM) {
                C57323SlM c57323SlM = (C57323SlM) obj;
                if (!C24750yX.areEqual(this.A06, c57323SlM.A06) || this.A04 != c57323SlM.A04 || this.A02 != c57323SlM.A02 || this.A05 != c57323SlM.A05 || this.A03 != c57323SlM.A03 || Float.compare(this.A01, c57323SlM.A01) != 0 || Float.compare(this.A00, c57323SlM.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B(C18N.A01((((((((C18N.A06(this.A06) + this.A04) * 31) + this.A02) * 31) + this.A05) * 31) + this.A03) * 31, this.A01), this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ParagraphInfo(paragraph=");
        sbA0k.append(this.A06);
        sbA0k.append(", startIndex=");
        sbA0k.append(this.A04);
        sbA0k.append(AbstractC44809L6o.A00(32));
        sbA0k.append(this.A02);
        sbA0k.append(", startLineIndex=");
        sbA0k.append(this.A05);
        sbA0k.append(", endLineIndex=");
        sbA0k.append(this.A03);
        sbA0k.append(", top=");
        sbA0k.append(this.A01);
        sbA0k.append(", bottom=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }
}
