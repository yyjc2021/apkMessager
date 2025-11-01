package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.78r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1518678r implements InterfaceC164787ml {
    public C58462jc A00;
    public C58462jc A01;
    public String A02;
    public String A03;

    public static void A02(FbUserSession fbUserSession, GraphQlQueryParamSet graphQlQueryParamSet, C84803wu c84803wu) {
        ((C84783ws) c84803wu).A00 = graphQlQueryParamSet;
        C1O9.A02(fbUserSession).A04(new C99824lL(c84803wu));
    }

    @Override // p000X.InterfaceC164787ml
    public String BK2(Context context) {
        return !AbstractC29281Ij.A0A(this.A02) ? this.A02 : context.getResources().getString(BK5());
    }

    @Override // p000X.InterfaceC164787ml
    public int BKA(C58462jc c58462jc, MigColorScheme migColorScheme) {
        return ((this instanceof C6WH) || (this instanceof C6WI) || (this instanceof C6WG)) ? migColorScheme.Amk() : ((this instanceof C7L8) && !(((C7L8) this) instanceof C6W9) && C6WA.A01(c58462jc)) ? migColorScheme.Ac0() : migColorScheme.B7S();
    }

    @Override // p000X.InterfaceC164787ml
    public void CzD(C58462jc c58462jc) {
        C6W6 c6w6;
        if (this instanceof C6W5) {
            C6W5 c6w5 = (C6W5) this;
            ((AbstractC1518678r) c6w5).A00 = c58462jc;
            c6w6 = c6w5.A02;
        } else if (this instanceof C6W7) {
            C6W7 c6w7 = (C6W7) this;
            ((AbstractC1518678r) c6w7).A00 = c58462jc;
            c6w6 = c6w7.A02;
        } else if (!(this instanceof C6W8)) {
            this.A00 = c58462jc;
            return;
        } else {
            C6W8 c6w8 = (C6W8) this;
            ((AbstractC1518678r) c6w8).A00 = c58462jc;
            c6w6 = c6w8.A02;
        }
        c6w6.CzD(c58462jc);
    }

    @Override // p000X.InterfaceC164787ml
    public void D1K(C58462jc c58462jc) {
        C6W6 c6w6;
        if (this instanceof C6W5) {
            C6W5 c6w5 = (C6W5) this;
            ((AbstractC1518678r) c6w5).A01 = c58462jc;
            c6w6 = c6w5.A02;
        } else if (this instanceof C6W7) {
            C6W7 c6w7 = (C6W7) this;
            ((AbstractC1518678r) c6w7).A01 = c58462jc;
            c6w6 = c6w7.A02;
        } else if (!(this instanceof C6W8)) {
            this.A01 = c58462jc;
            return;
        } else {
            C6W8 c6w8 = (C6W8) this;
            ((AbstractC1518678r) c6w8).A01 = c58462jc;
            c6w6 = c6w8.A02;
        }
        c6w6.D1K(c58462jc);
    }
}
