package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.6ZV */
/* loaded from: classes4.dex */
public final class C6ZV {
    public final /* synthetic */ C6SR A00;

    public C6ZV(C6SR c6sr) {
        this.A00 = c6sr;
    }

    public void A00() {
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        C136646ar c136646ar = c6sr.A0a;
        ((C40371pX) c136646ar.A10.get()).A00("Click on outside", C0RG.A15);
        C1SJ c1sj = (C1SJ) c136646ar.A1I.get();
        FbUserSession fbUserSession = c136646ar.A00;
        Preconditions.checkNotNull(fbUserSession);
        c1sj.A0C(fbUserSession, "tap_outside");
        ((C35221fa) c136646ar.A1J.get()).A07("click_point", "tap_outside");
        c136646ar.A0A.A05();
        C0M4 c0m4 = c136646ar.A1C;
        if (c0m4.get() == null || c136646ar.mView == null) {
            C18N.A0I(c136646ar.A18).DBI("T7449197:NullCheck", AbstractC10760Rg.A0x("IMM: ", c0m4.get() != null ? "good" : "NULL", ", getView: ", c136646ar.mView == null ? "NULL" : "good"));
        } else {
            AbstractC93764aE.A0p(c136646ar, c0m4);
        }
    }
}
