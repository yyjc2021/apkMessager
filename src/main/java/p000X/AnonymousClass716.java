package p000X;

/* renamed from: X.716, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass716 extends C0JW implements InterfaceC21900AcK {
    public final C186398pv A00;
    public final String A01;
    public final String A02;
    public final boolean A03;

    public AnonymousClass716(C186398pv c186398pv, String str, String str2, boolean z) {
        this.A00 = c186398pv;
        this.A01 = str;
        this.A03 = z;
        this.A02 = str2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AnonymousClass716) {
                AnonymousClass716 anonymousClass716 = (AnonymousClass716) obj;
                if (!C24750yX.areEqual(this.A00, anonymousClass716.A00) || !C24750yX.areEqual(this.A01, anonymousClass716.A01) || this.A03 != anonymousClass716.A03 || !C24750yX.areEqual(this.A02, anonymousClass716.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(((AnonymousClass001.A00(this.A00) * 31) + C18P.A05(this.A01)) * 31, this.A03) + AbstractC93734aB.A04(this.A02);
    }

    public AnonymousClass716() {
        this(null, null, null, false);
    }
}
