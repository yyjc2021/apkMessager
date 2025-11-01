package p000X;

/* renamed from: X.GJv */
/* loaded from: classes7.dex */
public final class C34360GJv {
    public final C273418w A00 = C273518x.A00(68283);
    public final C273418w A01 = ECG.A0G();

    public static void A00(C34360GJv c34360GJv, Enum r2) {
        c34360GJv.A01(r2.name());
    }

    public final void A01(String str) {
        C24750yX.A0G(str, 0);
        C35291fi c35291fiA08 = ECH.A08(this.A01);
        if (EPR.A00 == null) {
            synchronized (EPR.class) {
                if (EPR.A00 == null) {
                    EPR.A00 = new EPR(c35291fiA08);
                }
            }
        }
        EPR epr = EPR.A00;
        C2R7 c2r7A0H = ECF.A0H("click");
        c2r7A0H.A0E("pigeon_reserved_keyword_module", "thread");
        c2r7A0H.A0E("pigeon_reserved_keyword_obj_type", AbstractC76793hO.A00(438));
        c2r7A0H.A0E("pigeon_reserved_keyword_obj_id", str);
        epr.A03(c2r7A0H);
    }
}
