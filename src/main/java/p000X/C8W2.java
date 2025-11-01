package p000X;

/* renamed from: X.8W2, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8W2 {
    public C41681s6 A00;
    public C8W1 A01;

    public synchronized void A00(C41681s6 c41681s6) {
        this.A00 = c41681s6;
    }

    public synchronized void A01(C8W1 c8w1) {
        if (c8w1 != this.A01) {
            C41681s6 c41681s6 = this.A00;
            if (c41681s6.A02 != null) {
                c41681s6.A0T(new C52122Sr(new Object[]{c8w1}, 0), "updateState:DownloadButtonWrapper.onUpdateImageRequestAuthorization");
            }
            this.A01 = c8w1;
        }
    }
}
