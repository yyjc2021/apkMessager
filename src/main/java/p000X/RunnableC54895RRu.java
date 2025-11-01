package p000X;

/* renamed from: X.RRu */
/* loaded from: classes10.dex */
public final class RunnableC54895RRu implements Runnable {
    public static final String __redex_internal_original_name = "VideoRealtimeMsgPipe$setupHandler$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C53506QKr A01;

    public RunnableC54895RRu(C53506QKr c53506QKr, int i) {
        this.A01 = c53506QKr;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        QMe qMe;
        C53506QKr c53506QKr = this.A01;
        C52540Pp9 c52540Pp9 = (C52540Pp9) c53506QKr.A07.remove(Integer.valueOf(this.A00));
        if (c52540Pp9 == null || (qMe = c52540Pp9.A02) == null) {
            return;
        }
        long jA01 = C273418w.A01(c53506QKr.A05) - c52540Pp9.A00;
        P5A p5a = (P5A) qMe.A00;
        p5a.A01.get();
        if (C18N.A1X(C1CO.A0A(p5a.A00), 36311015025805340L)) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "cvc_v3_mqtt_event");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("name", "mqtt_response_timeout");
                c62112rgA0A.A6X("duration_ms", Long.valueOf(jA01));
                c62112rgA0A.Beo();
            }
        }
    }
}
