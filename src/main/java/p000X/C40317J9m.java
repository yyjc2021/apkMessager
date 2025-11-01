package p000X;

/* renamed from: X.J9m, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40317J9m {
    public EnumC40004IyT A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40317J9m) {
                C40317J9m c40317J9m = (C40317J9m) obj;
                if (!C24750yX.areEqual(this.A01, c40317J9m.A01) || !C24750yX.areEqual(this.A02, c40317J9m.A02) || this.A00 != c40317J9m.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A02, AbstractC93734aB.A03(this.A01)) + AnonymousClass001.A00(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MEmuProfilePhoto(id=");
        sbA0k.append(this.A01);
        sbA0k.append(", url=");
        sbA0k.append(this.A02);
        sbA0k.append(AbstractC165597oP.A00(29));
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
