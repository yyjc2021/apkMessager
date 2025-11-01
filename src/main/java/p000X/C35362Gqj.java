package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gqj, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35362Gqj implements HQE, InterfaceC36275HMb {
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;
    public AnonymousClass649 A04;
    public C2B8 A05;
    public C33309FnP A06;
    public String A07;
    public InterfaceC12750aj A08;

    @Override // p000X.HQE
    public DataSourceIdentifier Aie() {
        return ClientDataSourceIdentifier.A0G;
    }

    @Override // p000X.HQE
    public /* bridge */ /* synthetic */ ImmutableList BAs(G65 g65, Object obj) throws Throwable {
        ImmutableList immutableListBuild;
        int iA00;
        int i;
        String str = (String) obj;
        String str2 = g65 != null ? g65.A04 : "";
        C2B8 c2b8 = this.A05;
        if (c2b8 != null && g65 != null && c2b8.equals(C2B8.A0S) && (i = g65.A00) != AbstractC33070FjS.A00(C0RG.A04) && i != AbstractC33070FjS.A00(C0RG.A09)) {
            return ImmutableList.m410of();
        }
        C31768EsK c31768EsK = null;
        try {
            String str3 = this.A07;
            if (str3 != null) {
                ClientDataSourceIdentifier clientDataSourceIdentifier = ClientDataSourceIdentifier.A0G;
                if (str != null) {
                    if (g65 == null || (iA00 = g65.A00) == -1) {
                        iA00 = c2b8.A00();
                    }
                    C31768EsK c31768EsK2 = new C31768EsK(clientDataSourceIdentifier, str3, str2, AbstractC34258GFc.A00(iA00), AnonymousClass001.A0t(), str.length(), 0, false);
                    try {
                        ECF.A0d(this.A03).A01(c31768EsK2, "search started");
                        c31768EsK = c31768EsK2;
                    } catch (Throwable th) {
                        th = th;
                        c31768EsK = c31768EsK2;
                        ECF.A0d(this.A03).A01(c31768EsK, "search ended");
                        throw th;
                    }
                }
            }
            if (!AbstractC29281Ij.A0A(str)) {
                ImmutableList immutableListA00 = ((C35321Gq3) this.A08.get()).A00(g65, str);
                if (c31768EsK != null) {
                    c31768EsK.A00 = immutableListA00.size();
                }
                AnonymousClass649 anonymousClass649 = this.A04;
                synchronized (anonymousClass649) {
                    anonymousClass649.A00 = c31768EsK;
                }
                FbUserSession fbUserSession = this.A01;
                F0A f0a = F0A.A00;
                EnumC36231hP enumC36231hP = EnumC36231hP.A0A;
                C35411Grb c35411Grb = C35411Grb.A00;
                C36119HFj c36119HFj = new C36119HFj();
                c36119HFj.A00 = c35411Grb;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                immutableListBuild = AnonymousClass649.A00(fbUserSession, f0a, anonymousClass649, enumC36231hP, c36119HFj, immutableListA00).A00;
                C2B8 c2b82 = this.A05;
                if (c2b82 == C2B8.A0M || c2b82 == C2B8.A0O) {
                    ImmutableList.Builder builder = ImmutableList.builder();
                    C4GG it = immutableListBuild.iterator();
                    int i2 = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (i2 < 3) {
                            builder.add(next);
                            i2++;
                        }
                    }
                    immutableListBuild = builder.build();
                }
                if (!immutableListBuild.isEmpty()) {
                    if (c31768EsK == null) {
                        return immutableListBuild;
                    }
                    ((C30246EEu) C18N.A0p(immutableListBuild)).A01 = c31768EsK;
                }
                ECF.A0d(this.A03).A01(c31768EsK, "search ended");
                return immutableListBuild;
            }
            immutableListBuild = ImmutableList.m410of();
            if (c31768EsK == null) {
                return immutableListBuild;
            }
            ECF.A0d(this.A03).A01(c31768EsK, "search ended");
            return immutableListBuild;
        } catch (Throwable th2) {
            th = th2;
            if (c31768EsK == null) {
                throw th;
            }
            ECF.A0d(this.A03).A01(c31768EsK, "search ended");
            throw th;
        }
    }

    @Override // p000X.InterfaceC36275HMb
    public void D4X(String str) {
        if (AbstractC29281Ij.A0B(str, this.A07)) {
            return;
        }
        this.A07 = str;
    }

    @Override // p000X.HQE
    public String getFriendlyName() {
        return "LocalAllGroupsSearchItemDataSource";
    }
}
