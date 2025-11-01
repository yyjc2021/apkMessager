package p000X;

/* renamed from: X.8CO */
/* loaded from: classes5.dex */
public abstract class C8CO {
    public static final C189508wH A00(C80113nm c80113nm) {
        C24750yX.A0G(c80113nm, 0);
        C189508wH c189508wH = (C189508wH) ((C80023nd) c80113nm.AqB().invoke()).A00(C189508wH.class);
        return c189508wH == null ? new C189508wH(false, false, false) : c189508wH;
    }

    public static final C189508wH A01(C80023nd c80023nd) {
        C24750yX.A0G(c80023nd, 0);
        C189508wH c189508wH = (C189508wH) c80023nd.A00(C189508wH.class);
        if (c189508wH != null) {
            return c189508wH;
        }
        if (c80023nd == C80023nd.A02) {
            return new C189508wH(false, false, false);
        }
        throw AnonymousClass001.A0P("CommonUiState == null && RpState !== CALL_ENDED_RP_STATE");
    }
}
