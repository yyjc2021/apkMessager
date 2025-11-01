package p000X;

/* renamed from: X.35d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C676835d extends C4DT {
    public final C1a1 A00 = (C1a1) C272118f.A01(68472);

    public C28051Cd A00(String str) {
        C32471a2 c32471a2A00 = this.A00.A00();
        String str2 = c32471a2A00.A01;
        String str3 = str2 != null ? str2 : "__out_of_scope__";
        String str4 = str3;
        String str5 = c32471a2A00.A00;
        if (str5 != null) {
            str4 = str5;
        }
        if (str3.equals("__out_of_scope__") && !str4.equals(str3)) {
            str3 = str4;
        }
        return C18O.A0K(new C28051Cd(C4DT.A01, AbstractC10760Rg.A0c(str4, str3, '/', '/')), str);
    }
}
