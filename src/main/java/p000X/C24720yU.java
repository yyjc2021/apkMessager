package p000X;

/* renamed from: X.0yU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C24720yU implements Comparable {
    public String A00;
    public String A01;
    public String[] A02;

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C24720yU)) {
            return false;
        }
        return this.A00.equals(((C24720yU) obj).A00);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.A00.compareTo(((C24720yU) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
