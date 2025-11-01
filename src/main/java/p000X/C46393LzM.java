package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.LzM, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46393LzM extends AbstractC46396LzQ {
    public static final C46393LzM A00 = new C46393LzM();

    public C46393LzM() {
        super("push_token_registration_end");
        ((AbstractC46396LzQ) this).A00 = (short) 2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof C46393LzM);
    }

    public int hashCode() {
        return -1760110706;
    }

    public String toString() {
        return "TokenRegistrationSuccess";
    }
}
