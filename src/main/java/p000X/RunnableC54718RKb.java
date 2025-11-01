package p000X;

/* renamed from: X.RKb, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54718RKb implements Runnable {
    public static final String __redex_internal_original_name = "Loader$ReleaseTask";
    public RIF A00;

    @Override // java.lang.Runnable
    public void run() {
        RIF rif = this.A00;
        for (C54676RIa c54676RIa : rif.A0Y) {
            C54676RIa.A01(c54676RIa, true);
            InterfaceC55890Rrr interfaceC55890Rrr = c54676RIa.A09;
            if (interfaceC55890Rrr != null) {
                interfaceC55890Rrr.Cmk(c54676RIa.A0O);
                c54676RIa.A09 = null;
                c54676RIa.A07 = null;
            }
        }
        C52562PpV c52562PpV = rif.A0D;
        InterfaceC55963RtL interfaceC55963RtL = c52562PpV.A00;
        if (interfaceC55963RtL != null) {
            interfaceC55963RtL.release();
            c52562PpV.A00 = null;
        }
        c52562PpV.A01 = null;
    }
}
