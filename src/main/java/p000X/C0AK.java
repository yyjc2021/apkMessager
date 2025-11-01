package p000X;

import java.io.Serializable;

/* renamed from: X.0AK */
/* loaded from: classes.dex */
public final class C0AK implements Serializable {
    public final Throwable exception;

    public boolean equals(Object obj) {
        return (obj instanceof C0AK) && C24750yX.areEqual(this.exception, ((C0AK) obj).exception);
    }

    public int hashCode() {
        return this.exception.hashCode();
    }

    public C0AK(Throwable th) {
        this.exception = th;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Failure(");
        return AnonymousClass001.A0a(this.exception, sbA0k);
    }
}
