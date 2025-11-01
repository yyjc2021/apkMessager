package p000X;

/* loaded from: classes9.dex */
public abstract class NHJ {
    public static void A00(String str, String str2, String str3, Throwable th) {
        A02(AbstractC10760Rg.A0Z(str, str2), str3, th);
    }

    public static void A01(String str, String str2, Throwable th) {
        A02(AbstractC10760Rg.A0Z(NP9.A0P, str), str2, th);
    }

    public static final void A02(String str, String str2, Throwable th) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(str2, 1);
        C0NX c0nxA0X = C18P.A0X();
        C18960nH.A0H("BugReporterErrorReporter", str2, th);
        InterfaceC09250Jq interfaceC09250JqACl = c0nxA0X.ACl(str, 30545840);
        interfaceC09250JqACl.A8c("message", str2);
        if (th != null) {
            interfaceC09250JqACl.CxF(th);
        }
        interfaceC09250JqACl.report();
    }
}
