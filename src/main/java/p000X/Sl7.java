package p000X;

/* loaded from: classes11.dex */
public final class Sl7 {
    public int A00;
    public int A01;
    public UA9 A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Sl7) {
                Sl7 sl7 = (Sl7) obj;
                if (!C24750yX.areEqual(this.A02, sl7.A02) || this.A01 != sl7.A01 || this.A00 != sl7.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((C18N.A06(this.A02) + this.A01) * 31) + this.A00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ParagraphIntrinsicInfo(intrinsics=");
        sbA0k.append(this.A02);
        sbA0k.append(", startIndex=");
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC44809L6o.A00(32));
        return AbstractC36440HSv.A0h(sbA0k, this.A00);
    }
}
