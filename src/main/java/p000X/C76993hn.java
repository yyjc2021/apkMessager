package p000X;

import java.util.concurrent.CancellationException;

/* renamed from: X.3hn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C76993hn extends CancellationException {
    public final transient InterfaceC880948m A00;

    public C76993hn(String str, Throwable th, InterfaceC880948m interfaceC880948m) {
        super(str);
        this.A00 = interfaceC880948m;
        if (th != null) {
            initCause(th);
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C76993hn)) {
            return false;
        }
        C76993hn c76993hn = (C76993hn) obj;
        return C24750yX.areEqual(c76993hn.getMessage(), getMessage()) && C24750yX.areEqual(c76993hn.A00, this.A00) && C24750yX.areEqual(c76993hn.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public int hashCode() {
        String message = getMessage();
        C24750yX.A0F(message);
        int iHashCode = ((message.hashCode() * 31) + this.A00.hashCode()) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(super.toString());
        sbA0k.append("; job=");
        return AnonymousClass001.A0b(this.A00, sbA0k);
    }
}
