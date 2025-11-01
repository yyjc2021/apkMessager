package p000X;

/* renamed from: X.J9t, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40324J9t {
    public int A00;
    public int A01;
    public int A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40324J9t) {
                C40324J9t c40324J9t = (C40324J9t) obj;
                if (this.A00 != c40324J9t.A00 || this.A01 != c40324J9t.A01 || this.A02 != c40324J9t.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((this.A00 * 31) + this.A01) * 31) + this.A02;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PageSelectedEvent(selectedPageIndex=");
        sbA0k.append(this.A00);
        sbA0k.append(", swipeOffsetX=");
        sbA0k.append(this.A01);
        sbA0k.append(", swipeOffsetY=");
        return AbstractC36440HSv.A0h(sbA0k, this.A02);
    }
}
