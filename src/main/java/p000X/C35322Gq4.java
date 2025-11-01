package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Gq4, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35322Gq4 implements InterfaceC36393HQs {
    public Context A00;
    public FbUserSession A01;
    public C32712FZr A02;
    public C30239EEm A03;

    public static EEv A00(C31757Es4 c31757Es4) {
        return EEv.A00(EL0.A0S, EnumC32535FOl.A0A, new C30246EEu(null, null, null, null, c31757Es4, ClientDataSourceIdentifier.A0u, C51b.A0N, null, null, null, null));
    }

    @Override // p000X.InterfaceC36393HQs
    public void A5S(HNX hnx) {
        this.A03.A00(hnx);
    }

    @Override // p000X.InterfaceC36393HQs
    public DataSourceIdentifier Aie() {
        return ClientDataSourceIdentifier.A0u;
    }

    @Override // p000X.InterfaceC36393HQs
    public void CoM(HNX hnx) {
        this.A03.A01(hnx);
    }

    @Override // p000X.InterfaceC36393HQs
    public /* bridge */ /* synthetic */ EMV D02(G65 g65, Object obj) {
        String str;
        String str2 = (String) obj;
        if (g65 != null && !g65.A0F) {
            return ECI.A0U();
        }
        synchronized (this) {
            if (AbstractC29281Ij.A09(str2)) {
                return ECI.A0T();
            }
            String strTrim = str2.trim();
            C35298Gpg c35298Gpg = new C35298Gpg(g65, this, str2, strTrim);
            C32712FZr c32712FZr = this.A02;
            String str3 = g65 != null ? g65.A03 : "";
            boolean zA0Q = C24750yX.A0Q(0, strTrim, str3);
            GDB gdb = (GDB) C272118f.A01(99218);
            int iA00 = ECG.A00();
            FbUserSession fbUserSession = c32712FZr.A01;
            gdb.A02("MetaAISearchFetcher", "streamSearchResponse", iA00);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06("userPrompt", strTrim);
            graphQlQueryParamSetA0U.A06("entryPoint", str3);
            C1O9.A02(fbUserSession).ASc(new C34854GgV(gdb, c32712FZr, iA00), new C34866Ggh(gdb, c35298Gpg, c32712FZr, strTrim, iA00), C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C31353ElE.class, null, "SearchMetaAiSnippetQuery", null, "fbandroid", null, -55294604, 0, 1397367569L, 1397367569L, false, zA0Q)), (AnonymousClass469) C272118f.A01(16406));
            C31757Es4 c31757Es4 = new C31757Es4(EnumC32497FMp.FETCHING, null, null, null, str2, "", "", "", null, null, null, null, null, ImmutableList.m410of(), null, null, false, false);
            C5UK c5ukA01 = C5TV.A01((C5TV) C1C7.A02(this.A00, this.A01, 49281));
            C62112rg c62112rgA0A = C18O.A0A(c5ukA01.A0Q, "universal_search_meta_ai_snippet_loading");
            if (c62112rgA0A.isSampled() && (str = c5ukA01.A0K) != null) {
                AbstractC93734aB.A1L(c62112rgA0A, str);
                c62112rgA0A.Beo();
            }
            return new EMV(ImmutableList.m411of((Object) A00(c31757Es4)), C0RG.A0j);
        }
    }

    @Override // p000X.InterfaceC36393HQs
    public String getFriendlyName() {
        return "MetaAISearchDataSource";
    }

    public String toString() {
        return "MetaAISearchDataSource";
    }
}
