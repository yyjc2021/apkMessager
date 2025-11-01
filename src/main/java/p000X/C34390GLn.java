package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.GLn */
/* loaded from: classes7.dex */
public final class C34390GLn {
    public static final void A00(FbUserSession fbUserSession, boolean z, String str) {
        C62112rg c62112rgA0A = C18O.A0A(C18P.A0J(fbUserSession), C18M.A00(1686));
        if (c62112rgA0A.isSampled()) {
            C62112rg.A06(c62112rgA0A, "biim_tools_tab");
            ES9 es9 = new ES9();
            es9.A07("type", str);
            ECH.A1F(es9, z);
            C62112rg.A03(es9, c62112rgA0A, fbUserSession);
        }
    }

    public static final void A01(FbUserSession fbUserSession, boolean z, String str) {
        C62112rg c62112rgA0A = C18O.A0A(C18P.A0J(fbUserSession), C18M.A00(1687));
        if (c62112rgA0A.isSampled()) {
            C62112rg.A06(c62112rgA0A, "biim_tools_tab");
            ESA esa = new ESA();
            esa.A07("type", str);
            ECH.A1F(esa, z);
            C62112rg.A03(esa, c62112rgA0A, fbUserSession);
        }
    }
}
