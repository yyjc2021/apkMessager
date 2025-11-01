package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C3J extends C3N {
    public static final C3J A00 = new C3J();

    public C3J() {
        this.A00 = "Init";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof C3J);
    }

    public int hashCode() {
        return 538098608;
    }

    public String toString() {
        return "Init";
    }
}
