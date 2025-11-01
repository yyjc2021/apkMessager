package p000X;

/* renamed from: X.N2e, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48391N2e {
    public final String A00;

    public AbstractC48391N2e(String str) {
        this.A00 = str;
    }

    public Object A00() {
        return this instanceof LNB ? ((LNB) this).A00 : this instanceof LNC ? ((LNC) this).A00 : this instanceof LNA ? ((LNA) this).A00 : this instanceof LN9 ? Integer.valueOf(((LN9) this).A00) : Boolean.valueOf(((LN8) this).A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        return ((this.A00.hashCode() + 37) * 37) + (this instanceof LNC ? C18P.A05(((LNC) this).A00) : this instanceof LNB ? AnonymousClass001.A00(((LNB) this).A00) : this instanceof LNA ? AnonymousClass001.A00(((LNA) this).A00) : this instanceof LN9 ? ((LN9) this).A00 : ((LN8) this).A00);
    }

    public String toString() {
        Object objA00 = A00();
        if (objA00 == null) {
            return null;
        }
        return objA00.toString();
    }
}
