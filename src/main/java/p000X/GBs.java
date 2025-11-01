package p000X;

/* loaded from: classes7.dex */
public final class GBs {
    public final C273418w A00 = AbstractC165607oQ.A0L();

    public final void A00(String str) {
        C0M4 c0m4 = this.A00.A00;
        if (C18N.A0W(c0m4).isMarkerOn(5505176)) {
            return;
        }
        C18N.A0W(c0m4).markerStart(5505176);
        C18N.A0W(c0m4).markerAnnotate(5505176, "entry", str);
    }

    public final void A01(short s) {
        C0M4 c0m4 = this.A00.A00;
        if (C18N.A0W(c0m4).isMarkerOn(5505176)) {
            C18N.A0W(c0m4).markerAnnotate(5505176, "result_id", (int) s);
            C18N.A0W(c0m4).markerEnd(5505176, s);
        }
    }
}
