package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;

@Deprecated
/* renamed from: X.8NJ */
/* loaded from: classes5.dex */
public final class C8NJ {
    public final C26m A00 = (C26m) C272118f.A01(16745);

    public C8N2 A00(FbUserSession fbUserSession, C473126d c473126d) {
        ImmutableSet immutableSet = this.A00.A06;
        C27b c27b = (C27b) C1C7.A04(fbUserSession, 98342);
        C24750yX.A0G(c473126d, 0);
        C24750yX.A0G(immutableSet, 1);
        C475327e c475327e = (C475327e) c27b.A00.A00.get();
        String str = c473126d.A03;
        if (str != null && str.length() != 0) {
            C273418w.A06(c475327e.A02).DBI("ContactsMsysQuery", AbstractC10760Rg.A0a("Search prefix detected for contact query: searchPrefix = [", c473126d.A03, ']'));
        }
        C475527g c475527g = (C475527g) c475327e.A03.A00.get();
        ImmutableList immutableListA00 = C475527g.A00(((C477328e) c475327e.A04.A00.get()).A00(c473126d), c475527g, (InterfaceC90764Lk) c475527g.A01.get(), null);
        C24750yX.A0C(immutableListA00);
        return new C8N2(immutableListA00);
    }
}
