package p000X;

import com.facebook.zero.sdk.json.JSONObjectImpl;
import java.util.Iterator;

/* renamed from: X.TmG, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59323TmG implements U8a {
    public C30471Nz A00;

    public static JSONObjectImpl A00(C1O1 c1o1) {
        C3Jz c3Jz = new C3Jz();
        Iterator itA00 = C59351Tmn.A00(c1o1);
        while (itA00.hasNext()) {
            Sfj sfj = (Sfj) itA00.next();
            InterfaceC60104U8e interfaceC60104U8e = (InterfaceC60104U8e) sfj.A01;
            if (interfaceC60104U8e != null) {
                c3Jz.A01(interfaceC60104U8e.DF6(), (String) sfj.A00);
            }
        }
        return c3Jz.A00();
    }

    @Override // p000X.U8a
    public /* bridge */ /* synthetic */ void BnR(U8U u8u, Object obj) {
        AbstractC57240SjS abstractC57240SjS = (AbstractC57240SjS) obj;
        if (abstractC57240SjS instanceof SNP) {
            try {
                C30471Nz c30471Nz = this.A00;
                C1O0 c1o0 = ((SNP) abstractC57240SjS).A00;
                C3Jz c3Jz = new C3Jz();
                c3Jz.A01(A00(c1o0.A03), "token_cache");
                c3Jz.A01(A00(c1o0.A04), "token_metadata");
                c3Jz.A04("is_fetching_normal_token", Boolean.valueOf(c1o0.A07));
                c3Jz.A04("is_fetching_dialtone_token", Boolean.valueOf(c1o0.A06));
                c3Jz.A05("active_token_type", c1o0.A01.mValue);
                C1O3 c1o3 = c1o0.A02;
                C3Jz c3Jz2 = new C3Jz();
                c3Jz2.A04("use_default_token_if_current_stale", Boolean.valueOf(c1o3.A02));
                c3Jz2.A04("only_fetch_token_in_foreground", Boolean.valueOf(c1o3.A01));
                C72403Ug c72403Ug = c1o3.A00;
                if (c72403Ug != null) {
                    c3Jz2.A01(c72403Ug.DF6(), "default_token");
                }
                c3Jz.A01(c3Jz2.A00(), "integration_config");
                c3Jz.A05("network_hash", c1o0.A05);
                c3Jz.A04("is_in_unknown_state", Boolean.valueOf(c1o0.A08));
                c30471Nz.A01("zero_token", C24750yX.A03(c3Jz.A00().nodeInner));
            } catch (Exception unused) {
            }
        }
    }
}
