package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BRY extends C0JW {
    public static final BRY A02;
    public float A00;
    public AnonymousClass395 A01;

    static {
        AnonymousClass395 anonymousClass395 = AnonymousClass395.A1g;
        BRY bry = new BRY();
        bry.A01 = anonymousClass395;
        bry.A00 = 0.0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = bry;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BRY) {
                BRY bry = (BRY) obj;
                if (this.A01 != bry.A01 || Float.compare(this.A00, bry.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A01) + Float.floatToIntBits(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("OdinLidResult(label=");
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC44809L6o.A00(77));
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }
}
