package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JWP {
    public static final JWP A02;
    public SY2 A00;
    public String A01;

    static {
        JWP jwp = new JWP();
        jwp.A00 = null;
        jwp.A01 = "___NOT_AN_ICON";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = jwp;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof JWP)) {
            return false;
        }
        JWP jwp = (JWP) obj;
        return AbstractC57752iI.A00(jwp.A00, this.A00) && AbstractC57752iI.A00(jwp.A01, this.A01);
    }
}
