package p000X;

/* renamed from: X.0lE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C17880lE {
    public static final C17880lE A01 = new C17880lE("");
    public final String A00;

    public boolean equals(Object obj) {
        return this == obj || (obj != null && getClass() == obj.getClass() && this.A00.equals(((C17880lE) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return this.A00;
    }

    public C17880lE(String str) {
        if (str.contains(":")) {
            throw AnonymousClass001.A0L("Invalid name");
        }
        this.A00 = str;
    }
}
