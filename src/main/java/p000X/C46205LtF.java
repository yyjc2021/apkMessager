package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import java.util.HashMap;

/* renamed from: X.LtF, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46205LtF extends AbstractC46186Lsw {
    public static final String __redex_internal_original_name = "AccountLoginRecSecurityFragment";
    public FbUserSession A00;
    public final C0M4 A03 = AbstractC44811L6q.A0G();
    public final C0M4 A01 = AbstractC36436HSr.A0X();
    public final C47728MnD A02 = new C47728MnD(this);

    public static void A03(C46205LtF c46205LtF, EnumC46611MHt enumC46611MHt) {
        HashMap mapA0w = AnonymousClass001.A0w();
        NHM.A01(C0RG.A05, AbstractC44967LEr.A02(c46205LtF), mapA0w);
        NPK npkA0J = AbstractC44810L6p.A0J(c46205LtF.A03);
        AnonymousClass066.A00(c46205LtF.A00);
        npkA0J.A0O(enumC46611MHt, mapA0w);
    }

    @Override // p000X.AbstractC883449r
    public void A16() {
        C18N.A0V(this.A01).markerEnd(725092849, (short) 2);
    }

    @Override // p000X.AbstractC46186Lsw, p000X.AbstractC44967LEr, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = ECJ.A09(this);
        A03(this, EnumC46611MHt.A2Q);
    }
}
