package p000X;

/* renamed from: X.0Ec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC08200Ec {
    public static final C03L A00 = new C03L("^(.*?)(\\.config\\.(x86|x86_64|armeabi_v7a|arm64_v8a))$");

    public static final String A00(String str) {
        C18510mM c18510mM;
        C18610mX c18610mXA09;
        String str2;
        String str3 = str;
        C10610Qo c10610QoA00 = C03L.A00(str, A00);
        if (c10610QoA00 != null && (c18510mM = c10610QoA00.A02) != null && (c18610mXA09 = c18510mM.A09(1)) != null && (str2 = c18610mXA09.A00) != null) {
            str3 = str2;
        }
        C02E c02eA00 = AbstractC08210Ed.A00(str);
        return C02G.A01(C02A.A03.A00().A00, c02eA00 == C02E.A03 ? C0RG.A00 : C0RG.A01, str3);
    }
}
