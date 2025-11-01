package p000X;

/* renamed from: X.562, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass562 {
    public boolean A00 = false;
    public final /* synthetic */ C30641Ov A01;

    public AnonymousClass562(C30641Ov c30641Ov) {
        this.A01 = c30641Ov;
    }

    public void A00() {
        C30641Ov c30641Ov = this.A01;
        synchronized (c30641Ov) {
            c30641Ov.notifyAll();
        }
    }
}
