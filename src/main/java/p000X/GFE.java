package p000X;

/* loaded from: classes7.dex */
public final class GFE {
    public static final void A00(String str, int i) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "messenger_birthday_spark_viewer_click_event");
        if (!c62112rgA0A.isSampled() || str == null) {
            return;
        }
        c62112rgA0A.A0C();
        ERU eru = new ERU();
        ECF.A1M(C2KN.A04, eru);
        eru.A01(C2KO.A02, "minor_surface");
        eru.A01(EnumC131656Hr.A0D, "entry_point");
        c62112rgA0A.A7h(eru, "surface");
        ERV erv = new ERV();
        AbstractC22352AkD.A1A(C2KS.A0S, erv);
        C18O.A10(new ERY(), erv, C18O.A0c(str));
        ERW erw = new ERW();
        erw.A06("id", C18O.A0Z());
        erv.A02(erw, "message_thread");
        ERX erx = new ERX();
        erx.A06("absolute_position", C18N.A0l(i));
        erv.A02(erx, "ranking");
        c62112rgA0A.A7h(erv, "target");
        ERT ert = new ERT();
        ert.A01(C2KS.A13, C18M.A00(76));
        c62112rgA0A.A7h(ert, "action_context");
        c62112rgA0A.Beo();
    }
}
