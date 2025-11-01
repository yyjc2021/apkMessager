package p000X;

import com.facebook.zero.sdk.json.JSONObjectImpl;
import java.io.IOException;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tmg, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59344Tmg implements InterfaceC60130U9u {
    public final TCA A00;
    public final C57704Ste A01;
    public final C30471Nz A02;
    public final C1O3 A03;
    public final C3IV A04;
    public final C58519TKp A05;
    public final C3I1 A06;

    public C59344Tmg(TCA tca, C57704Ste c57704Ste, C30471Nz c30471Nz, C3IV c3iv, C58519TKp c58519TKp, C3I1 c3i1, C1O3 c1o3) {
        this.A02 = c30471Nz;
        this.A04 = c3iv;
        this.A00 = tca;
        this.A06 = c3i1;
        this.A01 = c57704Ste;
        this.A05 = c58519TKp;
        this.A03 = c1o3;
    }

    public static C1O0 A00(TCA tca, C57704Ste c57704Ste, C30471Nz c30471Nz, C1O3 c1o3) {
        C72403Ug c72403UgA00;
        C1O0 c1o0;
        String strA00 = c30471Nz.A00("zero_token");
        if (strA00 == null) {
            c1o0 = new C1O0();
        } else {
            try {
                JSONObjectImpl jSONObjectImplA00 = C3LH.A01.A00(strA00);
                C1O2 c1o2 = jSONObjectImplA00.A04("active_token_type").equals("dialtone") ? C1O2.DIALTONE : C1O2.NORMAL;
                JSONObjectImpl jSONObjectImplA002 = jSONObjectImplA00.A00("token_cache");
                C1O1 c1o1 = new C1O1();
                Iterator it = jSONObjectImplA002.A01().iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    AbstractC56224RyX.A1F(c1o1, strA0h, C72403Ug.A00(jSONObjectImplA002.A00(strA0h)));
                }
                JSONObjectImpl jSONObjectImplA003 = jSONObjectImplA00.A00("token_metadata");
                C1O1 c1o12 = new C1O1();
                Iterator it2 = jSONObjectImplA003.A01().iterator();
                while (it2.hasNext()) {
                    String strA0h2 = AnonymousClass001.A0h(it2);
                    JSONObjectImpl jSONObjectImplA004 = jSONObjectImplA003.A00(strA0h2);
                    AbstractC56224RyX.A1F(c1o12, strA0h2, new C59345Tmh(jSONObjectImplA004.A04("zero_rating_status"), jSONObjectImplA004.A03("last_fetch_attempt").longValue(), jSONObjectImplA004.A03("last_fetch_success").longValue(), jSONObjectImplA004.A03("last_fetch_failure").longValue()));
                }
                boolean zA05 = jSONObjectImplA00.A05("is_fetching_normal_token");
                boolean zA052 = jSONObjectImplA00.A05("is_fetching_dialtone_token");
                JSONObjectImpl jSONObjectImplA005 = jSONObjectImplA00.A00("integration_config");
                try {
                    c72403UgA00 = C72403Ug.A00(jSONObjectImplA005.A00("default_token"));
                } catch (IOException unused) {
                    c72403UgA00 = null;
                }
                c1o0 = new C1O0(c1o2, new C1O3(c72403UgA00, jSONObjectImplA005.A05("use_default_token_if_current_stale"), jSONObjectImplA005.A05("only_fetch_token_in_foreground")), c1o1, c1o12, jSONObjectImplA00.A04("network_hash"), 3, zA05, zA052, jSONObjectImplA00.A05("is_in_unknown_state"));
            } catch (IOException unused2) {
                return A01(tca, c57704Ste, c1o3, new C1O0());
            }
        }
        return A01(tca, c57704Ste, c1o3, c1o0);
    }

    public static C1O0 A01(TCA tca, C57704Ste c57704Ste, C1O3 c1o3, C1O0 c1o0) {
        C1O1 c1o1 = c1o0.A03;
        C1O1 c1o12 = c1o0.A04;
        boolean z = c1o0.A07;
        boolean z2 = c1o0.A06;
        int i = c1o0.A00;
        boolean z3 = c1o0.A08;
        C1O2 c1o2A00 = c57704Ste != null ? C5HK.A00((String) AbstractC272018e.A05(98317)) : C1O2.NORMAL;
        C57422hk c57422hk = (C57422hk) tca.A00.get();
        return new C1O0(c1o2A00, c1o3, c1o1, c1o12, AbstractC10760Rg.A0k(c57422hk.A00().toString(), "_", c57422hk.A02()), i, z, z2, z3);
    }

    @Override // p000X.InterfaceC60130U9u
    public C30441Nv Atv() {
        C30441Nv c30441Nv = new C30441Nv();
        C3IV c3iv = this.A04;
        C72363Uc c72363Uc = new C72363Uc();
        c72363Uc.A00 = c3iv;
        c30441Nv.A00(c72363Uc);
        C30471Nz c30471Nz = this.A02;
        C59323TmG c59323TmG = new C59323TmG();
        c59323TmG.A00 = c30471Nz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c30441Nv.A00(c59323TmG);
        C3I1 c3i1 = this.A06;
        C72373Ud c72373Ud = new C72373Ud();
        c72373Ud.A00 = c3i1;
        c30441Nv.A00(c72373Ud);
        C58519TKp c58519TKp = this.A05;
        if (c58519TKp != null) {
            C59322TmF c59322TmF = new C59322TmF();
            c59322TmF.A00 = c58519TKp;
            c30441Nv.A00(c59322TmF);
        }
        return c30441Nv;
    }

    @Override // p000X.InterfaceC60130U9u
    public C30441Nv BBX() {
        C30441Nv c30441Nv = new C30441Nv();
        c30441Nv.A00(new SOD());
        c30441Nv.A00(new SO7());
        c30441Nv.A00(new SOI());
        c30441Nv.A00(new SOH());
        return c30441Nv;
    }
}
