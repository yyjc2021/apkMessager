package p000X;

/* renamed from: X.1ax, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C32901ax extends C4AT {
    public final String A00;
    public final String A01;

    public C32901ax(String str, String str2) {
        this.A00 = str;
        if (str2 == null) {
            throw AnonymousClass001.A0R("Null version");
        }
        this.A01 = str2;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C4AT) {
                C32901ax c32901ax = (C32901ax) ((C4AT) obj);
                if (!this.A00.equals(c32901ax.A00) || !this.A01.equals(c32901ax.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((1000003 ^ this.A00.hashCode()) * 1000003) ^ this.A01.hashCode();
    }

    public String toString() {
        return AbstractC10760Rg.A12("LibraryVersion{libraryName=", this.A00, ", version=", this.A01, "}");
    }
}
