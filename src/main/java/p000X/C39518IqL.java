package p000X;

/* renamed from: X.IqL, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39518IqL extends AbstractC40110J0z {
    public int A00;
    public int A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39518IqL) {
                C39518IqL c39518IqL = (C39518IqL) obj;
                if (!C24750yX.areEqual(this.A02, c39518IqL.A02) || this.A01 != c39518IqL.A01 || this.A00 != c39518IqL.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC93734aB.A03(this.A02) + this.A01) * 31) + this.A00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("EditVideo(mediaUrl=");
        sbA0k.append(this.A02);
        sbA0k.append(", mediaWidth=");
        sbA0k.append(this.A01);
        sbA0k.append(", mediaHeight=");
        return AbstractC36440HSv.A0h(sbA0k, this.A00);
    }
}
