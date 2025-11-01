package p000X;

/* renamed from: X.3KW, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3KW {
    public static final C273418w A00 = C273518x.A00(16518);

    public static final void A00(String str, String str2, String str3, String str4, Throwable th) {
        C24750yX.A0G(str, 0);
        C56332fO c56332fO = new C56332fO(C18O.A0A(C273418w.A03(A00), "composer_telemetry"), 41);
        if (C0JZ.A00(c56332fO)) {
            c56332fO.A0C("creation_session_id", str);
            c56332fO.A0C("call_site", str2);
            c56332fO.A0C("event", str3);
            c56332fO.A0C(AbstractC76793hO.A00(149), str4);
            c56332fO.A0C(AbstractC93724aA.A00(78), th != null ? AbstractC059703u.A00(th) : null);
            c56332fO.Beo();
        }
    }
}
