package p000X;

/* renamed from: X.519 */
/* loaded from: classes4.dex */
public final class AnonymousClass519 {
    public C47963MrE A00;
    public C4N1 A01;
    public C157237Za A02;
    public boolean A03;
    public boolean A04;

    public boolean equals(Object obj) {
        if (!(obj instanceof AnonymousClass519)) {
            return false;
        }
        AnonymousClass519 anonymousClass519 = (AnonymousClass519) obj;
        return this.A01.equals(anonymousClass519.A01) && this.A02.equals(anonymousClass519.A02) && this.A00.equals(anonymousClass519.A00);
    }

    public int hashCode() {
        return C18N.A07(this.A00, AnonymousClass002.A03(this.A02, (this.A01.hashCode() + 31) * 31));
    }
}
