package p000X;

/* renamed from: X.9HJ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9HJ extends C0JW {
    public int A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9HJ) {
                C9HJ c9hj = (C9HJ) obj;
                if (!C24750yX.areEqual(this.A04, c9hj.A04) || !C24750yX.areEqual(this.A02, c9hj.A02) || !C24750yX.areEqual(this.A03, c9hj.A03) || !C24750yX.areEqual(this.A01, c9hj.A01) || this.A00 != c9hj.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A01, (((AbstractC93734aB.A03(this.A04) + C18P.A05(this.A02)) * 31) + AbstractC93734aB.A04(this.A03)) * 31) + this.A00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MessageInfo(source=");
        sbA0k.append(this.A04);
        sbA0k.append(", messageText=");
        sbA0k.append(this.A02);
        sbA0k.append(AbstractC36434HSp.A00(68));
        sbA0k.append(this.A03);
        sbA0k.append(", messageOtid=");
        sbA0k.append(this.A01);
        sbA0k.append(AnonymousClass000.A00(86));
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }
}
