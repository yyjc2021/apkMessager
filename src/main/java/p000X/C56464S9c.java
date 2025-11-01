package p000X;

/* renamed from: X.S9c */
/* loaded from: classes11.dex */
public final class C56464S9c extends AbstractC56470S9i {
    public static final Integer A02 = C0RG.A0j;
    public int A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (!(obj instanceof C56464S9c)) {
            return false;
        }
        C56464S9c c56464S9c = (C56464S9c) obj;
        return this.A00 == c56464S9c.A00 && this.A01 == c56464S9c.A01;
    }

    public int hashCode() {
        return ECK.A05(Integer.valueOf(this.A00), Boolean.valueOf(this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Int(");
        sbA0k.append(this.A00);
        AnonymousClass001.A1G(sbA0k);
        sbA0k.append(this.A01);
        return AnonymousClass001.A0e(")", sbA0k);
    }
}
