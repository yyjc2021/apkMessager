package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.LzL, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46392LzL extends AbstractC46396LzQ {
    public static final C46392LzL A00 = new C46392LzL();

    public C46392LzL() {
        super("push_token_registration_end");
        ((AbstractC46396LzQ) this).A00 = (short) 3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof C46392LzL);
    }

    public int hashCode() {
        return -979515115;
    }

    public String toString() {
        return "TokenRegistrationFailure";
    }
}
