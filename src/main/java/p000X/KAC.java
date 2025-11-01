package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;

/* loaded from: classes8.dex */
public final class KAC implements E7B {

    /* renamed from: $t */
    public final int f2381$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public KAC(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f2381$t = i;
        this.A03 = obj3;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = obj4;
    }

    @Override // p000X.E7B
    public final AbstractC874845h ALj(C44101wk c44101wk) {
        String str;
        if (this.f2381$t != 0) {
            Context context = (Context) this.A00;
            FbUserSession fbUserSession = (FbUserSession) this.A01;
            ENZ enz = (ENZ) this.A02;
            new C44101wk(context, null, null, null, 6);
            C38745IXi c38745IXi = new C38745IXi();
            c38745IXi.A00 = fbUserSession;
            c38745IXi.A01 = enz;
            c38745IXi.A02 = C0RG.A01;
            return c38745IXi;
        }
        C24750yX.A0G(c44101wk, 0);
        AbstractC22352AkD.A1I(c44101wk);
        IXW ixw = new IXW();
        C37774HxE c37774HxE = (C37774HxE) this.A03;
        FbUserSession fbUserSession2 = c37774HxE.A01;
        if (fbUserSession2 == null) {
            str = "fbUserSession";
        } else {
            ixw.A00 = fbUserSession2;
            ixw.A05 = C18O.A1W(this.A01, TriState.YES);
            ixw.A03 = (ImmutableList) this.A02;
            ImmutableSet immutableSet = c37774HxE.A05;
            if (immutableSet != null) {
                ixw.A04 = immutableSet;
                ixw.A02 = (EnumC46569MFw) this.A00;
                ixw.A01 = c37774HxE.A08;
                ixw.A06 = true;
                return ixw;
            }
            str = "newStickersTemplatesIds";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
