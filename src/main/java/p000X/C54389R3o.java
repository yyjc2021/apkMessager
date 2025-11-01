package p000X;

/* renamed from: X.R3o, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54389R3o implements C44Z {
    public Throwable A00;
    public boolean A01;
    public boolean A02;

    public final synchronized void A00() {
        this.A01 = true;
    }

    @Override // p000X.C44Z
    public synchronized void targetDestructed() {
        Throwable th;
        if (!this.A01 && (th = this.A00) != null) {
            throw C18N.A0r("Unhandled exception in thread pool", th);
        }
    }
}
