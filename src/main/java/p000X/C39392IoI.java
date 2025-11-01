package p000X;

/* renamed from: X.IoI, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39392IoI extends AbstractC40091J0f {
    public float A00;
    public float A01;
    public int A02;
    public int A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39392IoI) {
                C39392IoI c39392IoI = (C39392IoI) obj;
                if (Float.compare(this.A00, c39392IoI.A00) != 0 || Float.compare(this.A01, c39392IoI.A01) != 0 || this.A03 != c39392IoI.A03 || this.A02 != c39392IoI.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((C18N.A01(AbstractC36435HSq.A09(this.A00), this.A01) + this.A03) * 31) + this.A02;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Card(cornerRadius=");
        sbA0k.append(this.A00);
        sbA0k.append(", shadowRadius=");
        sbA0k.append(this.A01);
        sbA0k.append(", shadowColor=");
        sbA0k.append(this.A03);
        sbA0k.append(", backgroundColor=");
        return AbstractC36440HSv.A0h(sbA0k, this.A02);
    }
}
