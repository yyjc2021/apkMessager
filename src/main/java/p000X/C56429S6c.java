package p000X;

/* renamed from: X.S6c, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56429S6c extends SZ6 {
    public float A00;
    public float A01;
    public int A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C56429S6c) {
                C56429S6c c56429S6c = (C56429S6c) obj;
                if (this.A01 != c56429S6c.A01 || this.A00 != c56429S6c.A00 || this.A02 != c56429S6c.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C18N.A01(AbstractC36435HSq.A09(this.A01), this.A00) + this.A02) * 31 * 31;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Stroke(width=");
        sbA0k.append(this.A01);
        sbA0k.append(", miter=");
        sbA0k.append(this.A00);
        sbA0k.append(", cap=");
        sbA0k.append((Object) (this.A02 == 0 ? "Butt" : "Square"));
        sbA0k.append(", join=");
        sbA0k.append((Object) "Miter");
        sbA0k.append(", pathEffect=");
        return AnonymousClass001.A0a(null, sbA0k);
    }
}
