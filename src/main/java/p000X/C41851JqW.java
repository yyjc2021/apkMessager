package p000X;

/* renamed from: X.JqW */
/* loaded from: classes8.dex */
public final class C41851JqW {
    public final C273418w A02 = C273518x.A00(115180);
    public final C273418w A00 = C273518x.A00(16702);
    public final C273418w A01 = AbstractC165607oQ.A0L();

    public static final void A00(C41851JqW c41851JqW, String str, String str2, String str3, String str4, int i, short s) {
        int i2;
        if (C24750yX.areEqual(str2, "in")) {
            i2 = 238948794;
        } else if (!C24750yX.areEqual(str2, "out")) {
            return;
        } else {
            i2 = 238956836;
        }
        Integer numValueOf = Integer.valueOf(i2);
        if (numValueOf != null) {
            c41851JqW.A01(str, str2, str3, str4, numValueOf.intValue(), i, s);
            if (C24750yX.areEqual(str2, "in")) {
                c41851JqW.A01(str, str2, str3, str4, 238958692, i, s);
            }
        }
    }

    private final void A01(String str, String str2, String str3, String str4, int i, int i2, short s) {
        C0M4 c0m4 = this.A01.A00;
        C18N.A0W(c0m4).markerAnnotate(i, i2, "OPT_IN_FLOW_TYPE_KEY", str);
        C18N.A0W(c0m4).markerAnnotate(i, i2, "REQUESTED_FLOW_TYPE_KEY", str2);
        if (str3 != null) {
            C18N.A0W(c0m4).markerAnnotate(i, i2, "NEW_FLOW_TYPE_KEY", str3);
        }
        C18N.A0W(c0m4).markerAnnotate(i, i2, AbstractC22351AkC.A00(296), str4);
        C18N.A0W(c0m4).markerEnd(i, i2, s);
    }
}
