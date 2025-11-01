package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B6O extends AbstractC26070CQn {
    public static final B6O A00 = new B6O();

    public B6O() {
        this.A00 = C18M.A00(1688);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof B6O);
    }

    public int hashCode() {
        return 596606460;
    }

    public String toString() {
        return "CoinFlip";
    }
}
