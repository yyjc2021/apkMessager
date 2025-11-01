package p000X;

/* renamed from: X.QQc, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53589QQc {
    public Object A00;
    public Object A01;

    public boolean equals(Object obj) {
        if (!(obj instanceof C82663sU)) {
            return false;
        }
        C82663sU c82663sU = (C82663sU) obj;
        Object obj2 = c82663sU.A00;
        Object obj3 = this.A00;
        if (obj2 != obj3 && (obj2 == null || !obj2.equals(obj3))) {
            return false;
        }
        Object obj4 = c82663sU.A01;
        Object obj5 = this.A01;
        return obj4 == obj5 || (obj4 != null && obj4.equals(obj5));
    }

    public int hashCode() {
        return AnonymousClass001.A00(this.A00) ^ AbstractC93734aB.A02(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Pair{");
        sbA0k.append(this.A00);
        sbA0k.append(" ");
        return AbstractC165637oT.A0v(this.A01, sbA0k);
    }
}
