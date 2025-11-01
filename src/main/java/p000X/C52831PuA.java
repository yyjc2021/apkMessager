package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.PuA */
/* loaded from: classes10.dex */
public final class C52831PuA {
    public Context A00;
    public FbUserSession A01;
    public InterfaceC22260Aig A02;
    public C273418w A03;
    public C273418w A04;
    public Object A05;
    public boolean A06;
    public Boolean A07;

    public final void A00(String str) {
        C24750yX.A0G(str, 0);
        ((C0NX) C273418w.A0D(this.A04)).ACl(str, 817901002).report();
    }

    public final boolean A01() {
        Boolean boolValueOf = this.A07;
        if (!C18O.A1Y(boolValueOf, true)) {
            boolValueOf = Boolean.valueOf(AbstractC50864Ofz.A05(this.A00) == 0);
            this.A07 = boolValueOf;
        }
        return !boolValueOf.booleanValue();
    }
}
