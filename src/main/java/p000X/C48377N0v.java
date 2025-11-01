package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.N0v, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48377N0v {
    public C0M4 A00;
    public C0M4 A01;
    public C1Ae A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public MRK A07;

    public static final void A00(FbUserSession fbUserSession, InterfaceC50527OWy interfaceC50527OWy, InterfaceC50473OUk interfaceC50473OUk, C48377N0v c48377N0v, String str, String str2, boolean z) {
        C2AH c2ahAJ9 = interfaceC50473OUk.AJ9();
        C273418w.A07(c48377N0v.A03).A06(new OFW(fbUserSession, new C45189LWj(fbUserSession, interfaceC50527OWy, interfaceC50473OUk, c48377N0v, str, str2, z), c48377N0v, c2ahAJ9, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(InterfaceC50527OWy interfaceC50527OWy, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        boolean z;
        MRK mrk = this.A07;
        if (mrk != null) {
            mrk.A00 = 1;
        }
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A06);
        if (C18N.A1X(C1CO.A0A(fbUserSessionA04), 36320429594263885L)) {
            C1BN.A0A();
            z = C18N.A1X(C1CO.A08(), 2342163438807236937L) ? false : true;
        }
        A00(fbUserSessionA04, interfaceC50527OWy, new C49792Nyv(this, str, str2, str3, str4, str5, str6, str7, str8, str9, z), this, str, null, true);
    }
}
