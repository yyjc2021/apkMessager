package p000X;

import android.content.Context;

/* loaded from: classes9.dex */
public abstract class NMR {
    public static final void A00(C46101LqC c46101LqC, NG9 ng9, String str) {
        NOT notA00 = NOT.A00();
        Context context = ng9.A00;
        C48213Mw2 c48213Mw2 = ng9.A07;
        C99424kh c99424kh = ng9.A0D;
        notA00.A07(ng9.A01, N4V.A00(context, c46101LqC, c48213Mw2, c99424kh, null, str, NQJ.A00(c48213Mw2, c99424kh).value));
    }

    public static final void A01(NG9 ng9, String str) {
        C24750yX.A0G(ng9, 0);
        C03R c03rA17 = C18N.A17("FETCH_PAN_CREDENTIAL_ID", str);
        C03R c03rA172 = C18N.A17("FETCH_PAN_PROOF_TYPE", "CVV");
        C48688NKo c48688NKo = ng9.A07.A06.A00;
        A00(new C46101LqC(null, null, null, null, null, null, null, null, null, null, C05A.A05(NEQ.A00.A00(ng9, null), AbstractC165637oT.A10("bio_type", C48688NKo.A00(c48688NKo), c03rA17, c03rA172, C18N.A17("bio_permission", C48688NKo.A01(c48688NKo)))), false), ng9, "FETCH_ENCRYPTED_PAN_INIT");
    }

    public static final void A02(NG9 ng9, String str, long j) {
        C24750yX.A0G(ng9, 0);
        C03R c03rA17 = C18N.A17("FETCH_PAN_CREDENTIAL_ID", str);
        C03R c03rA172 = C18N.A17("FETCH_PAN_PROOF_TYPE", "CVV");
        C48688NKo c48688NKo = ng9.A07.A06.A00;
        A00(new C46101LqC(null, null, null, null, null, null, null, null, null, null, C05A.A05(NEQ.A00.A00(ng9, null), C05A.A0D(c03rA17, c03rA172, C18N.A17("bio_permission", C48688NKo.A01(c48688NKo)), C18N.A17("bio_type", C48688NKo.A00(c48688NKo)), C18N.A17("FETCH_PAN_DURATION", String.valueOf(j)))), false), ng9, "FETCH_ENCRYPTED_PAN_SUCCESS");
    }

    public static final void A03(NG9 ng9, String str, String str2) {
        C24750yX.A0G(ng9, 0);
        C03R c03rA17 = C18N.A17("FETCH_PAN_CREDENTIAL_ID", str);
        C03R c03rA172 = C18N.A17("FETCH_PAN_PROOF_TYPE", "CVV");
        C48688NKo c48688NKo = ng9.A07.A06.A00;
        A00(new C46101LqC(null, null, null, null, null, null, null, null, null, null, C05A.A05(NEQ.A00.A00(ng9, null), C05A.A0D(c03rA17, c03rA172, C18N.A17("bio_permission", C48688NKo.A01(c48688NKo)), C18N.A17("bio_type", C48688NKo.A00(c48688NKo)), C18N.A17("ERROR_MSG", str2))), false), ng9, "FETCH_ENCRYPTED_PAN_FAIL");
    }
}
