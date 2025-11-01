package p000X;

/* renamed from: X.QQf, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53591QQf {
    public final QRP A00;
    public final Class A01;

    public C53591QQf(QRP keySerializationClass, Class serializationIdentifier) {
        this.A01 = serializationIdentifier;
        this.A00 = keySerializationClass;
    }

    public boolean equals(Object o) {
        if (!(o instanceof C53591QQf)) {
            return false;
        }
        C53591QQf c53591QQf = (C53591QQf) o;
        return c53591QQf.A01.equals(this.A01) && c53591QQf.A00.equals(this.A00);
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A01, this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A01.getSimpleName());
        sbA0k.append(", object identifier: ");
        return AnonymousClass001.A0b(this.A00, sbA0k);
    }
}
