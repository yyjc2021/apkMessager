package p000X;

/* loaded from: classes8.dex */
public final class J9Q {
    public int A00;
    public InterfaceC44174KsI A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J9Q) {
                J9Q j9q = (J9Q) obj;
                if (this.A00 != j9q.A00 || !C24750yX.areEqual(this.A01, j9q.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, this.A00 * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PreviewPhotoGridItem(index=");
        sbA0k.append(this.A00);
        sbA0k.append(", previewPhotoResponse=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
