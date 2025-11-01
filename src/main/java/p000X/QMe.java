package p000X;

/* loaded from: classes10.dex */
public final class QMe {
    public final /* synthetic */ P5B A00;

    public QMe(P5B p5b) {
        this.A00 = p5b;
    }

    public void A00(String str) {
        C18960nH.A0N("TAG", "Error sending msg %s", str);
        P5A p5a = (P5A) this.A00;
        p5a.A01.get();
        if (C18N.A1X(C1CO.A0B(p5a.A00, 0), 36311015025805340L)) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "cvc_v3_mqtt_event");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("name", "mqtt_publish_failed");
                c62112rgA0A.A7f("error_msg", str);
                c62112rgA0A.Beo();
            }
        }
    }
}
