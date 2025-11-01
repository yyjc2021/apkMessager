package p000X;

import android.os.Bundle;
import com.facebook.account.recovery.common.model.AccountCandidateModel;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecBaseData;
import java.util.HashMap;

/* renamed from: X.LtG, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46206LtG extends AbstractC46186Lsw {
    public static final String __redex_internal_original_name = "AccountLoginRecSelectMethodFragment";
    public FbUserSession A00;
    public final C0M4 A03 = AbstractC44811L6q.A0G();
    public final C0M4 A01 = AbstractC36436HSr.A0X();
    public final C47730MnF A02 = new C47730MnF(this);

    public static void A03(C46206LtG c46206LtG, EnumC46611MHt enumC46611MHt) {
        HashMap mapA0w = AnonymousClass001.A0w();
        AccountCandidateModel accountCandidateModel = ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) c46206LtG).A02).A02;
        if (accountCandidateModel != null) {
            int size = accountCandidateModel.A00().size();
            int size2 = accountCandidateModel.A02().size();
            AbstractC44810L6p.A1M(NHM.A00(C0RG.A00), mapA0w, size + size2);
            NHM.A02(C0RG.A0A, mapA0w, size);
            NHM.A02(C0RG.A0B, mapA0w, size2);
        }
        NPK npkA0J = AbstractC44810L6p.A0J(c46206LtG.A03);
        AnonymousClass066.A00(c46206LtG.A00);
        npkA0J.A0O(enumC46611MHt, mapA0w);
    }

    @Override // p000X.AbstractC883449r
    public void A16() {
        C18N.A0V(this.A01).markerEnd(725096220, (short) 2);
    }

    @Override // p000X.AbstractC46186Lsw, p000X.AbstractC44967LEr, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = ECJ.A09(this);
        A03(this, EnumC46611MHt.A2Y);
    }
}
