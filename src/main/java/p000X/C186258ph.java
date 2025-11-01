package p000X;

/* renamed from: X.8ph, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186258ph extends C0JW implements InterfaceC118405he {

    /* renamed from: $t */
    public final int f405$t;
    public final boolean A00;
    public final boolean A01;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C186258ph(int i) {
        this(false, false, 1);
        this.f405$t = i;
        if (i != 0) {
            this.f405$t = 1;
        } else {
            this.f405$t = 0;
            this(false, false, 0);
        }
        throw C0RU.createAndThrow();
    }

    public boolean equals(Object obj) {
        int i;
        switch (this.f405$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                break;
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                break;
            default:
                return super.equals(obj);
        }
        if (!(obj instanceof C186258ph)) {
            return false;
        }
        C186258ph c186258ph = (C186258ph) obj;
        return c186258ph.f405$t == i && this.A00 == c186258ph.A00 && this.A01 == c186258ph.A01;
    }

    public int hashCode() {
        switch (this.f405$t) {
            case 0:
            case 1:
                return (AbstractC56782gY.A02(this.A00) * 31) + AbstractC56782gY.A02(this.A01);
            default:
                return super.hashCode();
        }
    }

    public C186258ph(boolean z, boolean z2, int i) {
        this.f405$t = i;
        this.A00 = z;
        this.A01 = z2;
        if (i != 0) {
            if (!z && !z2) {
                throw AnonymousClass001.A0P("Invalid metadata if message isn't most recent SENT or SENDING message");
            }
        } else if (!z && !z2) {
            throw AnonymousClass001.A0P("Invalid metadata if message isn't most recent message nor the most recent message from others");
        }
    }
}
