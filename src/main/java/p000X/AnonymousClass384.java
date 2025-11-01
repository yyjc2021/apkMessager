package p000X;

/* renamed from: X.384, reason: invalid class name */
/* loaded from: classes2.dex */
public final class AnonymousClass384 extends AnonymousClass385 {
    public final int A00;
    public final int A01;
    public final String A02;
    public final int A03;
    public final Integer A04;

    public AnonymousClass384(Integer num, int i) {
        C24750yX.A0G(num, 1);
        this.A04 = num;
        this.A03 = i;
        this.A00 = i;
        this.A01 = i;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(MDp.__redex_internal_original_name);
        sbA0k.append(i);
        sbA0k.append('x');
        sbA0k.append(i);
        this.A02 = sbA0k.toString();
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AnonymousClass384) {
                AnonymousClass384 anonymousClass384 = (AnonymousClass384) obj;
                if (this.A04 != anonymousClass384.A04 || this.A03 != anonymousClass384.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AbstractC69173Eq.A00(this.A04) * 31) + this.A03;
    }

    public String toString() {
        return this.A02;
    }
}
