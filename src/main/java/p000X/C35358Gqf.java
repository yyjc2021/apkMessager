package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Gqf, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35358Gqf implements HQE {
    public final FbUserSession A00;
    public final InterfaceC12750aj A02 = new C056602h(EGU.A00(this, 16));
    public final AnonymousClass649 A01 = (AnonymousClass649) AbstractC272018e.A05(49319);

    public C35358Gqf(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
    }

    @Override // p000X.HQE
    public DataSourceIdentifier Aie() {
        return ClientDataSourceIdentifier.A0I;
    }

    @Override // p000X.HQE
    public /* bridge */ /* synthetic */ ImmutableList BAs(G65 g65, Object obj) throws Throwable {
        String str = (String) obj;
        if (AbstractC29281Ij.A0A(str)) {
            return ImmutableList.m410of();
        }
        ImmutableList immutableListA00 = ((C35321Gq3) this.A02.get()).A00(g65, str);
        return AnonymousClass649.A00(this.A00, F0A.A00, this.A01, EnumC36231hP.A0P, null, immutableListA00).A00;
    }

    @Override // p000X.HQE
    public String getFriendlyName() {
        return "LocalAllPagesSearchItemDataSource";
    }
}
