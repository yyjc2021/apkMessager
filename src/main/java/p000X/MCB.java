package p000X;

/* loaded from: classes9.dex */
public final class MCB extends O6K {
    public String A00;

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0009, code lost:
    
        r1 = r4.A00;
        r3 = (r0 = ((p000X.MCB) r5).A00).length();
     */
    @Override // java.lang.Comparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        String str;
        String str2;
        O6K o6k = (O6K) obj;
        int iA01 = o6k.A01();
        int length = 3;
        return (3 == iA01 && (length = str.length()) == iA01) ? str.compareTo(str2) : length - iA01;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.A00.equals(((MCB) obj).A00);
    }

    public final int hashCode() {
        return AbstractC93744aC.A03(AbstractC165607oQ.A11(), this.A00);
    }

    public final String toString() {
        return AbstractC10760Rg.A0k("\"", this.A00, "\"");
    }
}
