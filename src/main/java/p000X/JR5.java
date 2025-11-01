package p000X;

/* loaded from: classes8.dex */
public final class JR5 {
    public InterfaceC12540aG A00;
    public J9W A01;

    public static final void A00(JR5 jr5, String str, int i) {
        EnumC77263iL enumC77263iL;
        C2ON c2on;
        C62112rg c62112rgA0A = C18O.A0A(jr5.A00, C18M.A00(212));
        if (c62112rgA0A.isSampled()) {
            C62112rg.A07(c62112rgA0A, "view_name", 39);
            C62112rg.A07(c62112rgA0A, "action_type", i);
            J9W j9w = jr5.A01;
            int iIntValue = j9w.A01.intValue();
            if (iIntValue == 0) {
                enumC77263iL = EnumC77263iL.A0G;
            } else if (iIntValue == 1) {
                enumC77263iL = EnumC77263iL.A0C;
            } else {
                if (iIntValue != 2) {
                    throw C18N.A16();
                }
                enumC77263iL = EnumC77263iL.A0L;
            }
            AbstractC93734aB.A1K(enumC77263iL, c62112rgA0A);
            int iIntValue2 = j9w.A00.intValue();
            if (iIntValue2 == 0) {
                c2on = C2ON.A0J;
            } else {
                if (iIntValue2 != 1) {
                    throw C18N.A16();
                }
                c2on = C2ON.A0K;
            }
            c62112rgA0A.A5q(c2on, "entry_point");
            if (str != null) {
                c62112rgA0A.A7f("prompt_id", str);
            }
            c62112rgA0A.Beo();
        }
    }
}
