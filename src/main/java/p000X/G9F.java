package p000X;

/* loaded from: classes7.dex */
public final class G9F {
    public final C273418w A00 = AbstractC165607oQ.A0L();
    public volatile int A01 = -1;

    public final void A00(String str, int i) {
        if (this.A01 == str.hashCode()) {
            C0M4 c0m4 = this.A00.A00;
            C18N.A0W(c0m4).markerAnnotate(628370368, this.A01, "num_notifications_received", i);
            C18N.A0W(c0m4).markerPoint(628370368, this.A01, "notifications_fetch_end");
            C18N.A0W(c0m4).markerEnd(628370368, this.A01, (short) 2);
            this.A01 = -1;
        }
    }
}
