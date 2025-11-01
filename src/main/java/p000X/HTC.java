package p000X;

/* loaded from: classes8.dex */
public abstract class HTC {
    public static final void A00(String str, String str2, String str3, String str4, HTC htc) {
        C56332fO c56332fOA01 = htc.A01();
        if (C0JZ.A00(c56332fOA01)) {
            c56332fOA01.A0C("event", str);
            c56332fOA01.A0C("acl_error_message", str2);
            c56332fOA01.A0C(AbstractC93724aA.A00(12), str3);
            c56332fOA01.A0B("acl_version", 2L);
            AbstractC22363AkO.A19(c56332fOA01, "capability", 1);
            c56332fOA01.A0C("caller_context", str4);
            c56332fOA01.Beo();
        }
    }

    public C56332fO A01() {
        return new C56332fO(C18O.A0A(((C44064Kq4) this).A00, AbstractC76793hO.A00(166)), 58);
    }
}
