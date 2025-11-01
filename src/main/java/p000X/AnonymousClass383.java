package p000X;

/* renamed from: X.383, reason: invalid class name */
/* loaded from: classes2.dex */
public final class AnonymousClass383 extends AnonymousClass385 {
    public final int A00;
    public final Integer A01;
    public final String A02;
    public final AnonymousClass431 A03;
    public final Integer A04;

    public AnonymousClass383(AnonymousClass431 anonymousClass431, Integer num, Integer num2) {
        C24750yX.A0G(num, 1);
        this.A04 = num;
        this.A03 = anonymousClass431;
        this.A01 = num2;
        int i = anonymousClass431.A01;
        int i2 = anonymousClass431.A00;
        this.A00 = Math.max(i, i2);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(MDp.__redex_internal_original_name);
        sbA0k.append(i);
        sbA0k.append('x');
        sbA0k.append(i2);
        this.A02 = sbA0k.toString();
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AnonymousClass383) {
                AnonymousClass383 anonymousClass383 = (AnonymousClass383) obj;
                if (this.A04 != anonymousClass383.A04 || !C24750yX.areEqual(this.A03, anonymousClass383.A03) || !C24750yX.areEqual(this.A01, anonymousClass383.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A03, AbstractC69173Eq.A00(this.A04) * 31) + AnonymousClass001.A00(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A02);
        sbA0k.append('_');
        return AnonymousClass001.A0b(this.A01, sbA0k);
    }
}
