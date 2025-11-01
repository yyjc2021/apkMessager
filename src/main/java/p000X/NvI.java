package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Arrays;
import java.util.Map;

/* loaded from: classes9.dex */
public final class NvI implements InterfaceC30130E9q {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ BRR A01;
    public final /* synthetic */ C48407N3n A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ Map A05;

    public NvI(FbUserSession fbUserSession, BRR brr, C48407N3n c48407N3n, String str, String str2, Map map) {
        this.A02 = c48407N3n;
        this.A05 = map;
        this.A00 = fbUserSession;
        this.A03 = str;
        this.A04 = str2;
        this.A01 = brr;
    }

    @Override // p000X.InterfaceC30130E9q
    public void CNP(MI9 mi9) {
        MI9 mi92 = MI9.A0T;
        C48407N3n c48407N3n = this.A02;
        NPc nPcA0R = AbstractC44810L6p.A0R(c48407N3n.A03);
        String str = this.A03;
        if (mi9 == mi92) {
            Map map = this.A05;
            C24750yX.A0G(str, 0);
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(nPcA0R.A03), "client_purchase_gamingteamiap_cancel");
            if (c62112rgA0A.isSampled()) {
                String str2 = nPcA0R.A01;
                NPc.A04(c62112rgA0A, nPcA0R, str2);
                C45106LOx c45106LOxA00 = C45106LOx.A00(str2, str);
                c45106LOxA00.A06("app_id", C18O.A0c(nPcA0R.A00));
                AbstractC44810L6p.A1A(c45106LOxA00, c62112rgA0A);
                AbstractC22352AkD.A1E(c62112rgA0A, NPc.A00(map, true));
                c62112rgA0A.A7f("error_message", "User cancelled purchase");
                c62112rgA0A.Beo();
            }
        } else {
            nPcA0R.A07(mi9, str, "", this.A05);
        }
        c48407N3n.A07.C4g(this.A04, "User cancelled payment", C0RG.A0Y, "USER_INPUT");
        if (C18N.A1X(C1CO.A08(), 36320429596623211L) && Arrays.asList(MI9.A02, MI9.A0S, MI9.A0Q, MI9.A04, MI9.A09, MI9.A0A, MI9.A0E, MI9.A0I, MI9.A0J, MI9.A0M, MI9.A0N, MI9.A0H, MI9.A0L, MI9.A03).contains(mi9)) {
            this.A01.toString();
            AbstractC272018e.A05(147460);
        }
    }

    @Override // p000X.InterfaceC30130E9q
    public void CNR(BTM btm) {
        C48407N3n c48407N3n;
        String str;
        if (btm == null || btm.A00 == null || (str = btm.A01) == null) {
            c48407N3n = this.A02;
            AbstractC44810L6p.A0R(c48407N3n.A03).A07(null, this.A03, "Payment successful, but no purchase object in response. Game's subsequent consume call will fail.", this.A05);
        } else {
            Map map = this.A05;
            AbstractC93734aB.A1S(btm, "purchase_object", map);
            c48407N3n = this.A02;
            C0M4 c0m4 = c48407N3n.A03;
            NPc nPcA0R = AbstractC44810L6p.A0R(c0m4);
            String str2 = this.A03;
            C24750yX.A0G(str2, 1);
            C1NF c1nf = (C1NF) C273418w.A03(nPcA0R.A03);
            C1OD c1od = C1OD.A02;
            C62112rg c62112rgA00 = C1NF.A00(c1nf, c1od, "client_purchase_gamingteamiap_success");
            if (c62112rgA00.isSampled()) {
                String str3 = nPcA0R.A01;
                NPc.A04(c62112rgA00, nPcA0R, str3);
                C45106LOx c45106LOxA00 = C45106LOx.A00(str3, str2);
                c45106LOxA00.A06("purchase_token", C18O.A0c(str));
                NPc.A03(c45106LOxA00, c62112rgA00, nPcA0R, map, true);
                c62112rgA00.Beo();
            }
            NPc nPcA0R2 = AbstractC44810L6p.A0R(c0m4);
            C62112rg c62112rgA0K = AbstractC93734aB.A0K(c1od, C273418w.A03(nPcA0R2.A03), "client_create_instantgameiap_success");
            if (c62112rgA0K.isSampled()) {
                String str4 = nPcA0R2.A01;
                NPc.A04(c62112rgA0K, nPcA0R2, str4);
                AbstractC44810L6p.A1A(C45107LOy.A00(str4), c62112rgA0K);
                c62112rgA0K.Beo();
            }
        }
        c48407N3n.A07.CYG(C0RG.A0Y, btm != null ? btm.A00 : null, this.A04);
    }
}
