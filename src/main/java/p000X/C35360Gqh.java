package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.google.common.collect.ImmutableList;
import java.util.Comparator;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gqh, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35360Gqh implements HQE {
    public static final Comparator A04;
    public FbUserSession A00;
    public AnonymousClass649 A01;
    public C41321rL A02;
    public InterfaceC12750aj A03;

    static {
        C35413Grd c35413Grd = C35413Grd.A00;
        C36119HFj c36119HFj = new C36119HFj();
        c36119HFj.A00 = c35413Grd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A04 = c36119HFj;
    }

    @Override // p000X.HQE
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public ImmutableList BAs(G65 g65, String str) {
        if (AbstractC29281Ij.A0A(str)) {
            return ImmutableList.m410of();
        }
        EnumC36231hP enumC36231hP = EnumC36231hP.A0A;
        ImmutableList immutableListA00 = ((C35321Gq3) this.A03.get()).A00(g65, str);
        return AnonymousClass649.A00(this.A00, F0A.A00, this.A01, enumC36231hP, A04, immutableListA00).A00;
    }

    @Override // p000X.HQE
    public DataSourceIdentifier Aie() {
        return ClientDataSourceIdentifier.A0H;
    }

    @Override // p000X.HQE
    public String getFriendlyName() {
        return "LocalAllNonContactsSearchItemDataSource";
    }
}
