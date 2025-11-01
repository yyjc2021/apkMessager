package p000X;

/* renamed from: X.ADe, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21223ADe implements InterfaceC21880Abz {
    public String A00;
    public String A01;
    public String A02;
    public boolean A03;
    public boolean A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C21223ADe) {
                C21223ADe c21223ADe = (C21223ADe) obj;
                if (!C24750yX.areEqual(this.A00, c21223ADe.A00) || !C24750yX.areEqual(this.A01, c21223ADe.A01) || !C24750yX.areEqual(this.A02, c21223ADe.A02) || this.A03 != c21223ADe.A03 || this.A04 != c21223ADe.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A02(C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))), this.A03), this.A04);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ExpressionListHeaderViewState{effectCreatorName=");
        sbA0k.append(this.A00);
        sbA0k.append(", effectHeaderName=");
        sbA0k.append(this.A01);
        sbA0k.append(", effectItemName=");
        sbA0k.append(this.A02);
        sbA0k.append(", isHeaderVisible=");
        sbA0k.append(this.A03);
        sbA0k.append(", isTextVisible=");
        return AbstractC165647oU.A0c(sbA0k, this.A04);
    }
}
